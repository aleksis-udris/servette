DROP SCHEMA IF EXISTS music_service CASCADE;
CREATE SCHEMA IF NOT EXISTS music_service;
SET search_path TO music_service;

CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TYPE file_format AS ENUM('FLAC', 'MP3', 'WAV', 'AAC', 'AIFF');

CREATE TYPE audio_quality AS ENUM('FAIR', 'GOOD', 'GREAT', 'LOSSLESS');

CREATE TYPE album_type AS ENUM('ALBUM', 'EP', 'SINGLE');

CREATE TYPE device_type AS ENUM('MOBILE', 'COMPUTER', 'TV');

CREATE TYPE plan_tier AS ENUM('BASIC', 'PREMIUM');

CREATE TYPE visibility AS ENUM('PUBLIC', 'PRIVATE', 'PRIVILEGED');

CREATE TYPE song_state AS ENUM('SUGGESTED', 'ACCEPTED', 'REJECTED');

CREATE TYPE lyric_format AS ENUM('LRC', 'TTML', 'PLAIN_TEXT');

CREATE TYPE artist_involvement AS ENUM('PRIMARY', 'COLLABORATOR', 'PRODUCER', 'COMPOSER', 'LYRICIST');

DROP TABLE IF EXISTS artist;
CREATE TABLE IF NOT EXISTS artist (
	artist_id UUID PRIMARY KEY DEFAULT uuid_generate_v1(),
	"name" varchar NOT NULL,
	biography text,
	country varchar,
	formed_year int NOT NULL,
	img_bucket varchar NOT NULL,
	img_storage_key varchar NOT NULL,
	verified_at timestamp,
	created_at timestamp DEFAULT current_timestamp NOT NULL
);

CREATE INDEX ON artist("name");

DROP TABLE IF EXISTS album;
CREATE TABLE IF NOT EXISTS album (
	album_id UUID PRIMARY KEY DEFAULT uuid_generate_v1(),
	title varchar NOT NULL,
	img_bucket varchar NOT NULL,
	img_storage_key varchar NOT NULL,
	release_date date,
	"type" album_type,
	"label" varchar,
	total_tracks int,
	duration_ms int,
	created_at timestamp DEFAULT current_timestamp
);

CREATE INDEX ON album(title);

DROP TABLE IF EXISTS artist_album;
CREATE TABLE IF NOT EXISTS artist_album (
	artist_id UUID REFERENCES artist(artist_id) ON DELETE CASCADE,
	album_id UUID REFERENCES album(album_id) ON DELETE CASCADE,
	PRIMARY KEY (artist_id, album_id)
);

CREATE INDEX ON artist_album(album_id);

DROP TABLE IF EXISTS song;
CREATE TABLE IF NOT EXISTS song (
	song_id UUID PRIMARY KEY DEFAULT uuid_generate_v1(),
	album_id UUID REFERENCES album(album_id) ON DELETE RESTRICT,
	title varchar,
	duration_ms int,
	track_num int,
	explicit bool,
	isrc varchar UNIQUE,
	"language" varchar,
	lyrics varchar,
	bpm int,
	key_signature varchar,
	created_at timestamp DEFAULT current_timestamp
);

CREATE INDEX song_title_idx ON song(title);
CREATE INDEX song_album_idx ON song(album_id);

DROP TABLE IF EXISTS artist_song;
CREATE TABLE IF NOT EXISTS artist_song (
	artist_id UUID REFERENCES artist(artist_id) ON DELETE CASCADE,
	song_id UUID REFERENCES song(song_id) ON DELETE CASCADE,
	artist_type artist_involvement NOT NULL,
	PRIMARY KEY (artist_id, song_id)
);

CREATE INDEX artist_song_song_idx ON artist_song(song_id);


DROP TABLE IF EXISTS lyrics;
CREATE TABLE IF NOT EXISTS lyrics (
	lyric_id UUID PRIMARY KEY DEFAULT uuid_generate_v1(),
	song_id UUID REFERENCES song(song_id) ON DELETE SET NULL,
	storage_key varchar NOT NULL,
	bucket varchar NOT NULL,
	format lyric_format NOT NULL
);

CREATE INDEX lyrics_song_id_index ON lyrics (song_id);

DROP TABLE IF EXISTS audio_file;
CREATE TABLE IF NOT EXISTS audio_file (
	file_id UUID PRIMARY KEY DEFAULT uuid_generate_v1(),
	song_id UUID REFERENCES song(song_id) ON DELETE SET NULL,
	storage_key varchar NOT NULL,
	bucket varchar NOT NULL,
	format file_format NOT NULL,
	bitrate_kbps int,
	file_size_bytes int,
	checksum_md5 varchar UNIQUE,
	cdn_url varchar,
	quality_tier audio_quality
);

CREATE INDEX ON audio_file(song_id);

DROP TABLE IF EXISTS "user";
CREATE TABLE IF NOT EXISTS "user" (
	user_id UUID PRIMARY KEY DEFAULT uuid_generate_v1(),
	email varchar UNIQUE,
	"password" varchar,
	"name" varchar,
	surname varchar,
	username varchar UNIQUE,
	img_bucket varchar NOT NULL,
	img_storage_key varchar NOT NULL,
	date_of_birth date,
	country varchar,
	plan plan_tier,
	active bool,
	last_active timestamp,
	created_at timestamp DEFAULT current_timestamp,
	deleted_at timestamp
);

CREATE INDEX user_username_idx ON music_service."user"(username);
CREATE INDEX user_email_idx ON music_service."user"(email);

CREATE TABLE music_service.refresh_token (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    token VARCHAR(255) NOT NULL UNIQUE,
    user_id UUID NOT NULL REFERENCES music_service."user"(user_id) ON DELETE CASCADE,
    expires_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT current_timestamp
);

CREATE INDEX idx_refresh_token_user_id ON music_service.refresh_token (user_id);

DROP TABLE IF EXISTS device;
CREATE TABLE IF NOT EXISTS device (
	device_id UUID PRIMARY KEY DEFAULT uuid_generate_v1(),
	user_id UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
	"type" device_type,
	verified_at timestamp,
	created_at timestamp default current_timestamp not null
);

CREATE INDEX ON device(user_id);

DROP TABLE IF EXISTS playlist;
CREATE TABLE IF NOT EXISTS playlist (
	playlist_id UUID PRIMARY KEY DEFAULT uuid_generate_v1(),
	user_id UUID REFERENCES "user"(user_id) ON DELETE SET NULL,
	title varchar,
	description varchar,
	img_bucket varchar NOT NULL,
	img_storage_key varchar NOT NULL,
	playlist_visibility visibility,
	total_tracks int,
	created_at timestamp DEFAULT current_timestamp,
	updated_at timestamp
);

CREATE INDEX ON playlist(user_id);

DROP TABLE IF EXISTS playlist_song;
CREATE TABLE IF NOT EXISTS playlist_song (
	playlist_song_id UUID PRIMARY KEY DEFAULT uuid_generate_v1(),
	playlist_id UUID REFERENCES playlist(playlist_id) ON DELETE CASCADE,
	song_id UUID REFERENCES song(song_id) ON DELETE CASCADE,
	user_id UUID REFERENCES "user"(user_id) ON DELETE SET NULL,
	"position" int NOT NULL,
	added_at timestamp DEFAULT current_timestamp,
	CONSTRAINT unique_playlist_position 
		UNIQUE (playlist_id, "position")
);

CREATE INDEX ON playlist_song(song_id);

DROP TABLE IF EXISTS allowed_editor;
CREATE TABLE IF NOT EXISTS allowed_editor (
	playlist_id UUID REFERENCES playlist(playlist_id) ON DELETE CASCADE,
	user_id UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
	allowed_at timestamp DEFAULT current_timestamp,
	PRIMARY KEY(playlist_id, user_id)
);

CREATE INDEX ON allowed_editor(playlist_id);
CREATE INDEX ON allowed_editor(user_id);

DROP TABLE IF EXISTS user_followed_user;
CREATE TABLE IF NOT EXISTS user_followed_user (
	user_id UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
	followed_user_id UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
	followed_at timestamp DEFAULT current_timestamp,
	PRIMARY KEY(user_id, followed_user_id),
	CHECK (user_id <> followed_user_id)
);

CREATE INDEX ON user_followed_user(followed_user_id);

DROP TABLE IF EXISTS user_blocked_user;
CREATE TABLE IF NOT EXISTS user_blocked_user (
	user_id UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
	blocked_user_id UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
	blocked_at timestamp DEFAULT current_timestamp,
	PRIMARY KEY(user_id, blocked_user_id),
	CHECK (user_id <> blocked_user_id)
);

CREATE INDEX ON user_blocked_user(blocked_user_id);

DROP TABLE IF EXISTS user_followed_artist;
CREATE TABLE IF NOT EXISTS user_followed_artist (
	user_id UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
	artist_id UUID REFERENCES artist(artist_id) ON DELETE CASCADE,
	followed_at timestamp DEFAULT current_timestamp,
	PRIMARY KEY(user_id, artist_id)
);

CREATE INDEX ON user_followed_artist(artist_id);

DROP TABLE IF EXISTS user_saved_album;
CREATE TABLE IF NOT EXISTS user_saved_album (
	user_id UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
	album_id UUID REFERENCES album(album_id) ON DELETE CASCADE,
	saved_at timestamp DEFAULT current_timestamp,
	PRIMARY KEY(user_id, album_id)
);

CREATE INDEX ON user_saved_album(album_id);

DROP TABLE IF EXISTS user_favorite_song;
CREATE TABLE IF NOT EXISTS user_favorite_song (
	user_id UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
	song_id UUID REFERENCES song(song_id) ON DELETE CASCADE,
	favorited_at timestamp DEFAULT current_timestamp,
	PRIMARY KEY (user_id, song_id)
);

CREATE INDEX ON user_favorite_song(song_id);

DROP TABLE IF EXISTS user_saved_playlist;
CREATE TABLE IF NOT EXISTS user_saved_playlist (
	user_id UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
	playlist_id UUID REFERENCES playlist(playlist_id) ON DELETE CASCADE,
	saved_at timestamp DEFAULT current_timestamp,
	PRIMARY KEY(user_id, playlist_id)
);

CREATE INDEX ON user_saved_playlist(playlist_id);

DROP TABLE IF EXISTS user_superfavorited_song;
CREATE TABLE IF NOT EXISTS user_superfavorited_song (
	user_id UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
	song_id UUID REFERENCES song(song_id) ON DELETE CASCADE,
	favorited_at timestamp DEFAULT current_timestamp,
	PRIMARY KEY (user_id)
);

DROP TABLE IF EXISTS friendship_song RESTRICT;
CREATE TABLE IF NOT EXISTS friendship_song (
    friendship_song_id UUID PRIMARY KEY DEFAULT uuid_generate_v1(),
    user_id            UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
    second_user_id     UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
    song_id            UUID REFERENCES song(song_id) ON DELETE CASCADE,
    "state"            song_state,
    created_at         timestamp DEFAULT current_timestamp NOT NULL,
    accepted_at        timestamp,
    expires_by         timestamp,

    CONSTRAINT chk_different_users CHECK (user_id <> second_user_id),

    CONSTRAINT chk_state_timestamps CHECK (
        ("state" = 'ACCEPTED' AND accepted_at IS NOT NULL AND expires_by IS NOT NULL AND expires_by > accepted_at) OR
        ("state" IN ('SUGGESTED', 'REJECTED') AND accepted_at IS NULL AND expires_by IS NULL)
    ),

    CONSTRAINT excl_no_overlapping_active_song
        EXCLUDE USING gist (
            (LEAST(user_id, second_user_id)) WITH =,
            (GREATEST(user_id, second_user_id)) WITH =,
            tsrange(accepted_at, expires_by, '[)') WITH &&
        )
        WHERE ("state" = 'ACCEPTED')
);

DROP TABLE IF EXISTS user_history;
CREATE TABLE IF NOT EXISTS user_history (
	playback_id UUID PRIMARY KEY DEFAULT uuid_generate_v1(),
	user_id UUID REFERENCES "user"(user_id) ON DELETE CASCADE,
	device_id UUID REFERENCES device(device_id) ON DELETE SET NULL,
	song_id UUID REFERENCES song(song_id) ON DELETE SET NULL,
	file_id UUID REFERENCES audio_file(file_id) ON DELETE SET NULL,
	played_at timestamp DEFAULT current_timestamp,
	listened_for_ms int,
	skipped_at_ms int,
	ip_country varchar
);

CREATE INDEX user_history_user_idx ON user_history(user_id);
CREATE INDEX user_history_song_idx ON user_history(song_id);

DROP TABLE IF EXISTS mood;
CREATE TABLE IF NOT EXISTS mood (
	mood_id UUID PRIMARY KEY DEFAULT uuid_generate_v1(),
	"name" varchar,
	description varchar,
	color_hex varchar,
	created_at timestamp DEFAULT current_timestamp NOT NULL
);

DROP TABLE IF EXISTS genre;
CREATE TABLE IF NOT EXISTS genre(
	genre_id UUID PRIMARY KEY DEFAULT uuid_generate_v1(),
	parent_genre_id UUID REFERENCES genre(genre_id) ON DELETE CASCADE,
	"name" varchar,
	description varchar,
	created_at timestamp DEFAULT current_timestamp NOT NULL
);

DROP TABLE IF EXISTS song_mood;
CREATE TABLE IF NOT EXISTS song_mood (
	song_id UUID REFERENCES song(song_id) ON DELETE CASCADE,
	mood_id UUID REFERENCES mood(mood_id) ON DELETE CASCADE,
	PRIMARY KEY(mood_id, song_id)
);

CREATE INDEX ON song_mood(song_id);

DROP TABLE IF EXISTS song_genre;
CREATE TABLE IF NOT EXISTS song_genre (
	song_id UUID REFERENCES song(song_id) ON DELETE CASCADE,
	genre_id UUID REFERENCES genre(genre_id) ON DELETE CASCADE,
	PRIMARY KEY(genre_id, song_id)
);

CREATE INDEX ON song_genre(song_id);

DROP VIEW IF EXISTS user_friendship;
CREATE VIEW user_friendship AS
SELECT f1.user_id, f1.followed_user_id AS friend_id
	FROM user_followed_user f1
	JOIN user_followed_user f2
		ON f1.followed_user_id = f2.user_id AND f2.followed_user_id = f1.user_id
	WHERE NOT EXISTS (
	SELECT 1 FROM user_blocked_user b
		WHERE (b.user_id = f1.user_id AND b.blocked_user_id = f1.followed_user_id)
			OR (b.user_id = f2.user_id AND b.blocked_user_id = f2.followed_user_id)
	);

DROP MATERIALIZED VIEW IF EXISTS song_stats_mv;
CREATE MATERIALIZED VIEW song_stats_mv AS
SELECT
	song_id,
	COUNT(*) AS total_plays
FROM user_history
GROUP BY song_id;

DROP VIEW IF EXISTS album_stats;
CREATE VIEW album_stats AS
SELECT
	s.album_id,
	COALESCE(SUM(ssm.total_plays), 0) AS total_listens
FROM song AS s
LEFT JOIN song_stats_mv AS ssm ON s.song_id = ssm.song_id
GROUP BY s.album_id;

DROP MATERIALIZED VIEW IF EXISTS artist_monthly_listeners;
CREATE MATERIALIZED VIEW artist_monthly_listeners AS
SELECT
	sa.artist_id,
	COUNT(DISTINCT uh.user_id) AS monthly_listeners
FROM user_history AS uh 
JOIN artist_song AS sa ON uh.song_id = sa.song_id
WHERE uh.played_at >= NOW() - INTERVAL '30 days'
GROUP BY sa.artist_id;