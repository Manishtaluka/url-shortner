package com.linkvault.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.linkvault.dto.CreateUrlRequest;
import com.linkvault.dto.UrlResponse;
import com.linkvault.service.UrlService;

@RestController
@RequestMapping("/api/v1/urls")
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping
    public ResponseEntity<UrlResponse> createShortUrl(
            @RequestBody CreateUrlRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(urlService.createShortUrl(request));
    }
}