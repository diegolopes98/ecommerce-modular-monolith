CREATE SCHEMA IF NOT EXISTS catalog;

--
DO $$ BEGIN
    CREATE TYPE catalog.condition AS ENUM ('NEW', 'USED');
EXCEPTION
    WHEN duplicate_object THEN null;
END $$;

--
CREATE TABLE IF NOT EXISTS catalog.items(
    id UUID PRIMARY KEY,
    seller_id UUID NOT NULL,
    title VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    base_price DECIMAL(19, 2) NOT NULL,
    currency VARCHAR(3) NOT NULL,
    condition catalog.condition NOT NULL,
    variation_axes JSONB NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_items_seller ON catalog.items USING BTREE (seller_id);

--
CREATE TABLE IF NOT EXISTS catalog.variations (
    id UUID PRIMARY KEY,
    item_id UUID NOT NULL,
    attributes JSONB NOT NULL,
    price DECIMAL(19, 2) NOT NULL,
    quantity INT NOT NULL,
    sku VARCHAR(100) NOT NULL,
    gtin VARCHAR(14) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_variations_items FOREIGN KEY (item_id) REFERENCES catalog.items(id) ON DELETE RESTRICT
);

CREATE INDEX IF NOT EXISTS idx_variations_item ON catalog.variations USING BTREE (item_id);

--
CREATE TABLE IF NOT EXISTS catalog.pictures (
    id UUID PRIMARY KEY,
    item_id UUID NOT NULL,
    url VARCHAR(500) NOT NULL,
    is_thumbnail BOOLEAN DEFAULT FALSE NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_pictures_items FOREIGN KEY (item_id) REFERENCES catalog.items(id) ON DELETE RESTRICT
);

CREATE INDEX IF NOT EXISTS idx_pictures_item ON catalog.pictures USING BTREE (item_id);
