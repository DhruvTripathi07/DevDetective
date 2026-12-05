CREATE DATABASE IF NOT EXISTS devdetective;
USE devdetective;

CREATE TABLE cases (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    slug       VARCHAR(80)  NOT NULL UNIQUE,
    title      VARCHAR(150) NOT NULL,
    report     TEXT         NOT NULL,
    sort_order INT          NOT NULL
);

CREATE TABLE case_files (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    case_id    BIGINT       NOT NULL,
    path       VARCHAR(200) NOT NULL,
    kind       ENUM('CODE', 'EVIDENCE') NOT NULL,
    content    TEXT         NOT NULL,
    sort_order INT          NOT NULL,
    UNIQUE (case_id, path),
    FOREIGN KEY (case_id) REFERENCES cases(id) ON DELETE CASCADE
);