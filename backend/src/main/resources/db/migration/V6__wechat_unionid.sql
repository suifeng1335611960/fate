ALTER TABLE users
    ADD COLUMN unionid VARCHAR(80) NULL AFTER openid;

CREATE UNIQUE INDEX uk_users_unionid ON users (unionid);
