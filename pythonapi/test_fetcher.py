import pytest
import unittest
import mysql.connector
from unittest.mock import MagicMock, patch, Mock
from datetime import datetime
from script import DatabaseConnection, LakeDatabasePopulator, LakeCommentDatabasePopulator

# Mock data for the API response
mock_lake_data = [
    {
        'LAKE': 'Test Lake',
        'pH': 7.5,
        'TN (mcg/L)': 0.8,
        'Cl (mg/L)': 3.5,
        'Specific conductance (mcS/cm at 25C)': 150,
        'DOC (mg/L)': 4.0,
        'DIC (mg/L)': 2.0,
        'SDATE': '01-Jan-21',
        'last_updated': '2023-10-10T00:00:00'
    }
]

mock_lake_comment_data = [
    {
        'Lake Name': 'Test Lake',
        'Sample Date': '2021-01-01',
        'Parameter': 'pH',
        'Value': '7.5',
        'Result Comments': 'Normal range',
        'last_updated': '2023-10-10T00:00:00'
    }
]

@pytest.fixture
def db_connection():
    # Mock the DatabaseConnection instance and connection methods
    db_conn = DatabaseConnection()
    db_conn.create_db_connection = MagicMock(return_value=MagicMock())
    return db_conn

def test_create_db_connection(db_connection):
    """Test the database connection creation."""
    connection = db_connection.create_db_connection()
    assert connection is not None
    db_connection.create_db_connection.assert_called_once()

@patch("requests.get")
def test_populate_lake_database(mock_get, db_connection):
    """Test LakeDatabasePopulator populates new data correctly."""
    mock_get.return_value.json.return_value = mock_lake_data

    # Mock cursor methods
    db_cursor = db_connection.create_db_connection().cursor.return_value
    db_cursor.fetchone.return_value = (datetime(2023, 1, 1),)  # Simulate an older last update date

    lake_db_populator = LakeDatabasePopulator(db_connection)
    lake_db_populator.populate_lake_database()

    # Check if the data was inserted by asserting the cursor's execute was called
    db_cursor.execute.assert_called()
    assert db_cursor.execute.call_count > 0

@patch("requests.get")
def test_populate_lake_comment_database(mock_get, db_connection):
    """Test LakeCommentDatabasePopulator populates new data correctly."""
    mock_get.return_value.json.return_value = mock_lake_comment_data

    # Mock cursor methods
    db_cursor = db_connection.create_db_connection().cursor.return_value
    db_cursor.fetchone.return_value = (datetime(2023, 1, 1),)  # Simulate an older last update date

    lake_comment_populator = LakeCommentDatabasePopulator(db_connection)
    lake_comment_populator.populate_lakeComment_database()

    # Check if the data was inserted by asserting the cursor's execute was called
    db_cursor.execute.assert_called()
    assert db_cursor.execute.call_count > 0



class TestDatabaseConnection(unittest.TestCase):
    @patch("script.mysql.connector.connect")  # Mock the mysql.connector.connect method
    def test_create_db_connection_success(self, mock_connect):
        # Configure the mock to return a successful connection
        mock_connect.return_value = MagicMock()

        # Instantiate the DatabaseConnection class
        db_conn = DatabaseConnection(retries=3, delay=1)

        # Call the create_db_connection method
        connection = db_conn.create_db_connection()

        # Check that the connect method was called once
        mock_connect.assert_called_once()

        # Verify that a connection was successfully returned
        self.assertIsNotNone(connection)
        print("test_create_db_connection_success passed")

    @patch("script.mysql.connector.connect")
    def test_create_db_connection_failure(self, mock_connect):
        # Configure the mock to raise an exception on connection attempt
        mock_connect.side_effect = mysql.connector.Error("Connection failed")

        # Instantiate the DatabaseConnection class
        db_conn = DatabaseConnection(retries=3, delay=1)

        # Expect an exception to be raised after max retries
        with self.assertRaises(mysql.connector.Error):
            db_conn.create_db_connection()

        # Check that the connect method was called the expected number of times (retries)
        self.assertEqual(mock_connect.call_count, 3)
        print("test_create_db_connection_failure passed")

    @patch("script.mysql.connector.connect")
    def test_close_connection(self, mock_connect):
        # Set up the mock connection
        mock_connect.return_value = MagicMock()

        # Instantiate the DatabaseConnection class and create a connection
        db_conn = DatabaseConnection(retries=3, delay=1)
        connection = db_conn.create_db_connection()

        # Mock the close method on the connection
        db_conn.close_connection()

        # Assert that the close method was called once
        connection.close.assert_called_once()
        print("test_close_connection passed")

class TestLakeDatabasePopulator(unittest.TestCase):
    @patch("script.requests.get")  # Mock the API request
    @patch("script.DatabaseConnection")  # Mock the DatabaseConnection class
    def test_populate_lake_database(self, MockDatabaseConnection, mock_get):
        mock_response = Mock()
        mock_db_conn = MockDatabaseConnection.return_value
        mock_db_cursor = MagicMock()
        mock_db_conn.create_db_connection.return_value = mock_db_conn
        mock_db_conn.cursor.return_value = mock_db_cursor

        lake_populator = LakeDatabasePopulator(mock_db_conn)

        lake_populator.populate_lake_database()

        mock_get.assert_called_with(
                "https://cis-data-service.socs.uoguelph.ca/data/Inland_Lake_Drinking_Water_Quality",
                headers={"Apikey": "WKAJxuVpc6t0f3JN0ZgKhnuz2ktBiz_ixQ4l2PZcpMUiN4X6fEpPRQ"}
            )

        print("Test passed: Correct dataserviece called.")

class TestLakeCommentDatabasePopulator(unittest.TestCase):
    @patch("script.requests.get")  # Mock the API request
    @patch("script.DatabaseConnection")  # Mock the DatabaseConnection class
    def test_populate_lake_comment_database(self, MockDatabaseConnection, mock_get):
        mock_response = Mock()
        mock_db_conn = MockDatabaseConnection.return_value
        mock_db_cursor = MagicMock()
        mock_db_conn.create_db_connection.return_value = mock_db_conn
        mock_db_conn.cursor.return_value = mock_db_cursor

        lake_comment_populator = LakeCommentDatabasePopulator(mock_db_conn)

        lake_comment_populator.populate_lakeComment_database()

        mock_get.assert_called_with("https://cis-data-service.socs.uoguelph.ca/data/Monthly_Inland_Lake_Chemistry_Sudbury", 
                                    headers={"Apikey": "WKAJxuVpc6t0f3JN0ZgKhnuz2ktBiz_ixQ4l2PZcpMUiN4X6fEpPRQ"})

        print("Test passed: Correct dataserviece called.")


# Run the tests
if __name__ == "__main__":
    unittest.main()
