INSERT INTO users (openid, token, nickname, avatar_url, gender)
VALUES
    ('demo-female-1', 'demo-token-female-1', '祈愿熊', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female1', 'FEMALE'),
    ('demo-female-2', 'demo-token-female-2', '清欢', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female2', 'FEMALE'),
    ('demo-male-1', 'demo-token-male-1', '随风', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male1', 'MALE'),
    ('demo-male-2', 'demo-token-male-2', '阿杰', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male2', 'MALE')
ON DUPLICATE KEY UPDATE nickname = VALUES(nickname);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1996, 160, 50, '本科', '网文编辑',
       '安徽', '杭州', '8千左右', '未买车', '未买房', '二年内结婚',
       '阅读小说，做饭，手工制作', '172以上，有责任心，工作稳定，圈子干净',
       '性格稳定，生活简单规律，认真找对象。', 'demo_female_1', '13800000001'
FROM users WHERE openid = 'demo-female-1'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1995, 158, 48, '硕士', '教师',
       '江西上饶', '杭州临安区', '1万左右', '未买车', '未买房', '一年内结婚',
       '旅行，电影，运动', '真诚稳定，未来在杭州发展',
       '开朗真诚，喜欢简单温暖的生活。', 'demo_female_2', '13800000002'
FROM users WHERE openid = 'demo-female-2'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1993, 176, 70, '本科', '软件工程师',
       '河南周口', '杭州滨江区', '2万左右', '已买车', '未买房', '二年内结婚',
       '跑步，摄影，做饭', '温柔真诚，沟通舒服，有稳定生活规划',
       '工作稳定，性格踏实，认真寻找结婚对象。', 'demo_male_1', '13800000003'
FROM users WHERE openid = 'demo-male-1'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1992, 180, 76, '硕士', '产品经理',
       '浙江绍兴', '杭州西湖区', '3万左右', '已买车', '已买房', '一年内结婚',
       '读书，徒步，咖啡', '善良独立，愿意共同经营家庭',
       '生活规律，家庭观念强，希望遇到合适的人。', 'demo_male_2', '13800000004'
FROM users WHERE openid = 'demo-male-2'
ON DUPLICATE KEY UPDATE job = VALUES(job);
