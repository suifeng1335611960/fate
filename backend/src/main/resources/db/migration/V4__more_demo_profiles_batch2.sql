INSERT INTO users (openid, token, nickname, avatar_url, gender)
VALUES
    ('demo-female-9', 'demo-token-female-9', '棠梨', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female9', 'FEMALE'),
    ('demo-female-10', 'demo-token-female-10', '云舒', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female10', 'FEMALE'),
    ('demo-female-11', 'demo-token-female-11', '沐晴', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female11', 'FEMALE'),
    ('demo-female-12', 'demo-token-female-12', '初夏', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female12', 'FEMALE'),
    ('demo-female-13', 'demo-token-female-13', '语桐', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female13', 'FEMALE'),
    ('demo-female-14', 'demo-token-female-14', '宁宁', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female14', 'FEMALE'),
    ('demo-female-15', 'demo-token-female-15', '可乐', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female15', 'FEMALE'),
    ('demo-female-16', 'demo-token-female-16', '芷若', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female16', 'FEMALE'),
    ('demo-female-17', 'demo-token-female-17', '小鹿', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female17', 'FEMALE'),
    ('demo-female-18', 'demo-token-female-18', '橙子', 'https://api.dicebear.com/8.x/thumbs/svg?seed=female18', 'FEMALE'),
    ('demo-male-9', 'demo-token-male-9', '江河', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male9', 'MALE'),
    ('demo-male-10', 'demo-token-male-10', '明远', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male10', 'MALE'),
    ('demo-male-11', 'demo-token-male-11', '修齐', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male11', 'MALE'),
    ('demo-male-12', 'demo-token-male-12', '景行', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male12', 'MALE'),
    ('demo-male-13', 'demo-token-male-13', '子墨', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male13', 'MALE'),
    ('demo-male-14', 'demo-token-male-14', '星辰', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male14', 'MALE'),
    ('demo-male-15', 'demo-token-male-15', '承泽', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male15', 'MALE'),
    ('demo-male-16', 'demo-token-male-16', '南风', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male16', 'MALE'),
    ('demo-male-17', 'demo-token-male-17', '书恒', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male17', 'MALE'),
    ('demo-male-18', 'demo-token-male-18', '青松', 'https://api.dicebear.com/8.x/thumbs/svg?seed=male18', 'MALE')
ON DUPLICATE KEY UPDATE
    nickname = VALUES(nickname),
    avatar_url = VALUES(avatar_url),
    gender = VALUES(gender);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1997, 161, 48, '本科', '平面设计师',
       '浙江嘉兴', '杭州滨江区', '1万左右', '未买车', '未买房', '二年内结婚',
       '插画，咖啡，城市漫步', '有责任心，审美干净，沟通舒服',
       '性格温和，喜欢安静生活，希望遇到真诚稳定的人。', 'demo_female_9', '13800000017'
FROM users WHERE openid = 'demo-female-9'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1993, 166, 54, '硕士', '法务',
       '江苏南京', '杭州上城区', '2万左右', '已买车', '未买房', '一年内结婚',
       '读书，普拉提，旅行', '成熟稳定，尊重彼此，重视家庭',
       '工作独立，生活简单，想找一个能认真沟通的人。', 'demo_female_10', '13800000018'
FROM users WHERE openid = 'demo-female-10'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1999, 158, 46, '大专', '美容师',
       '安徽芜湖', '杭州萧山区', '8千左右', '未买车', '未买房', '三年内结婚',
       '护肤，做甜品，短途旅行', '脾气好，不抽烟，工作稳定',
       '比较顾家，喜欢把生活收拾得干净舒服。', 'demo_female_11', '13800000019'
FROM users WHERE openid = 'demo-female-11'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1996, 164, 51, '本科', '人事专员',
       '河南南阳', '杭州余杭区', '9千左右', '未买车', '未买房', '二年内结婚',
       '瑜伽，电影，养猫', '情绪稳定，真诚上进，未来在杭州',
       '慢热但真诚，喜欢稳定关系，期待双向奔赴。', 'demo_female_12', '13800000020'
FROM users WHERE openid = 'demo-female-12'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '离异', 1990, 162, 53, '本科', '银行客户经理',
       '山东济南', '杭州西湖区', '1万8左右', '已买车', '已买房', '遇到合适就结婚',
       '游泳，阅读，做饭', '成熟担当，能坦诚面对生活',
       '经济独立，生活稳定，希望找一个真诚靠谱的人。', 'demo_female_13', '13800000021'
FROM users WHERE openid = 'demo-female-13'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1995, 167, 55, '硕士', '数据产品经理',
       '浙江温州', '杭州滨江区', '2万2左右', '已买车', '未买房', '二年内结婚',
       '健身，桌游，音乐剧', '聪明真诚，边界感好，有长期计划',
       '理性也感性，工作认真，生活里喜欢轻松有趣。', 'demo_female_14', '13800000022'
FROM users WHERE openid = 'demo-female-14'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 2000, 160, 48, '本科', '小学老师',
       '江西赣州', '杭州临平区', '8千左右', '未买车', '未买房', '三年内结婚',
       '手账，唱歌，散步', '阳光善良，生活习惯好，愿意沟通',
       '性格开朗，工作稳定，想认真了解后再确定关系。', 'demo_female_15', '13800000023'
FROM users WHERE openid = 'demo-female-15'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1992, 163, 52, '本科', '外贸业务员',
       '福建厦门', '杭州钱塘区', '1万4左右', '已买车', '未买房', '一年内结婚',
       '旅行，英语，烘焙', '稳定真诚，家庭观念一致，能互相支持',
       '工作有目标，生活爱折腾新鲜事，希望关系轻松坦诚。', 'demo_female_16', '13800000024'
FROM users WHERE openid = 'demo-female-16'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1998, 157, 45, '本科', '前端开发',
       '湖南长沙', '杭州滨江区', '1万8左右', '未买车', '未买房', '二年内结婚',
       '游戏，摄影，羽毛球', '尊重女性，有责任心，情绪稳定',
       '工作之外喜欢运动和拍照，希望找一个能一起成长的人。', 'demo_female_17', '13800000025'
FROM users WHERE openid = 'demo-female-17'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1994, 169, 56, '硕士', '心理咨询助理',
       '四川成都', '杭州拱墅区', '1万2左右', '未买车', '未买房', '遇到合适就结婚',
       '阅读，冥想，展览', '温和成熟，愿意表达，价值观接近',
       '性格细腻，重视精神交流，也喜欢踏实的日常。', 'demo_female_18', '13800000026'
FROM users WHERE openid = 'demo-female-18'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1997, 176, 70, '本科', '后端开发',
       '江西宜春', '杭州滨江区', '2万左右', '未买车', '未买房', '二年内结婚',
       '健身，电影，技术博客', '真诚善良，愿意一起规划未来',
       '工作稳定，生活简单，认真寻找结婚对象。', 'demo_male_9', '13800000027'
FROM users WHERE openid = 'demo-male-9'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1990, 181, 79, '硕士', '律师',
       '江苏无锡', '杭州上城区', '3万5左右', '已买车', '已买房', '一年内结婚',
       '网球，读书，旅行', '成熟独立，沟通理性，家庭观念强',
       '事业稳定，生活自律，希望找一个能彼此欣赏的人。', 'demo_male_10', '13800000028'
FROM users WHERE openid = 'demo-male-10'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1993, 178, 74, '本科', '建筑工程师',
       '山东烟台', '杭州萧山区', '1万8左右', '已买车', '未买房', '二年内结婚',
       '钓鱼，篮球，做菜', '踏实顾家，能接受工作忙碌',
       '性格稳重，责任感强，希望关系简单真诚。', 'demo_male_11', '13800000029'
FROM users WHERE openid = 'demo-male-11'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1996, 174, 67, '大专', '摄影师',
       '浙江台州', '杭州西湖区', '1万2左右', '已买车', '未买房', '三年内结婚',
       '摄影，骑行，露营', '开朗真实，愿意分享生活',
       '自由职业但收入稳定，喜欢记录生活和旅行。', 'demo_male_12', '13800000030'
FROM users WHERE openid = 'demo-male-12'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '离异', 1988, 179, 76, '本科', '创业者',
       '河南开封', '杭州余杭区', '4万左右', '已买车', '已买房', '遇到合适就结婚',
       '跑步，茶，商业阅读', '成熟真诚，能互相理解支持',
       '经历过婚姻，更知道稳定和责任的重要。', 'demo_male_13', '13800000031'
FROM users WHERE openid = 'demo-male-13'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1995, 183, 80, '硕士', '算法工程师',
       '湖北宜昌', '杭州滨江区', '3万左右', '未买车', '未买房', '二年内结婚',
       '游泳，科幻，做饭', '聪明温柔，生活节奏接近，三观一致',
       '理工男但不木讷，喜欢稳定亲密的相处方式。', 'demo_male_14', '13800000032'
FROM users WHERE openid = 'demo-male-14'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1992, 177, 72, '本科', '运营经理',
       '安徽蚌埠', '杭州钱塘区', '1万8左右', '已买车', '已买房', '一年内结婚',
       '足球，烧烤，短途游', '性格好，愿意沟通，重视家庭',
       '工作稳定，朋友评价靠谱，希望认真进入婚姻。', 'demo_male_15', '13800000033'
FROM users WHERE openid = 'demo-male-15'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1999, 175, 65, '本科', '市场策划',
       '福建福州', '杭州拱墅区', '1万1左右', '未买车', '未买房', '三年内结婚',
       '音乐节，健身，桌游', '开朗大方，有边界感，能一起进步',
       '年轻但认真，期待先从朋友一样舒服地相处开始。', 'demo_male_16', '13800000034'
FROM users WHERE openid = 'demo-male-16'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1994, 180, 73, '硕士', '金融分析师',
       '上海', '杭州上城区', '3万左右', '已买车', '未买房', '二年内结婚',
       '高尔夫，阅读，咖啡', '价值观一致，独立温和，愿意经营家庭',
       '工作节奏较快，但会给感情留出认真相处的时间。', 'demo_male_17', '13800000035'
FROM users WHERE openid = 'demo-male-17'
ON DUPLICATE KEY UPDATE job = VALUES(job);

INSERT INTO profiles (
    user_id, marital_status, birth_year, height_cm, weight_kg, education, job,
    hometown, residence, income, car_status, house_status, marriage_plan,
    hobbies, partner_requirement, self_intro, wechat_no, phone
)
SELECT id, '未婚', 1991, 176, 71, '本科', '公务员',
       '浙江金华', '杭州临平区', '1万5左右', '已买车', '已买房', '一年内结婚',
       '爬山，书法，做饭', '踏实稳定，家庭观念强，想认真结婚',
       '生活稳定，性格平和，希望找到适合一起过日子的人。', 'demo_male_18', '13800000036'
FROM users WHERE openid = 'demo-male-18'
ON DUPLICATE KEY UPDATE job = VALUES(job);
