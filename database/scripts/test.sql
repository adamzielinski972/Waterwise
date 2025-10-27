-- schema.sql
CREATE TABLE IF NOT EXISTS lake (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NULL,
    sample_date DATE NULL,
    chloride REAL NULL,
    tn INTEGER NULL,
    ph REAL NULL,
    conductance REAL NULL,
    doc REAL NULL,
    dic REAL NULL,
    last_updated DATETIME NULL
);

CREATE TABLE IF NOT EXISTS lake_comment (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NULL,
    sample_date TEXT NULL,
    parameter TEXT NULL,
    value TEXT NULL,
    result_comment TEXT NULL,
    last_updated DATETIME NULL
);