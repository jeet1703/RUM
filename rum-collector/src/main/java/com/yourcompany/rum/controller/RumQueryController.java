package com.yourcompany.rum.controller;

import com.yourcompany.rum.service.QueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rum")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class RumQueryController {
    private final QueryService queryService;

    @GetMapping("/metrics/web-vitals")
    public List<Map<String, Object>> getWebVitals(
            @RequestParam String appName,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        return queryService.getWebVitalsMetrics(appName, startTime, endTime);
    }

    @GetMapping("/errors")
    public List<Map<String, Object>> getErrors(
            @RequestParam String appName,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        return queryService.getExceptions(appName, startTime, endTime);
    }

    @GetMapping("/events")
    public List<Map<String, Object>> getEvents(
            @RequestParam String appName,
            @RequestParam(required = false) String eventName,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        return queryService.getEvents(appName, eventName, startTime, endTime);
    }

    @GetMapping("/performance/summary")
    public Map<String, Object> getPerformanceSummary(
            @RequestParam String appName,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        return queryService.getPerformanceSummary(appName, startTime, endTime);
    }
}


