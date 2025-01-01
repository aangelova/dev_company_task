-- TRUNCATE TABLE game CASCADE;
-- TRUNCATE TABLE developer CASCADE;
-- TRUNCATE TABLE game_developer;

-- Clear tables with proper order to avoid foreign key violations
DELETE FROM platform_game WHERE 1=1;
DELETE FROM game_developer WHERE 1=1;
DELETE FROM platforms WHERE 1=1;
DELETE FROM game WHERE 1=1;
DELETE FROM developer WHERE 1=1;


-- Insert developers
INSERT INTO developer (name, founded_year, country, image_name) VALUES
                                                                    ('Jacob', 1998, 'USA', 'jacob.jpg'),
                                                                    ('Anna', 1998, 'Norway', 'anna.jpg'),
                                                                    ('Jan', 1999, 'Poland', 'jan.jpg'),
                                                                    ('Daan', 1999, 'Netherlands', 'daan.jpg'),
                                                                    ('Nina', 2004, 'Italy', 'nina.jpg'),
                                                                    ('Noah', 2004, 'Belgium', 'noah.jpg'),
                                                                    ('Lia', 2009, 'Netherlands', 'lia.jpg'),
                                                                    ('Alexander', 2010, 'Bulgaria', 'alexander.jpg'),
                                                                    ('Lucas', 2003, 'Denmark', 'lucas.jpg'),
                                                                    ('Matthew', 1997, 'Malta', 'matthew.jpg'),
                                                                    ('Hugo', 2001, 'Spain', 'hugo.jpg'),
                                                                    ('Stella', 2002, 'Germany', 'stella.jpg');

-- Insert games
INSERT INTO game (name, release_date, price, genre, image_name) VALUES
                                                                    ('Cyberpunk 2077', '2020-12-10', 59.99, 'RPG', 'cyberpunk2077.jpg'),
                                                                    ('The Last of Us Part II', '2020-06-19', 69.99, 'ACTION', 'the_last_of_us_part_2.jpeg'),
                                                                    ('Uncharted 4: A Thief''s End', '2016-05-10', 55.49, 'ADVENTURE', 'uncharted_4_a_thiefs_end.jpeg'),
                                                                    ('Grand Theft Auto IV', '2008-04-29', 13.99, 'ADVENTURE', 'grand_theft_auto_4.jpg'),
                                                                    ('FIFA 06', '2005-09-30', 9.99, 'SPORTS', 'fifa_06.jpg'),
                                                                    ('Far Cry 3', '2012-11-29', 23.99, 'ACTION', 'far_cry_3.jpeg'),
                                                                    ('Microsoft Flight Simulator', '2020-08-18', 54.99, 'SIMULATION', 'microsoft_flight_simulator.jpg');

-- Insert game-developer relationships
INSERT INTO game_developer (game_id, developer_id) VALUES
                                                       ((SELECT id FROM game WHERE name = 'Cyberpunk 2077'), (SELECT id FROM developer WHERE name = 'Alexander')),
                                                       ((SELECT id FROM game WHERE name = 'Cyberpunk 2077'), (SELECT id FROM developer WHERE name = 'Stella')),
                                                       ((SELECT id FROM game WHERE name = 'The Last of Us Part II'), (SELECT id FROM developer WHERE name = 'Alexander')),
                                                       ((SELECT id FROM game WHERE name = 'The Last of Us Part II'), (SELECT id FROM developer WHERE name = 'Lia')),
                                                       ((SELECT id FROM game WHERE name = 'Uncharted 4: A Thief''s End'), (SELECT id FROM developer WHERE name = 'Nina')),
                                                       ((SELECT id FROM game WHERE name = 'Uncharted 4: A Thief''s End'), (SELECT id FROM developer WHERE name = 'Noah')),
                                                       ((SELECT id FROM game WHERE name = 'Grand Theft Auto IV'), (SELECT id FROM developer WHERE name = 'Jacob')),
                                                       ((SELECT id FROM game WHERE name = 'Grand Theft Auto IV'), (SELECT id FROM developer WHERE name = 'Daan')),
                                                       ((SELECT id FROM game WHERE name = 'Grand Theft Auto IV'), (SELECT id FROM developer WHERE name = 'Matthew')),
                                                       ((SELECT id FROM game WHERE name = 'FIFA 06'), (SELECT id FROM developer WHERE name = 'Jan')),
                                                       ((SELECT id FROM game WHERE name = 'FIFA 06'), (SELECT id FROM developer WHERE name = 'Jacob')),
                                                       ((SELECT id FROM game WHERE name = 'FIFA 06'), (SELECT id FROM developer WHERE name = 'Anna')),
                                                       ((SELECT id FROM game WHERE name = 'Far Cry 3'), (SELECT id FROM developer WHERE name = 'Lucas')),
                                                       ((SELECT id FROM game WHERE name = 'Far Cry 3'), (SELECT id FROM developer WHERE name = 'Hugo')),
                                                       ((SELECT id FROM game WHERE name = 'Microsoft Flight Simulator'), (SELECT id FROM developer WHERE name = 'Alexander')),
                                                       ((SELECT id FROM game WHERE name = 'Microsoft Flight Simulator'), (SELECT id FROM developer WHERE name = 'Hugo')),
                                                       ((SELECT id FROM game WHERE name = 'Microsoft Flight Simulator'), (SELECT id FROM developer WHERE name = 'Anna'));

-- Insert platforms
INSERT INTO platforms (name, manufacturer, release_year) VALUES
                                                             ('PlayStation', 'Sony', 1994),
                                                             ('Xbox', 'Microsoft', 2001),
                                                             ('PC', 'Various', 1981);

-- Insert platform-game relationships
INSERT INTO platform_game (platform_id, game_id) VALUES
                                                     ((SELECT id FROM platforms WHERE name = 'PC'), (SELECT id FROM game WHERE name = 'Cyberpunk 2077')),
                                                     ((SELECT id FROM platforms WHERE name = 'PC'), (SELECT id FROM game WHERE name = 'The Last of Us Part II')),
                                                     ((SELECT id FROM platforms WHERE name = 'PC'), (SELECT id FROM game WHERE name = 'Uncharted 4: A Thief''s End')),
                                                     ((SELECT id FROM platforms WHERE name = 'PC'), (SELECT id FROM game WHERE name = 'Grand Theft Auto IV')),
                                                     ((SELECT id FROM platforms WHERE name = 'PC'), (SELECT id FROM game WHERE name = 'FIFA 06')),
                                                     ((SELECT id FROM platforms WHERE name = 'PC'), (SELECT id FROM game WHERE name = 'Far Cry 3')),
                                                     ((SELECT id FROM platforms WHERE name = 'PC'), (SELECT id FROM game WHERE name = 'Microsoft Flight Simulator')),
                                                     ((SELECT id FROM platforms WHERE name = 'PlayStation'), (SELECT id FROM game WHERE name = 'Cyberpunk 2077')),
                                                     ((SELECT id FROM platforms WHERE name = 'PlayStation'), (SELECT id FROM game WHERE name = 'The Last of Us Part II')),
                                                     ((SELECT id FROM platforms WHERE name = 'PlayStation'), (SELECT id FROM game WHERE name = 'Uncharted 4: A Thief''s End')),
                                                     ((SELECT id FROM platforms WHERE name = 'PlayStation'), (SELECT id FROM game WHERE name = 'Grand Theft Auto IV')),
                                                     ((SELECT id FROM platforms WHERE name = 'PlayStation'), (SELECT id FROM game WHERE name = 'Far Cry 3')),
                                                     ((SELECT id FROM platforms WHERE name = 'Xbox'), (SELECT id FROM game WHERE name = 'The Last of Us Part II')),
                                                     ((SELECT id FROM platforms WHERE name = 'Xbox'), (SELECT id FROM game WHERE name = 'FIFA 06')),
                                                     ((SELECT id FROM platforms WHERE name = 'Xbox'), (SELECT id FROM game WHERE name = 'Far Cry 3')),
                                                     ((SELECT id FROM platforms WHERE name = 'Xbox'), (SELECT id FROM game WHERE name = 'Microsoft Flight Simulator'));
