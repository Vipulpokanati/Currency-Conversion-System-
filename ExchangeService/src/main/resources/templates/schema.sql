CREATE TABLE IF NOT EXISTS currency_exchange(
	id BIGINT PRIMARY KEY,
	conversion_rate DOUBLE NOT NULL,
	from_currency VARCHAR(225) NOT NULL,
	to_currency VARCHAR(225) NOT NULL
	);
INSERT INTO currency_exchange(id, conversion_rate, from_currency, to_currency) 
VALUES (1001, 65, 'USD', 'INR');

INSERT INTO currency_exchange(id, conversion_rate, from_currency, to_currency) 
VALUES (1002, 75, 'ASD', 'INR');

INSERT INTO currency_exchange(id, conversion_rate, from_currency, to_currency) 
VALUES (1003, 85, 'EUR', 'INR');

INSERT INTO currency_exchange(id, conversion_rate, from_currency, to_currency) 
VALUES (1004, 95, 'YEN', 'INR');

INSERT INTO currency_exchange(id, conversion_rate, from_currency, to_currency) 
VALUES (1005, 105, 'POUND', 'INR');
