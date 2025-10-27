USE template_db;

CREATE TABLE IF NOT EXISTS lake (
    id INT AUTO_INCREMENT COMMENT 'Primary Key' PRIMARY KEY,
    name VARCHAR(255) NULL,
    sample_date DATE NULL,
    chloride FLOAT NULL,
    tn INT NULL,
    ph FLOAT NULL,
    conductance FLOAT NULL,
    doc FLOAT NULL,
    dic FLOAT NULL,
    last_updated DATETIME NULL
);

CREATE TABLE IF NOT EXISTS lake_comment (
    id INT AUTO_INCREMENT COMMENT 'Primary Key' PRIMARY KEY,
    name VARCHAR(255) NULL,
    sample_date VARCHAR(255) NULL,
    parameter VARCHAR(255) NULL,
    value VARCHAR(255) NULL,
    result_comment VARCHAR(255) NULL,
    last_updated DATETIME NULL
);
