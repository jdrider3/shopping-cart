INSERT INTO category (id, name, discount) VALUES (1, 'Phones', 0.03);
INSERT INTO category (id, name, discount) VALUES (2, 'Clothes', 0.10);
INSERT INTO category (id, name, discount) VALUES (3, 'Electronics', 0.06);

INSERT INTO item (name, price, category_id) VALUES ('Iphone14', 499.99, 1);
INSERT INTO item (name, price, category_id) VALUES ('Iphone15', 659.99, 1);
INSERT INTO item (name, price, category_id) VALUES ('Iphone16', 889.99, 1);

INSERT INTO item (name, price, category_id) VALUES ('Shirt', 9.99, 2);
INSERT INTO item (name, price, category_id) VALUES ('Pant', 20, 2);
INSERT INTO item (name, price, category_id) VALUES ('Jacket', 59.13, 2);

INSERT INTO item (name, price, category_id) VALUES ('HeadphonesX', 100.99, 3);
INSERT INTO item (name, price, category_id) VALUES ('HeadphonesYY', 67.56, 3);
INSERT INTO item (name, price, category_id) VALUES ('Mechanic Keyboard', 119.01, 3);
