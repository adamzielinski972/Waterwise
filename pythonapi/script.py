import requests
import json
import mysql.connector
import time
from datetime import datetime

# Class for database connection
class DatabaseConnection:
    def __init__(self, retries=10, delay=5):
        self.retries = retries
        self.delay = delay
        self.connection = None

    def create_db_connection(self):
        attempt = 0
        while attempt < self.retries:
            try:
                self.connection = mysql.connector.connect(
                    user="root",
                    password="pwd",
                    host="database",
                    database="template_db",
                    collation="utf8mb4_unicode_ci",
                    charset="utf8mb4",
                )
                print("Database connection successful")
                return self.connection
            except mysql.connector.Error as e:
                print(f"Error: {e}. Attempt {attempt + 1}/{self.retries}")
                attempt += 1
                if attempt < self.retries:
                    time.sleep(self.delay * attempt)  # Wait longer on each retry
                else:
                    print("Max retries reached. Could not connect to the database.")
                    raise e

    def close_connection(self):
        if self.connection:
            self.connection.close()

    def get_last_update_from_db(self, db_cursor, table_name):
        """
        Gets the most recent 'last_updated' timestamp from the specified table.

        :param db_cursor: The database cursor.
        :param table_name: The name of the table to query.
        :return: The last updated timestamp, or None if not found.
        """
        query = f"SELECT MAX(last_updated) FROM {table_name}"
        db_cursor.execute(query)
        result = db_cursor.fetchone()
        return result[0] if result else None


# Class to populate lake database
class LakeDatabasePopulator:
    def __init__(self, db_connection):
        self.db_connection = db_connection

    def fetch_data(self):
        """Fetches lake data from the API."""
        response = requests.get(
            "https://cis-data-service.socs.uoguelph.ca/data/Inland_Lake_Drinking_Water_Quality",
            headers={"Apikey": "WKAJxuVpc6t0f3JN0ZgKhnuz2ktBiz_ixQ4l2PZcpMUiN4X6fEpPRQ"}
        )
        response.raise_for_status()  # Raises an exception for HTTP errors
        return response.json()

    def insert_data(self, db_cursor, lake_data):
        """Inserts lake data into the database."""
        query = """
        INSERT INTO lake (name, sample_date, chloride, tn, ph, conductance, doc, dic, last_updated) 
        VALUES (%s, %s, %s, %s, %s, %s, %s, %s, %s)
        """
        db_cursor.execute(query, lake_data)

    def populate_lake_database(self):
        db_conn = self.db_connection.create_db_connection()
        db_cursor = db_conn.cursor()
        updated = False

        try:
            db_last_update = self.db_connection.get_last_update_from_db(db_cursor, "lake")
            for lake in self.fetch_data():
                new_last_update = datetime.fromisoformat(lake['last_updated'])
                if db_last_update is None or (new_last_update and new_last_update > db_last_update):
                    formatted_date = datetime.strptime(lake['SDATE'], '%d-%b-%y').strftime('%Y-%m-%d')
                    lake_data = (
                        lake['LAKE'], formatted_date, lake['Cl (mg/L)'], lake['TN (mcg/L)'],
                        lake['pH'], lake['Specific conductance (mcS/cm at 25C)'], lake['DOC (mg/L)'],
                        lake['DIC (mg/L)'], new_last_update
                    )
                    self.insert_data(db_cursor, lake_data)
                    db_conn.commit()
                    updated = True
            print("Database updated with new lake data." if updated else "No new data to update in Lake table.")
        except Exception as e:
            print(f"An error occurred: {e}")
        finally:
            db_cursor.close()
            self.db_connection.close_connection()

# Class to populate lake comments database
class LakeCommentDatabasePopulator:
    def __init__(self, db_connection):
        self.db_connection = db_connection

    def fetch_data(self):
        """Fetches lake comment data from the API."""
        response = requests.get(
            "https://cis-data-service.socs.uoguelph.ca/data/Monthly_Inland_Lake_Chemistry_Sudbury",
            headers={"Apikey": "WKAJxuVpc6t0f3JN0ZgKhnuz2ktBiz_ixQ4l2PZcpMUiN4X6fEpPRQ"}
        )
        response.raise_for_status()  # Raises an exception for HTTP errors
        return response.json()

    def insert_data(self, db_cursor, comment_data):
        """Inserts lake comment data into the database."""
        query = """
        INSERT INTO lake_comment (name, sample_date, parameter, value, result_comment, last_updated)
        VALUES (%s, %s, %s, %s, %s, %s)
        """
        db_cursor.execute(query, comment_data)

    def populate_lakeComment_database(self):
        db_conn = self.db_connection.create_db_connection()
        db_cursor = db_conn.cursor()
        updated = False

        try:
            db_last_update = self.db_connection.get_last_update_from_db(db_cursor, "lake_comment")
            for lake in self.fetch_data():
                new_last_update = datetime.fromisoformat(lake['last_updated'])
                if db_last_update is None or (new_last_update and new_last_update > db_last_update):
                    comment_data = (
                        lake['Lake Name'], lake['Sample Date'], lake['Parameter'],
                        lake['Value'], lake['Result Comments'], new_last_update
                    )
                    self.insert_data(db_cursor, comment_data)
                    db_conn.commit()
                    updated = True
            print("Database updated with new lake comment data." if updated else "No new data to update in Lake Comment table.")
        except Exception as e:
            print(f"An error occurred: {e}")
        finally:
            db_cursor.close()
            self.db_connection.close_connection()

if __name__ == "__main__":
    # Create a database connection instance
    db_connection = DatabaseConnection()

    # Populate lake database
    lake_db_populator = LakeDatabasePopulator(db_connection)
    lake_db_populator.populate_lake_database()

    # Populate lake comment database
    lake_comment_populator = LakeCommentDatabasePopulator(db_connection)
    lake_comment_populator.populate_lakeComment_database()
