DROP TABLE IF EXISTS game;
CREATE TABLE game (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                      name VARCHAR(100) NOT NULL,
                      release_date DATE NOT NULL,
                      price DECIMAL(10, 2) NOT NULL,
                      genre VARCHAR(50) NOT NULL,
                      image_name VARCHAR(100)
);

DROP TABLE IF EXISTS developer;
CREATE TABLE developer (
                           id INT AUTO_INCREMENT PRIMARY KEY,
                           name VARCHAR(100) NOT NULL,
                           founded_year INT NOT NULL,
                           country VARCHAR(100) NOT NULL,
                           image_name VARCHAR(100)
);

DROP TABLE IF EXISTS game_developer;
CREATE TABLE game_developer (
                                game_id INT NOT NULL,
                                developer_id INT NOT NULL,
                                PRIMARY KEY(game_id,developer_id),
                                FOREIGN KEY(game_id) REFERENCES game(id) ON DELETE CASCADE,
                                FOREIGN KEY(developer_id) REFERENCES developer(id) ON DELETE CASCADE

);

ALTER TABLE game ALTER COLUMN id RESTART WITH (SELECT MAX(id) + 1 FROM game);
DELETE FROM game WHERE id = 1;