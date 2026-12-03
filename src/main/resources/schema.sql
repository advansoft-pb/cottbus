CREATE TABLE IF NOT EXISTS order_entity
(
    id               uuid           NOT NULL,
    customer_id      uuid          ,--NOT NULL,
    restaurant_id    uuid          ,--NOT NULL,
    price            NUMERIC(10, 2),--NOT NULL,
    status           SMALLINT       NOT NULL,
    creation_date    TIMESTAMP      NOT NULL,
    failure_messages VARCHAR(255),
    text             VARCHAR(255),
    CONSTRAINT order_entity_pkey PRIMARY KEY (id)
);
