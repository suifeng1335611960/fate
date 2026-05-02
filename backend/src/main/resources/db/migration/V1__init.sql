CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    openid VARCHAR(80) NOT NULL UNIQUE,
    token VARCHAR(80) NOT NULL UNIQUE,
    nickname VARCHAR(80) NOT NULL,
    avatar_url VARCHAR(500) NOT NULL,
    gender VARCHAR(10) NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS profiles (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL UNIQUE,
    marital_status VARCHAR(20) NOT NULL,
    birth_year INT NOT NULL,
    height_cm INT NOT NULL,
    weight_kg INT NOT NULL,
    education VARCHAR(30) NOT NULL,
    job VARCHAR(80) NOT NULL,
    hometown VARCHAR(120) NOT NULL,
    residence VARCHAR(120) NOT NULL,
    income VARCHAR(80) NOT NULL,
    car_status VARCHAR(40) NOT NULL,
    house_status VARCHAR(40) NOT NULL,
    marriage_plan VARCHAR(80) NOT NULL,
    hobbies TEXT NOT NULL,
    partner_requirement TEXT NOT NULL,
    self_intro TEXT NOT NULL,
    wechat_no VARCHAR(80) NOT NULL,
    phone VARCHAR(40) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_profiles_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS favorites (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    profile_id BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_favorites_user_profile (user_id, profile_id),
    CONSTRAINT fk_favorites_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_favorites_profile FOREIGN KEY (profile_id) REFERENCES profiles(id)
);

CREATE TABLE IF NOT EXISTS chat_messages (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    sender_id BIGINT NOT NULL,
    receiver_id BIGINT NOT NULL,
    content TEXT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    read_at TIMESTAMP NULL,
    CONSTRAINT fk_messages_sender FOREIGN KEY (sender_id) REFERENCES users(id),
    CONSTRAINT fk_messages_receiver FOREIGN KEY (receiver_id) REFERENCES users(id),
    INDEX idx_messages_pair_created (sender_id, receiver_id, created_at),
    INDEX idx_messages_receiver_read (receiver_id, read_at)
);
