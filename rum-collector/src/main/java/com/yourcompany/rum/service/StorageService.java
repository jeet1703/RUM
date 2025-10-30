package com.yourcompany.rum.service;

import com.yourcompany.rum.entity.*;
import com.yourcompany.rum.model.FaroPayload;
import com.yourcompany.rum.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Service
@RequiredArgsConstructor
public class StorageService {
    private final LogRepository logRepository;
    private final MetricRepository metricRepository;
    private final EventRepository eventRepository;
    private final ExceptionRepository exceptionRepository;

    public void storeLog(FaroPayload.Meta meta, String message, String level, String timestamp, String context) {
        LogEntry log = new LogEntry();
        log.setAppName(meta.getApp().getName());
        log.setAppVersion(meta.getApp().getVersion());
        log.setSessionId(meta.getSession() != null ? meta.getSession().getId() : null);
        log.setUserId(meta.getUser() != null ? meta.getUser().getId() : null);
        log.setPageUrl(meta.getPage() != null ? meta.getPage().getUrl() : null);
        log.setMessage(message);
        log.setLevel(level);
        log.setTimestamp(parseTimestamp(timestamp));
        log.setContext(context);
        logRepository.save(log);
    }

    public void storeMetric(FaroPayload.Meta meta, String type, String timestamp, String values) {
        MetricEntry metric = new MetricEntry();
        metric.setAppName(meta.getApp().getName());
        metric.setAppVersion(meta.getApp().getVersion());
        metric.setSessionId(meta.getSession() != null ? meta.getSession().getId() : null);
        metric.setUserId(meta.getUser() != null ? meta.getUser().getId() : null);
        metric.setPageUrl(meta.getPage() != null ? meta.getPage().getUrl() : null);
        metric.setMetricType(type);
        metric.setMetricValues(values);
        metric.setTimestamp(parseTimestamp(timestamp));
        metricRepository.save(metric);
    }

    public void storeEvent(FaroPayload.Meta meta, String name, String domain, String timestamp, String attributes) {
        EventEntry event = new EventEntry();
        event.setAppName(meta.getApp().getName());
        event.setSessionId(meta.getSession() != null ? meta.getSession().getId() : null);
        event.setUserId(meta.getUser() != null ? meta.getUser().getId() : null);
        event.setEventName(name);
        event.setEventDomain(domain);
        event.setAttributes(attributes);
        event.setTimestamp(parseTimestamp(timestamp));
        eventRepository.save(event);
    }

    public void storeException(FaroPayload.Meta meta, String type, String value, String stacktrace, String timestamp) {
        ExceptionEntry exception = new ExceptionEntry();
        exception.setAppName(meta.getApp().getName());
        exception.setSessionId(meta.getSession() != null ? meta.getSession().getId() : null);
        exception.setUserId(meta.getUser() != null ? meta.getUser().getId() : null);
        exception.setPageUrl(meta.getPage() != null ? meta.getPage().getUrl() : null);
        exception.setExceptionType(type);
        exception.setExceptionValue(value);
        exception.setStacktrace(stacktrace);
        exception.setTimestamp(parseTimestamp(timestamp));
        exceptionRepository.save(exception);
    }

    public void storeTrace(FaroPayload.Meta meta, String traceId, String spanId) {
        // Implement trace storage if needed
    }

    private LocalDateTime parseTimestamp(String timestamp) {
        try {
            return LocalDateTime.ofInstant(Instant.parse(timestamp), ZoneId.systemDefault());
        } catch (Exception e) {
            return LocalDateTime.now();
        }
    }
}


