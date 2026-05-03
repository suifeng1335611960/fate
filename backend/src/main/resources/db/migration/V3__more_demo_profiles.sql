INSERT INTO users (openid, token, nickname, avatar_url, gender)
VALUES
    ('demo-female-3', 'demo-token-female-3', '小满', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female3', 'FEMALE'),
    ('demo-female-4', 'demo-token-female-4', '安然', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female4', 'FEMALE'),
    ('demo-female-5', 'demo-token-female-5', '南栀', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female5', 'FEMALE'),
    ('demo-female-6', 'demo-token-female-6', '若溪', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female6', 'FEMALE'),
    ('demo-female-7', 'demo-token-female-7', '星禾', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female7', 'FEMALE'),
    ('demo-female-8', 'demo-token-female-8', '晴子', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female8', 'FEMALE'),
    ('demo-male-3', 'demo-token-male-3', '远山', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male3', 'MALE'),
    ('demo-male-4', 'demo-token-male-4', '北辰', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male4', 'MALE'),
    ('demo-male-5', 'demo-token-male-5', '一舟', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male5', 'MALE'),
    ('demo-male-6', 'demo-token-male-6', '知行', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male6', 'MALE'),
    ('demo-male-7', 'demo-token-male-7', '林深', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male7', 'MALE'),
    ('demo-male-8', 'demo-token-male-8', '向阳', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male8', 'MALE')
ON DUPLICATE KEY UPDATE
    nickname = VALUES(nickname),
    avatar_url = VALUES(avatar_url),
    gender = VALUES(gender);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1998, 162, 49, '本科', '护士',
       '浙江湖州', '杭州拱墅区', '9千左右', '未买车', '未买房', '二年内结婚',
       '做饭，散步，看纪录片', '性格稳定，真诚靠谱，有长期规划',
       '工作规律，待人真诚，希望认识同样认真生活的人。', 'demo_female_3', '13800000005'
FROM users WHERE openid = 'demo-female-3'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1994, 165, 52, '硕士', '财务主管',
       '江苏苏州', '杭州上城区', '1万5左右', '已买车', '未买房', '一年内结婚',
       '羽毛球，烘焙，旅行', '工作稳定，沟通顺畅，家庭观念强',
       '性格温和，经济独立，喜欢把日子过得踏实有趣。', 'demo_female_4', '13800000006'
FROM users WHERE openid = 'demo-female-4'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1997, 159, 47, '大专', '幼儿教师',
       '安徽安庆', '杭州萧山区', '7千左右', '未买车', '未买房', '三年内结婚',
       '画画，音乐，逛书店', '脾气好，有责任心，愿意互相理解',
       '平时简单安静，喜欢小朋友，也期待稳定温暖的关系。', 'demo_female_5', '13800000007'
FROM users WHERE openid = 'demo-female-5'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '离异', 1991, 163, 55, '本科', '行政经理',
       '河南洛阳', '杭州余杭区', '1万2左右', '已买车', '未买房', '遇到合适就结婚',
       '瑜伽，做饭，整理房间', '成熟稳重，不介意过往，真诚沟通',
       '经历让自己更懂珍惜，希望下一段关系坦诚稳定。', 'demo_female_6', '13800000008'
FROM users WHERE openid = 'demo-female-6'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1999, 168, 53, '本科', '新媒体运营',
       '江西南昌', '杭州滨江区', '1万左右', '未买车', '未买房', '三年内结婚',
       '拍照，探店，健身', '积极上进，情绪稳定，能一起成长',
       '外向但不浮躁，喜欢记录生活，也愿意认真经营感情。', 'demo_female_7', '13800000009'
FROM users WHERE openid = 'demo-female-7'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1990, 160, 50, '本科', '药剂师',
       '山东青岛', '杭州西湖区', '1万3左右', '已买车', '已买房', '一年内结婚',
       '阅读，游泳，养花', '踏实顾家，生活习惯健康，有结婚计划',
       '生活比较规律，重视家庭，希望遇到同样认真结婚的人。', 'demo_female_8', '13800000010'
FROM users WHERE openid = 'demo-female-8'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1995, 178, 72, '本科', '项目经理',
       '安徽合肥', '杭州拱墅区', '2万左右', '已买车', '未买房', '二年内结婚',
       '篮球，电影，做饭', '真诚善良，愿意沟通，未来留杭州',
       '工作稳定，性格直接但不急躁，希望找认真过日子的人。', 'demo_male_3', '13800000011'
FROM users WHERE openid = 'demo-male-3'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1991, 182, 78, '硕士', '高校老师',
       '湖北武汉', '杭州西湖区', '2万5左右', '已买车', '已买房', '一年内结婚',
       '读书，爬山，摄影', '知性温和，三观一致，重视家庭',
       '生活节奏稳定，喜欢阅读和运动，希望遇到合适的人组建家庭。', 'demo_male_4', '13800000012'
FROM users WHERE openid = 'demo-male-4'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1996, 175, 68, '大专', '电商运营',
       '福建泉州', '杭州余杭区', '1万3左右', '未买车', '未买房', '三年内结婚',
       '台球，骑行，听歌', '善良开朗，互相支持，不冷战',
       '目前事业上升期，性格乐观，希望两个人一起努力。', 'demo_male_5', '13800000013'
FROM users WHERE openid = 'demo-male-5'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '离异', 1989, 177, 73, '本科', '设计总监',
       '浙江宁波', '杭州上城区', '3万左右', '已买车', '已买房', '遇到合适就结婚',
       '美术馆，咖啡，旅行', '真诚成熟，能接受彼此过去',
       '经济和生活都比较稳定，希望重新认真开始一段关系。', 'demo_male_6', '13800000014'
FROM users WHERE openid = 'demo-male-6'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1994, 180, 75, '本科', '医生',
       '河南郑州', '杭州萧山区', '2万2左右', '已买车', '未买房', '二年内结婚',
       '跑步，羽毛球，做菜', '情绪稳定，善解人意，能互相照顾',
       '工作忙但生活有规划，重视健康和家庭。', 'demo_male_7', '13800000015'
FROM users WHERE openid = 'demo-male-7'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1998, 173, 66, '本科', '数据分析师',
       '江西九江', '杭州滨江区', '1万8左右', '未买车', '未买房', '三年内结婚',
       '桌游，健身，科幻电影', '沟通舒服，边界感好，愿意共同进步',
       '理性但不冷漠，喜欢稳定关系，也希望先认真了解彼此。', 'demo_male_8', '13800000016'
FROM users WHERE openid = 'demo-male-8'
ON DUPLICATE KEY UPDATE job = VALUES(job);
