package com.yourcompany.rum.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Getter
@Setter
public class FaroPayload {
    private Meta meta;
    private List<Log> logs;
    private List<Measurement> measurements;
    private List<Event> events;
    private List<ExceptionItem> exceptions;
    private List<Map<String, Object>> traces;

    @Getter
    @Setter
    public static class Meta {
        private App app;
        private Page page;
        private Session session;
        private Browser browser;
        private User user;

        @Getter @Setter public static class App { private String name; private String version; private String environment; }
        @Getter @Setter public static class Page { private String url; }
        @Getter @Setter public static class Session { private String id; }
        @Getter @Setter public static class Browser { private String name; private String version; }
        @Getter @Setter public static class User { private String id; private String email; private String username; }
    }

    @Getter
    @Setter
    public static class Log {
        private String message;
        private String level;
        private String timestamp; // ISO-8601
        private Map<String, Object> context;
    }

    @Getter
    @Setter
    public static class Measurement {
        private String type; // e.g., web_vitals_lcp
        private String timestamp; // ISO-8601
        private Map<String, Object> values;
        private Map<String, Object> context;
    }

    @Getter
    @Setter
    public static class Event {
        private String name;
        private String domain;
        private String timestamp; // ISO-8601
        private Map<String, Object> attributes;
    }

    @Getter
    @Setter
    public static class ExceptionItem {
        private String type;
        private String value;
        private String stacktrace;
        private String timestamp; // ISO-8601
    }
}


