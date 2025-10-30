-- Logs table
CREATE TABLE IF NOT EXISTS rum_logs (
    id BIGSERIAL PRIMARY KEY,
    app_name VARCHAR(255),
    app_version VARCHAR(100),
    session_id VARCHAR(255),
    user_id VARCHAR(255),
    page_url TEXT,
    message TEXT,
    level VARCHAR(50),
    timestamp TIMESTAMP,
    context JSONB,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Metrics table (Web Vitals, Performance)
CREATE TABLE IF NOT EXISTS rum_metrics (
    id BIGSERIAL PRIMARY KEY,
    app_name VARCHAR(255),
    app_version VARCHAR(100),
    session_id VARCHAR(255),
    user_id VARCHAR(255),
    page_url TEXT,
    metric_type VARCHAR(100),
    metric_values JSONB,
    timestamp TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Events table (User Interactions)
CREATE TABLE IF NOT EXISTS rum_events (
    id BIGSERIAL PRIMARY KEY,
    app_name VARCHAR(255),
    session_id VARCHAR(255),
    user_id VARCHAR(255),
    event_name VARCHAR(255),
    event_domain VARCHAR(255),
    attributes JSONB,
    timestamp TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Exceptions table
CREATE TABLE IF NOT EXISTS rum_exceptions (
    id BIGSERIAL PRIMARY KEY,
    app_name VARCHAR(255),
    session_id VARCHAR(255),
    user_id VARCHAR(255),
    page_url TEXT,
    exception_type VARCHAR(255),
    exception_value TEXT,
    stacktrace TEXT,
    timestamp TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Indexes for better query performance
CREATE INDEX IF NOT EXISTS idx_logs_app_timestamp ON rum_logs(app_name, timestamp DESC);
CREATE INDEX IF NOT EXISTS idx_logs_session ON rum_logs(session_id);
CREATE INDEX IF NOT EXISTS idx_metrics_app_timestamp ON rum_metrics(app_name, timestamp DESC);
CREATE INDEX IF NOT EXISTS idx_metrics_type ON rum_metrics(metric_type);
CREATE INDEX IF NOT EXISTS idx_events_app_timestamp ON rum_events(app_name, timestamp DESC);
CREATE INDEX IF NOT EXISTS idx_exceptions_app_timestamp ON rum_exceptions(app_name, timestamp DESC);

