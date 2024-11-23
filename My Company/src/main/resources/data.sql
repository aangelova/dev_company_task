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



INSERT INTO game (name, release_date, price, genre, image_name) VALUES
('Cyberpunk 2077', '2020-12-10', 59.99, 'RPG', 'cyberpunk2077.jpg'),
('The Last of Us Part II', '2020-06-19', 69.99, 'ACTION', 'the_last_of_us_part_2.jpeg'),
('Uncharted 4: A Thief''s End', '2016-05-10', 55.49, 'ADVENTURE', 'uncharted_4_a_thiefs_end.jpeg'),
('Grand Theft Auto IV', '2008-04-29', 13.99, 'ADVENTURE', 'grand_theft_auto_4.jpg'),
('FIFA 06', '2005-09-30', 9.99, 'SPORTS', 'fifa_06.jpg'),
('Far Cry 3', '2012-11-29', 23.99, 'ACTION', 'far_cry_3.jpeg'),
('Microsoft Flight Simulator', '2020-08-18', 54.99, 'SIMULATION', 'microsoft_flight_simulator.jpg');


INSERT INTO game_developer (game_id, developer_id) VALUES (1, 8);
INSERT INTO game_developer (game_id, developer_id) VALUES (1, 12);
INSERT INTO game_developer (game_id, developer_id) VALUES (2, 8);
INSERT INTO game_developer (game_id, developer_id) VALUES (2, 7);
INSERT INTO game_developer (game_id, developer_id) VALUES (3, 5);
INSERT INTO game_developer (game_id, developer_id) VALUES (3, 6);
INSERT INTO game_developer (game_id, developer_id) VALUES (4, 1);
INSERT INTO game_developer (game_id, developer_id) VALUES (4, 4);
INSERT INTO game_developer (game_id, developer_id) VALUES (4, 10);
INSERT INTO game_developer (game_id, developer_id) VALUES (5, 3);
INSERT INTO game_developer (game_id, developer_id) VALUES (5, 1);
INSERT INTO game_developer (game_id, developer_id) VALUES (5, 2);
INSERT INTO game_developer (game_id, developer_id) VALUES (6, 9);
INSERT INTO game_developer (game_id, developer_id) VALUES (6, 11);
INSERT INTO game_developer (game_id, developer_id) VALUES (7, 8);
INSERT INTO game_developer (game_id, developer_id) VALUES (7, 11);
INSERT INTO game_developer (game_id, developer_id) VALUES (7, 2);
