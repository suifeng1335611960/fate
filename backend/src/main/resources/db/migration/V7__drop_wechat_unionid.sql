DROP INDEX uk_users_unionid ON users;

ALTER TABLE users
    DROP COLUMN unionid;
