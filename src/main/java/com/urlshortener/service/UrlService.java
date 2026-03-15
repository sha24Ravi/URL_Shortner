package com.urlshortener.service;

import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.urlshortener.dto.UrlDto;
import com.urlshortener.mapper.UrlMapper;
import com.urlshortener.model.Url;
import com.urlshortener.repository.UrlRepository;

@Service
public class UrlService {

    @Autowired
    private UrlRepository urlRepository;

    @Autowired
    private UrlMapper urlMapper;

    public UrlDto creatUrl(UrlDto url) throws Exception {
        if (url.getLongUrl() == null) {
            throw new Exception("long url is null");
        }
        if (url.getSlug() == null) {
            url.setSlug(generateSlug());
        }

        Url urlentity = urlMapper.toUrl(url);
        urlentity.setCreatedAt(LocalDateTime.now());
        urlentity.setExpiresAt(LocalDateTime.now().plusDays(30));
        urlentity.setClicks(0);

        Url savedUrl = urlRepository.save(urlentity);

        UrlDto savedUrlDto = urlMapper.toUrlDto(savedUrl);
        return savedUrlDto;
    }

    public UrlDto getUrl(String slug) throws Exception {
        Url url = urlRepository.findBySlug(slug);
        if (url == null) {
            throw new Exception("Url not found");
        }
        return urlMapper.toUrlDto(url);
    }

    private String generateSlug() {
        return UUID.randomUUID().toString().substring(0, 8);
    }

}
