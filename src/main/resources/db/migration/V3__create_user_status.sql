CREATE TABLE user_status (

    user_id         BIGINT PRIMARY KEY,

    status          ENUM('ONLINE','OFFLINE') NOT NULL DEFAULT 'OFFLINE',

    last_seen_at    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP

                             ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_status_user FOREIGN KEY (user_id) REFERENCES users(id)

);