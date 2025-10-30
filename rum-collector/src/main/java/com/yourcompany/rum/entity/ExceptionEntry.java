package com.yourcompany.rum.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "rum_exceptions")
@Getter
@Setter
public class ExceptionEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "app_name")
    private String appName;

    @Column(name = "session_id")
    private String sessionId;

    @Column(name = "user_id")
    private String userId;

    @Column(name = "page_url")
    private String pageUrl;

    @Column(name = "exception_type")
    private String exceptionType;

    @Column(name = "exception_value")
    private String exceptionValue;

    private String stacktrace;

    private LocalDateTime timestamp;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}


