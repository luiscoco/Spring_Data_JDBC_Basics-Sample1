INSERT INTO "orders" ("CUSTOMER") VALUES ('Bob');
INSERT INTO "orders" ("CUSTOMER") VALUES ('Carol');

INSERT INTO "line_items" ("ORDER_ID", "PRODUCT", "QUANTITY", "PRICE")
VALUES (1, 'Sample Book', 1, 19.99);

INSERT INTO "line_items" ("ORDER_ID", "PRODUCT", "QUANTITY", "PRICE")
VALUES (2, 'Another Book', 2, 24.90);
