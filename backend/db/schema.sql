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

-- Answers: never sent to the player before solving
CREATE TABLE bugs (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    case_id    BIGINT       NOT NULL,
    title      VARCHAR(150) NOT NULL,
    cause      TEXT         NOT NULL,
    fix        TEXT         NOT NULL,
    FOREIGN KEY (case_id) REFERENCES cases(id) ON DELETE CASCADE
);

CREATE TABLE bug_locations (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    bug_id     BIGINT NOT NULL,
    file_id    BIGINT NOT NULL,
    start_line INT    NOT NULL,
    end_line   INT    NOT NULL,
    CHECK (start_line > 0 AND end_line >= start_line),
    FOREIGN KEY (bug_id)  REFERENCES bugs(id)       ON DELETE CASCADE,
    FOREIGN KEY (file_id) REFERENCES case_files(id) ON DELETE CASCADE
);

CREATE TABLE bug_options (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    bug_id     BIGINT               NOT NULL,
    type       ENUM('CAUSE', 'FIX') NOT NULL,
    body       VARCHAR(300)         NOT NULL,
    is_correct BOOLEAN              NOT NULL DEFAULT FALSE,
    FOREIGN KEY (bug_id) REFERENCES bugs(id) ON DELETE CASCADE
);

CREATE TABLE hints (
    id     BIGINT AUTO_INCREMENT PRIMARY KEY,
    bug_id BIGINT NOT NULL,
    level  INT    NOT NULL,
    body   TEXT   NOT NULL,
    UNIQUE (bug_id, level),
    FOREIGN KEY (bug_id) REFERENCES bugs(id) ON DELETE CASCADE
);

-- Players and progress
CREATE TABLE users (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    email         VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    created_at    TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE attempts (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id      BIGINT    NOT NULL,
    case_id      BIGINT    NOT NULL,
    score        INT       NOT NULL DEFAULT 0,
    started_at   TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    completed_at TIMESTAMP NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (case_id) REFERENCES cases(id) ON DELETE CASCADE
);

CREATE TABLE solved_bugs (
    attempt_id    BIGINT  NOT NULL,
    bug_id        BIGINT  NOT NULL,
    cause_correct BOOLEAN NOT NULL,
    fix_correct   BOOLEAN NOT NULL,
    PRIMARY KEY (attempt_id, bug_id),
    FOREIGN KEY (attempt_id) REFERENCES attempts(id) ON DELETE CASCADE,
    FOREIGN KEY (bug_id)     REFERENCES bugs(id)     ON DELETE CASCADE
);

CREATE TABLE hint_uses (
    attempt_id BIGINT NOT NULL,
    hint_id    BIGINT NOT NULL,
    PRIMARY KEY (attempt_id, hint_id),
    FOREIGN KEY (attempt_id) REFERENCES attempts(id) ON DELETE CASCADE,
    FOREIGN KEY (hint_id)    REFERENCES hints(id)    ON DELETE CASCADE
);