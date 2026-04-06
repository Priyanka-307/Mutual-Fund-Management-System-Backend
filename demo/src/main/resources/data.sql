--User data
INSERT INTO users (username, password, role, active) VALUES ('admin@123', '{noop}admin123', 'ANALYST', true);
INSERT INTO users (username, password, role, active) VALUES ('ram@123', '{noop}dist123', 'DISTRIBUTOR', true);
INSERT INTO users (username, password, role, active, distributor_id) VALUES ('priyanka@123', '{noop}user123', 'INVESTOR', true, 2);

--Mutual fund data

INSERT INTO funds (name, category, current_nav, risk_level, external_scheme_code)
VALUES ('SBI Bluechip Fund', 'EQUITY', 75.50, 'HIGH', '102885');

INSERT INTO funds (name, category, current_nav, risk_level, external_scheme_code)
VALUES ('HDFC Liquid Fund', 'DEBT', 32.10, 'LOW', '119062');

INSERT INTO funds (name, category, current_nav, risk_level, external_scheme_code)
VALUES ('ICICI Prudential', 'HYBRID', 45.00, 'MEDIUM', NULL);

INSERT INTO funds (name, category, current_nav, risk_level, external_scheme_code)
VALUES ('Axis Bluechip Fund', 'EQUITY', 52.40, 'HIGH', NULL);

INSERT INTO funds (name, category, current_nav, risk_level, external_scheme_code)
VALUES ('Tata Digital India Fund', 'EQUITY', 38.90, 'VERY HIGH', NULL);

INSERT INTO funds (name, category, current_nav, risk_level, external_scheme_code)
VALUES ('SBI Gilt Fund', 'DEBT', 24.15, 'LOW', NULL);

INSERT INTO funds (name, category, current_nav, risk_level, external_scheme_code)
VALUES ('Kotak Balanced Advantage', 'HYBRID', 31.70, 'MEDIUM', NULL);

INSERT INTO funds (name, category, current_nav, risk_level, external_scheme_code)
VALUES ('Nippon India Small Cap', 'EQUITY', 112.45, 'VERY HIGH', NULL);