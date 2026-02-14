
CREATE TABLE IF NOT EXISTS users (
    id SERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(60) NOT NULL,
    full_name VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER',
    gender CHAR(1) CHECK (gender IN ('M','F')),
    age INT,
    height_cm INT,
    weight_kg NUMERIC(5,2),
    activity_level VARCHAR(20) DEFAULT 'moderate',
    created_at TIMESTAMP DEFAULT now()
);

CREATE TABLE IF NOT EXISTS food_items (
    id SERIAL PRIMARY KEY,
    owner_id INTEGER REFERENCES users(id) ON DELETE SET NULL,
    name VARCHAR(255) NOT NULL,
    calories INT NOT NULL,
    protein_g NUMERIC(6,2) NOT NULL,
    fat_g NUMERIC(6,2) NOT NULL,
    carbs_g NUMERIC(6,2) NOT NULL,
    is_public BOOLEAN DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS recipes (
    id SERIAL PRIMARY KEY,
    owner_id INTEGER REFERENCES users(id) ON DELETE SET NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT
);

CREATE TABLE IF NOT EXISTS recipe_ingredients (
    recipe_id INTEGER REFERENCES recipes(id) ON DELETE CASCADE,
    food_id INTEGER REFERENCES food_items(id) ON DELETE CASCADE,
    amount_g NUMERIC(8,2) NOT NULL,
    PRIMARY KEY (recipe_id, food_id)
);

CREATE TABLE IF NOT EXISTS consumption_entries (
    id SERIAL PRIMARY KEY,
    user_id INTEGER REFERENCES users(id) ON DELETE CASCADE,
    entry_date DATE NOT NULL,
    item_type VARCHAR(10) NOT NULL CHECK (item_type IN ('FOOD','RECIPE')),
    item_id INTEGER NOT NULL,
    amount_g NUMERIC(8,2) NOT NULL
);
