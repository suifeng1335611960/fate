CREATE TABLE IF NOT EXISTS profile_photos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    profile_id BIGINT NOT NULL,
    photo_url VARCHAR(800) NOT NULL,
    display_order INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_profile_photos_profile FOREIGN KEY (profile_id) REFERENCES profiles(id),
    INDEX idx_profile_photos_profile_order (profile_id, display_order)
);

INSERT INTO profile_photos (profile_id, photo_url, display_order)
SELECT p.id, CONCAT('https://picsum.photos/seed/', u.openid, '-1/480/640'), 0
FROM profiles p
JOIN users u ON u.id = p.user_id
WHERE u.openid LIKE 'demo-%'
  AND NOT EXISTS (
      SELECT 1 FROM profile_photos pp
      WHERE pp.profile_id = p.id AND pp.display_order = 0
  );

INSERT INTO profile_photos (profile_id, photo_url, display_order)
SELECT p.id, CONCAT('https://picsum.photos/seed/', u.openid, '-2/480/640'), 1
FROM profiles p
JOIN users u ON u.id = p.user_id
WHERE u.openid LIKE 'demo-%'
  AND CAST(SUBSTRING_INDEX(u.openid, '-', -1) AS UNSIGNED) % 2 = 0
  AND NOT EXISTS (
      SELECT 1 FROM profile_photos pp
      WHERE pp.profile_id = p.id AND pp.display_order = 1
  );
