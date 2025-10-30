package com.yourcompany.rum.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "rum_events")
@Getter
@Setter
public class EventEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "app_name")
    private String appName;

    @Column(name = "session_id")
    private String sessionId;

    @Column(name = "user_id")
    private String userId;

    @Column(name = "event_name")
    private String eventName;

    @Column(name = "event_domain")
    private String eventDomain;

    @Lob
    @Column(name = "attributes", columnDefinition = "text")
    private String attributes;

    private LocalDateTime timestamp;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}


