package com.yourcompany.rum.service;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class QueryService {
    private final JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> getWebVitalsMetrics(String appName, LocalDateTime start, LocalDateTime end) {
        String sql = "select timestamp, metric_type, metric_values as values from rum_metrics where app_name = ? and timestamp between ? and ? order by timestamp";
        return jdbcTemplate.queryForList(sql, appName, start, end);
    }

    public List<Map<String, Object>> getExceptions(String appName, LocalDateTime start, LocalDateTime end) {
        String sql = "select timestamp, exception_type, exception_value from rum_exceptions where app_name = ? and timestamp between ? and ? order by timestamp";
        return jdbcTemplate.queryForList(sql, appName, start, end);
    }

    public List<Map<String, Object>> getEvents(String appName, String eventName, LocalDateTime start, LocalDateTime end) {
        String base = "select timestamp, event_name, event_domain, attributes from rum_events where app_name = ? and timestamp between ? and ?";
        if (eventName != null && !eventName.isBlank()) {
            base += " and event_name = ?";
            return jdbcTemplate.queryForList(base + " order by timestamp", appName, start, end, eventName);
        }
        return jdbcTemplate.queryForList(base + " order by timestamp", appName, start, end);
    }

    public Map<String, Object> getPerformanceSummary(String appName, LocalDateTime start, LocalDateTime end) {
        String sql = "select " +
                "avg(case when metric_type='web_vitals_lcp' then JSON_VALUE(metric_values, '$.value' RETURNING DOUBLE) end) as avg_lcp, " +
                "avg(case when metric_type='web_vitals_fid' then JSON_VALUE(metric_values, '$.value' RETURNING DOUBLE) end) as avg_fid, " +
                "avg(case when metric_type='web_vitals_cls' then JSON_VALUE(metric_values, '$.value' RETURNING DOUBLE) end) as avg_cls " +
                "from rum_metrics where app_name = ? and timestamp between ? and ?";
        return jdbcTemplate.queryForMap(sql, appName, start, end);
    }
}


