package com.yourcompany.rum.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yourcompany.rum.model.FaroPayload;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DataProcessingSvc {
    private final StorageService storageService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Async
    public void process(FaroPayload payload) {
        if (payload == null || payload.getMeta() == null) {
            return;
        }

        var meta = payload.getMeta();

        if (payload.getLogs() != null) {
            payload.getLogs().forEach(log -> {
                storageService.storeLog(meta, log.getMessage(), log.getLevel(), log.getTimestamp(), toJson(log.getContext()));
            });
        }

        if (payload.getMeasurements() != null) {
            payload.getMeasurements().forEach(m -> {
                storageService.storeMetric(meta, m.getType(), m.getTimestamp(), toJson(m.getValues()));
            });
        }

        if (payload.getEvents() != null) {
            payload.getEvents().forEach(e -> {
                storageService.storeEvent(meta, e.getName(), e.getDomain(), e.getTimestamp(), toJson(e.getAttributes()));
            });
        }

        if (payload.getExceptions() != null) {
            payload.getExceptions().forEach(ex -> {
                storageService.storeException(meta, ex.getType(), ex.getValue(), ex.getStacktrace(), ex.getTimestamp());
            });
        }
    }

    private String toJson(Object obj) {
        if (obj == null) return null;
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            return null;
        }
    }
}


