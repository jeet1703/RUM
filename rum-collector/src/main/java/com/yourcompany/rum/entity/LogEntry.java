package com.yourcompany.rum.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "rum_logs")
@Getter
@Setter
public class LogEntry {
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

    private String message;

    private String level;

    private LocalDateTime timestamp;

    @Lob
    @Column(columnDefinition = "text")
    private String context;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}


