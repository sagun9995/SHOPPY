-- product table
CREATE TABLE product (
                         id BIGINT PRIMARY KEY,
                         title TEXT,
                         handle TEXT,
                         body_html TEXT,
                         vendor TEXT,
                         product_type TEXT,
                         tags TEXT[],
                         created_at TIMESTAMP,
                         updated_at TIMESTAMP
);

-- variant table
CREATE TABLE variant (
                         id BIGINT PRIMARY KEY,
                         product_id BIGINT REFERENCES product(id) ON DELETE CASCADE,
                         title TEXT,
                         option1 TEXT,
                         option2 TEXT,
                         sku TEXT,
                         price NUMERIC,
                         available BOOLEAN,
                         image_url TEXT
);

-- image table
CREATE TABLE image (
                       id BIGINT PRIMARY KEY,
                       product_id BIGINT REFERENCES product(id) ON DELETE CASCADE,
                       src TEXT,
                       position INT
);

CREATE TABLE product_tags (
                              product_id BIGINT NOT NULL,
                              tags TEXT,
                              CONSTRAINT fk_product_tags FOREIGN KEY (product_id) REFERENCES product(id) ON DELETE CASCADE
);
