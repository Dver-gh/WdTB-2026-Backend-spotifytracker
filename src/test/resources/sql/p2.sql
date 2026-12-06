insert into user_account (id, email, display_name, role, created_at) values
    (1, 'damian@x.pl', 'Damian', 'USER', current_timestamp),
    (2, 'kuba@x.pl',   'Kuba',   'USER', current_timestamp),
    (3, 'szymon@x.pl', 'Szymon', 'USER', current_timestamp);

insert into artists (id, artist_name, artist_genre, artist_followers_count, created_at) values
    (1, 'The Weeknd', 'Pop', 1000, current_timestamp);

insert into artist_albums (id, album_title, artist_id, release_date, track_count, album_type) values
    (1, 'After Hours', 1, '2020-03-20', 4, 'ALBUM');

insert into tracks (id, track_id, title, album_id, duration_ms, popularity, bpm, musical_key) values
    (1, 101, 'Blinding Lights', 1, 200000, 95, 171, 'C#min'),
    (2, 102, 'Save Your Tears', 1, 215000, 90, 118, 'C#maj');

insert into listener (id, user_account_id, display_handle, favorite_genre, country, joined_at) values
    (1, 1, 'damian_fm',  'Pop',  'PL', current_timestamp),
    (2, 2, 'kuba_beats', 'Pop',  'PL', current_timestamp),
    (3, 3, 'szymon_rx',  'Rock', 'PL', current_timestamp);

insert into favorite_track (id, listener_id, track_id, added_at, play_count) values
    (1, 1, 1, current_timestamp, 50),
    (2, 1, 2, current_timestamp, 60),
    (3, 2, 1, current_timestamp, 5),
    (4, 3, 1, current_timestamp, 30);
