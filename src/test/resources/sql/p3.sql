insert into artists (id, artist_name, artist_genre, artist_followers_count, created_at) values
    (1, 'The Weeknd', 'Pop', 1000, current_timestamp),
    (2, 'Dua Lipa',   'Pop', 2000, current_timestamp);

insert into artist_albums (id, album_title, artist_id, release_date, track_count, album_type) values
    (1, 'After Hours',      1, '2020-03-20', 14, 'ALBUM'),
    (2, 'Dawn FM',          1, '2022-01-07',  5, 'ALBUM'),
    (3, 'Future Nostalgia', 2, '2020-03-27', 11, 'ALBUM');
