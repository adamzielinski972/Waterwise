import sqlite3
import pytest
from datetime import datetime

# pip install pytest
# pytest test_db.py

# Setup the SQLite in-memory database and create tables
@pytest.fixture(scope="module")
def db_connection():
    conn = sqlite3.connect(":memory:")
    with open("test.sql", "r") as f:
        conn.executescript(f.read())
    yield conn
    conn.close()

# Lake table tests
def test_lake_table_creation(db_connection):
    cursor = db_connection.cursor()
    cursor.execute("PRAGMA table_info(lake)")
    lake_columns = [column[1] for column in cursor.fetchall()]
    assert lake_columns == [
        'id', 'name', 'sample_date', 'chloride', 'tn', 
        'ph', 'conductance', 'doc', 'dic', 'last_updated'
    ], "Lake table structure is incorrect"

def test_lake_table_insertion(db_connection):
    cursor = db_connection.cursor()
    lake_data = [
        ("Lake A", "2024-01-01", 25.5, 100, 7.2, 500, 3.0, 3.5, datetime.now()),
        ("Lake B", "2024-01-02", 30.0, 150, 7.5, 550, 3.5, 3.0, datetime.now())
    ]
    cursor.executemany("""
        INSERT INTO lake (name, sample_date, chloride, tn, ph, conductance, doc, dic, last_updated)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
    """, lake_data)

    cursor.execute("SELECT COUNT(*) FROM lake")
    lake_count = cursor.fetchone()[0]
    assert lake_count == len(lake_data), "Lake table insertion failed"

def test_lake_table_retrieval(db_connection):
    cursor = db_connection.cursor()
    cursor.execute("SELECT name, chloride, tn, ph FROM lake WHERE name = 'Lake A'")
    lake_a_data = cursor.fetchone()
    assert lake_a_data == ("Lake A", 25.5, 100, 7.2), "Retrieved data for Lake A does not match"

# Lake Comment table tests
def test_lake_comment_table_creation(db_connection):
    cursor = db_connection.cursor()
    cursor.execute("PRAGMA table_info(lake_comment)")
    lake_comment_columns = [column[1] for column in cursor.fetchall()]
    assert lake_comment_columns == [
        'id', 'name', 'sample_date', 'parameter', 'value', 
        'result_comment', 'last_updated'
    ], "Lake Comment table structure is incorrect"

def test_lake_comment_table_insertion(db_connection):
    cursor = db_connection.cursor()
    lake_comment_data = [
        ("Lake A", "2024-01-01", "Chloride", "25.5", "Normal level", datetime.now()),
        ("Lake B", "2024-01-02", "TN", "150", "High nitrogen", datetime.now())
    ]
    cursor.executemany("""
        INSERT INTO lake_comment (name, sample_date, parameter, value, result_comment, last_updated)
        VALUES (?, ?, ?, ?, ?, ?)
    """, lake_comment_data)

    cursor.execute("SELECT COUNT(*) FROM lake_comment")
    lake_comment_count = cursor.fetchone()[0]
    assert lake_comment_count == len(lake_comment_data), "Lake Comment table insertion failed"

def test_lake_comment_table_retrieval(db_connection):
    cursor = db_connection.cursor()
    cursor.execute("SELECT name, parameter, result_comment FROM lake_comment WHERE name = 'Lake B'")
    lake_b_comment_data = cursor.fetchone()
    assert lake_b_comment_data == ("Lake B", "TN", "High nitrogen"), "Retrieved comment for Lake B does not match"
