-- ======================
-- ACCOUNTS MODULE
-- ======================

-- Insert Sellers
INSERT INTO accounts.sellers (id, nickname, reputation_level, created_at, updated_at) VALUES
('7f0c20da-171e-47a3-b34d-2a24dc3c6d92', 'FashionHub', 'PLATINUM', NOW(), NOW()),
('022605af-3c9f-4b58-9e63-ff83a986543e', 'HomeDecor', 'SILVER', NOW(), NOW());

-- ======================
-- CATALOG MODULE
-- ======================

-- Insert Items
INSERT INTO catalog.items (id, seller_id, title, description, base_price, currency, condition, variation_axes, created_at, updated_at) VALUES
-- FashionHub
('1edfded8-fcd1-475e-bdaf-b26a394c786d', '7f0c20da-171e-47a3-b34d-2a24dc3c6d92',
    'Classic Cotton T-Shirt',
    'Premium 100% organic cotton t-shirt. Available in multiple colors and sizes. Comfortable and durable.',
    24.99, 'USD', 'NEW', '["color", "size"]'::jsonb, NOW(), NOW()),
('5c2e9dd7-f4ce-42c3-8142-e703d5560941', '7f0c20da-171e-47a3-b34d-2a24dc3c6d92',
    'Slim Fit Jeans',
    'Modern slim fit jeans with stretch fabric for ultimate comfort. Classic 5-pocket design.',
    59.99, 'USD', 'NEW', '["size", "inseam"]'::jsonb, NOW(), NOW()),
-- HomeDecor
('ba8fd2a9-6af9-415d-b119-5ae6c6bc7bd7', '022605af-3c9f-4b58-9e63-ff83a986543e',
    'Modern Table Lamp',
    'Contemporary design with LED bulb included. Adjustable brightness levels. Perfect for bedroom or office.',
    39.99, 'USD', 'USED', '["finish"]'::jsonb, NOW(), NOW()),
('2fba430f-8d51-4c63-b574-1a6ef0b31d47', '022605af-3c9f-4b58-9e63-ff83a986543e',
    'Modern Table Lamp [No variations] [No pictures]',
    'Contemporary design with LED bulb included. Adjustable brightness levels. Perfect for bedroom or office.',
    39.99, 'USD', 'USED', '["finish"]'::jsonb, NOW(), NOW()),
('85fee828-541f-4763-967d-a83b24095aaf', 'ada6e37a-ef62-46c5-81fe-5bb4b5464b68',
    'No Seller',
    'Sould return error',
    39.99, 'USD', 'USED', '["finish"]'::jsonb, NOW(), NOW());

-- Insert Variations
INSERT INTO catalog.variations (id, item_id, attributes, price, quantity, sku, gtin, created_at, updated_at) VALUES
-- T-Shirt variations
('1efe4129-f9bb-43b7-8267-0faa26b8651a', '1edfded8-fcd1-475e-bdaf-b26a394c786d',
    '{"color": "white", "size": "S"}'::jsonb, 24.99, 100, 'TS-WHT-S', '1234567890021', NOW(), NOW()),
('e1a313c3-9dbb-426c-953e-668b2ff6a04b', '1edfded8-fcd1-475e-bdaf-b26a394c786d',
    '{"color": "white", "size": "M"}'::jsonb, 24.99, 150, 'TS-WHT-M', '1234567890022', NOW(), NOW()),
('0b7ecc27-9924-4f32-ae05-5d16d7021944', '1edfded8-fcd1-475e-bdaf-b26a394c786d',
    '{"color": "white", "size": "L"}'::jsonb, 24.99, 120, 'TS-WHT-L', '1234567890023', NOW(), NOW()),
('34d89d82-9ec1-45fd-a9b1-05c4691204b3', '1edfded8-fcd1-475e-bdaf-b26a394c786d',
    '{"color": "black", "size": "M"}'::jsonb, 24.99, 80, 'TS-BLK-M', '1234567890024', NOW(), NOW()),
('0fb70e3e-bdb9-4b9a-9448-7a094e63c670', '1edfded8-fcd1-475e-bdaf-b26a394c786d',
    '{"color": "navy", "size": "L"}'::jsonb, 24.99, 90, 'TS-NVY-L', '1234567890025', NOW(), NOW()),
-- Jeans variations
('2647267b-f5ae-4429-aeb7-d6ab6828ccd3', '5c2e9dd7-f4ce-42c3-8142-e703d5560941',
    '{"size": "30", "inseam": "30"}'::jsonb, 59.99, 40, 'JN-30-30', '1234567890031', NOW(), NOW()),
('f0a3f64c-4c0b-4a49-9087-bf97e749ffa0', '5c2e9dd7-f4ce-42c3-8142-e703d5560941',
    '{"size": "32", "inseam": "32"}'::jsonb, 59.99, 60, 'JN-32-32', '1234567890032', NOW(), NOW()),
('e5131d40-66ae-47f4-857e-f2533db6f45b', '5c2e9dd7-f4ce-42c3-8142-e703d5560941',
    '{"size": "34", "inseam": "32"}'::jsonb, 59.99, 45, 'JN-34-32', '1234567890033', NOW(), NOW()),
-- Table Lamp variations
('5e5cedbe-6033-43cf-b1dc-da4f722c4ecd', 'ba8fd2a9-6af9-415d-b119-5ae6c6bc7bd7',
    '{"finish": "brushed nickel"}'::jsonb, 39.99, 25, 'TL-BRN', '1234567890041', NOW(), NOW()),
('7a6a2e4c-d01b-4406-bd47-6758b8ad02f6', 'ba8fd2a9-6af9-415d-b119-5ae6c6bc7bd7',
    '{"finish": "matte black"}'::jsonb, 39.99, 30, 'TL-BLK', '1234567890042', NOW(), NOW()),
('3987826b-e0c6-4359-bae9-c1dd16f408b7', 'ba8fd2a9-6af9-415d-b119-5ae6c6bc7bd7',
    '{"finish": "brass"}'::jsonb, 44.99, 15, 'TL-BRS', '1234567890043', NOW(), NOW());

-- Insert Pictures
INSERT INTO catalog.pictures (id, item_id, url, is_thumbnail, created_at, updated_at) VALUES
-- T-Shirt pictures
('5d24c0e5-9a4c-44f8-8a3f-4946d39e99b2', '1edfded8-fcd1-475e-bdaf-b26a394c786d',
    'https://example.com/products/tshirt-white-front.jpg', true, NOW(), NOW()),
('caab1b79-e555-48bf-a54a-738c362e5adf', '1edfded8-fcd1-475e-bdaf-b26a394c786d',
    'https://example.com/products/tshirt-colors.jpg', false, NOW(), NOW()),
-- Jeans pictures
('eee32c68-979b-496a-a246-ae0bea50b954', '5c2e9dd7-f4ce-42c3-8142-e703d5560941',
    'https://example.com/products/jeans-slim-fit.jpg', true, NOW(), NOW()),
('d385378f-821e-4a4f-8816-a9013d4a51a5', '5c2e9dd7-f4ce-42c3-8142-e703d5560941',
    'https://example.com/products/jeans-detail.jpg', false, NOW(), NOW()),
-- Table Lamp pictures
('cfe77eb0-7712-4dee-b769-3dce9b7edee6', 'ba8fd2a9-6af9-415d-b119-5ae6c6bc7bd7',
    'https://example.com/products/lamp-nickel.jpg', true, NOW(), NOW()),
('055342a1-7259-4d34-a254-147c85e6cdb2', 'ba8fd2a9-6af9-415d-b119-5ae6c6bc7bd7',
    'https://example.com/products/lamp-black.jpg', false, NOW(), NOW()),
('ee292bdf-c5ca-4254-aa8c-f414921d0a42', 'ba8fd2a9-6af9-415d-b119-5ae6c6bc7bd7',
    'https://example.com/products/lamp-brass.jpg', false, NOW(), NOW());
