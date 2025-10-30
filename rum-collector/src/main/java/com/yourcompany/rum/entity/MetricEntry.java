package com.yourcompany.rum.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "rum_metrics")
@Getter
@Setter
public class MetricEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "app_name")
    private String appName;

    @Column(name = "app_version")
    private String appVersion;

    @Column(name = "session_id")
    private String sessionId;

    @Column(name = "user_id")
    private String userId;

    @Column(name = "page_url")
    private String pageUrl;

    @Column(name = "metric_type")
    private String metricType;

    @Lob
    @Column(name = "metric_values", columnDefinition = "text")
    private String metricValues;

    private LocalDateTime timestamp;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}


