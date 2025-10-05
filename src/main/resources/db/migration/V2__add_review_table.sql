CREATE TABLE review (
                        id BIGSERIAL PRIMARY KEY,
                        product_id BIGINT NOT NULL REFERENCES product(id) ON DELETE CASCADE,
                        rating INT NOT NULL DEFAULT 0,
                        comment TEXT,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
