DROP TABLE IF EXISTS tb_user;

CREATE TABLE tb_user (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    name VARCHAR(255) NOT NULL,
    use_yn VARCHAR(1) DEFAULT 'Y',
    reg_date TIMESTAMP,
    mod_date TIMESTAMP,
    modifier VARCHAR(255)
);
