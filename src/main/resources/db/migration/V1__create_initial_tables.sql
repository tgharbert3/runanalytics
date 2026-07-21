CREATE TABLE activity_files(
	file_id UUID PRIMARY KEY,
	orginal_filename TEXT NOT NULL,
	file_hash TEXT NOT NULL,
	uploaded_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE activities(
	activity_id BIGSERIAL PRIMARY KEY,
	fit_timestamp TIMESTAMPTZ,
	total_timer_seconds DOUBLE PRECISION,
	activity_type TEXT,
	event TEXT,
	event_type TEXT,
	file_id UUID REFERENCES activity_files(file_id)
);

CREATE TABLE sessions(
	session_id BIGSERIAL PRIMARY KEY,
	message_index INTEGER,
	fit_timestamp TIMESTAMPTZ,
	started_at TIMESTAMPTZ,
	total_elapsed_time DOUBLE PRECISION,
	total_timer_time_seconds DOUBLE PRECISION,
	total_moving_time_seconds DOUBLE PRECISION,
	total_distance_meters DOUBLE PRECISION,
	total_calories INTEGER,
	average_heart_rate SMALLINT,
	maximum_heart_rate SMALLINT,
	minimum_heart_rate SMALLINT,
	average_cadence SMALLINT,
	maximum_cadence SMALLINT,
	average_speed_mps DOUBLE PRECISION,
	maximum_speed_mps DOUBLE PRECISION,
	total_ascent_meters INTEGER,
	total_descent_meters INTEGER,
	num_laps INTEGER,
	activity_id BIGINT REFERENCES activities(activity_id)
);

CREATE TABLE laps(
	lap_id BIGSERIAL PRIMARY KEY,
	message_index INTEGER,
	fit_timestamp TIMESTAMPTZ,
	started_at TIMESTAMPTZ,
	total_elapsed_time_seconds DOUBLE PRECISION,
	total_timer_time DOUBLE PRECISION,
	total_moving_time DOUBLE PRECISION,
	total_distance_meters DOUBLE PRECISION,
	total_calories INTEGER,
	average_heart_rate SMALLINT,
	maximum_heart_rate SMALLINT,
	minimum_heart_rate SMALLINT,
	average_cadence SMALLINT,
	maximum_cadence SMALLINT,
	average_speed_mps DOUBLE PRECISION,
	maximum_speed_mps DOUBLE PRECISION,
	total_ascent_meters INTEGER,
	total_descent_meters INTEGER,
	lap_trigger TEXT,
	start_latitude_degrees INTEGER,
	start_longitude_degrees INTEGER,
	end_latitide_degrees INTEGER,
	end_longitude_degrees INTEGER,
	session_id BIGINT REFERENCES sessions(session_id)
);

CREATE TABLE records(
	record_id BIGSERIAL PRIMARY KEY,
	recorded_at TIMESTAMPTZ,
	distance_meters DOUBLE PRECISION,
	latitide_degrees INTEGER,
	longitude_degrees INTEGER,
	altitude_meters DOUBLE PRECISION,
	speed_mps DOUBLE PRECISION,
	heart_rate SMALLINT,
	cadence SMALLINT,
	power_watts INTEGER,
	temperature SMALLINT,
	grade_percent DOUBLE PRECISION,
	verical_speed_mps DOUBLE PRECISION,
	lap_id BIGINT REFERENCES laps(lap_id)
);
