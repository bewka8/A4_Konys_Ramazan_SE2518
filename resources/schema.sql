CREATE TABLE playlist (
                          id SERIAL PRIMARY KEY,
                          name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE media (
                       id SERIAL PRIMARY KEY,
                       title VARCHAR(150) NOT NULL,
                       type VARCHAR(20) NOT NULL CHECK (type IN ('SONG', 'PODCAST')),
                       artist VARCHAR(100),
                       host VARCHAR(100),
                       duration_seconds INT NOT NULL CHECK (duration_seconds > 0)
);

CREATE TABLE playlist_media (
                                playlist_id INT NOT NULL,
                                media_id INT NOT NULL,
                                PRIMARY KEY (playlist_id, media_id),
                                FOREIGN KEY (playlist_id) REFERENCES playlist(id) ON DELETE CASCADE,
                                FOREIGN KEY (media_id) REFERENCES media(id) ON DELETE CASCADE
);


INSERT INTO playlist (name) VALUES ('My Favorites');

INSERT INTO media (title, type, artist, duration_seconds)
VALUES ('Lose Yourself', 'SONG', 'Eminem', 326);

INSERT INTO media (title, type, host, duration_seconds)
VALUES ('TechTalk', 'PODCAST', 'Alex', 1800);

INSERT INTO playlist_media (playlist_id, media_id)
VALUES (1, 1), (1, 2);