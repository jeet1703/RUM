package com.yourcompany.rum.controller;

import com.yourcompany.rum.model.FaroPayload;
import com.yourcompany.rum.service.DataProcessingSvc;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class FaroController {

    private final DataProcessingSvc dataProcessingSvc;

    @PostMapping("/collect")
    public ResponseEntity<Void> collect(@RequestBody FaroPayload payload,
                                        @RequestHeader(value = "x-api-key", required = false) String apiKey) {
        // Optional API key validation: configure via env/props if needed
        // For now, accept any key or none.
        dataProcessingSvc.process(payload);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }
}


