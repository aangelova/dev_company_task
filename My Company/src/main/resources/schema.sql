-- Drop existing tables if they exist
DROP TABLE IF EXISTS platform_game;
DROP TABLE IF EXISTS platforms;
DROP TABLE IF EXISTS game_developer;
DROP TABLE IF EXISTS developer;
DROP TABLE IF EXISTS game;

-- Create game table
CREATE TABLE game (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                      name VARCHAR(100) NOT NULL,
                      release_date DATE NOT NULL,
                      price DECIMAL(10, 2) NOT NULL,
                      genre VARCHAR(50) NOT NULL,
                      image_name VARCHAR(100)
);

-- Create developer table
CREATE TABLE developer (
                           id INT AUTO_INCREMENT PRIMARY KEY,
                           name VARCHAR(100) NOT NULL,
                           founded_year INT NOT NULL,
                           country VARCHAR(100) NOT NULL,
                           image_name VARCHAR(100)
);

-- Create game_developer table (many-to-many relationship)
CREATE TABLE game_developer (
                                game_id INT NOT NULL,
                                developer_id INT NOT NULL,
                                PRIMARY KEY(game_id, developer_id),
                                FOREIGN KEY(game_id) REFERENCES game(id) ON DELETE CASCADE,
                                FOREIGN KEY(developer_id) REFERENCES developer(id) ON DELETE CASCADE
);

-- Create platforms table
CREATE TABLE platforms (
                           id INT AUTO_INCREMENT PRIMARY KEY,
                           name VARCHAR(100) NOT NULL,
                           manufacturer VARCHAR(100) NOT NULL,
                           release_year INT NOT NULL
);

-- Create platform_game table (many-to-many relationship)
CREATE TABLE platform_game (
                               platform_id INT NOT NULL,
                               game_id INT NOT NULL,
                               PRIMARY KEY(platform_id, game_id),
                               FOREIGN KEY(platform_id) REFERENCES platforms(id) ON DELETE CASCADE,
                               FOREIGN KEY(game_id) REFERENCES game(id) ON DELETE CASCADE
);

-- Reset auto-increment sequences (if necessary)
ALTER TABLE game ALTER COLUMN id RESTART WITH (SELECT MAX(id) + 1 FROM game);
ALTER TABLE platforms ALTER COLUMN id RESTART WITH (SELECT MAX(id) + 1 FROM platforms);

-- Optional cleanup for initial rows
DELETE FROM game WHERE id = 1;
