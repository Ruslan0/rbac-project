--liquibase formatted sql
--changeset admin:1

CREATE TABLE roles (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE resource_templates (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(255) NOT NULL UNIQUE,
    description VARCHAR(255)
);

CREATE TABLE app_users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(255) NOT NULL
);

CREATE TABLE user_roles (
    user_id BIGINT NOT NULL REFERENCES app_users(id),
    role_id BIGINT NOT NULL REFERENCES roles(id),
    PRIMARY KEY (user_id, role_id)
);

CREATE TABLE permission_rules (
    id BIGSERIAL PRIMARY KEY,
    role_id BIGINT NOT NULL REFERENCES roles(id),
    resource_template_id BIGINT NOT NULL REFERENCES resource_templates(id)
);

CREATE TABLE permission_rule_operations (
    permission_rule_id BIGINT NOT NULL REFERENCES permission_rules(id),
    operations VARCHAR(255) NOT NULL
);

CREATE INDEX idx_permission_rule_lookup ON permission_rules(role_id, resource_template_id);

-- Seed Data
INSERT INTO roles (name) VALUES ('ADMIN');
INSERT INTO roles (name) VALUES ('EDITOR');

INSERT INTO resource_templates (code, description) VALUES ('PRODUCTION_PLAN', 'Production Plan Template');

INSERT INTO app_users (username) VALUES ('admin_user');
INSERT INTO app_users (username) VALUES ('editor_user');

-- admin_user (id=1) has ADMIN (id=1)
INSERT INTO user_roles (user_id, role_id) VALUES (1, 1);
-- editor_user (id=2) has EDITOR (id=2)
INSERT INTO user_roles (user_id, role_id) VALUES (2, 2);

-- Permission rule for ADMIN (id=1) on PRODUCTION_PLAN (id=1)
INSERT INTO permission_rules (role_id, resource_template_id) VALUES (1, 1);
INSERT INTO permission_rule_operations (permission_rule_id, operations) VALUES (1, 'READ');
INSERT INTO permission_rule_operations (permission_rule_id, operations) VALUES (1, 'WRITE');

-- Permission rule for EDITOR (id=2) on PRODUCTION_PLAN (id=1)
INSERT INTO permission_rules (role_id, resource_template_id) VALUES (2, 1);
INSERT INTO permission_rule_operations (permission_rule_id, operations) VALUES (2, 'READ');
