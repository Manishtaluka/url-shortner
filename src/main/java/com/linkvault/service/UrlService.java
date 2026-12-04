package com.linkvault.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.linkvault.dto.CreateUrlRequest;
import com.linkvault.dto.UrlResponse;
import com.linkvault.entity.Url;
import com.linkvault.enums.UrlStatus;
import com.linkvault.repository.UrlRepository;

@Service
public class UrlService {

    private final UrlRepository repository;
    private final ShortCodeGenerator generator;

    public UrlService(
            UrlRepository repository,
            ShortCodeGenerator generator) {

        this.repository = repository;
        this.generator = generator;
    }

    public UrlResponse createShortUrl(CreateUrlRequest request) {

        String shortCode = generator.generate();

        Url url = new Url(
                request.getOriginalUrl(),
                shortCode,
                request.getExpireAt());

        Url saved = repository.save(url);

        return new UrlResponse(
                saved.getId(),
                saved.getOriginalUrl(),
                saved.getShortCode(),
                "http://localhost:8080/" + saved.getShortCode(),
                true,
                UrlStatus.ACTIVE,
                0L,
                saved.getCreatedAt(),
                saved.getUpdatedAt(),
                saved.getExpiresAt(),
                null
        );
    }
}