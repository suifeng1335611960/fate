ALTER TABLE users
    ADD COLUMN wechat_profile_ready BOOLEAN NOT NULL DEFAULT FALSE AFTER gender;

UPDATE users
SET wechat_profile_ready = TRUE
WHERE openid LIKE 'mock-%'
   OR openid LIKE 'demo-%'
   OR nickname <> '微信用户';
