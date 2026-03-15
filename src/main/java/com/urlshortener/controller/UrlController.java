package com.urlshortener.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.urlshortener.dto.UrlDto;
import com.urlshortener.service.UrlService;

@RestController
@RequestMapping("/url")
public class UrlController {

    @Autowired
    private UrlService urlService;

    @SuppressWarnings("unchecked")
    @PostMapping("/createShortUrl")
    public ResponseEntity<UrlDto> createUrl(@RequestBody UrlDto url) {

        UrlDto urlDto;
        ResponseEntity responseEntity;
        try {
            urlDto = urlService.creatUrl(url);
            responseEntity = ResponseEntity.ok(urlDto);
        } catch (Exception e) {
            e.printStackTrace();
            responseEntity = ResponseEntity.badRequest().build();
        }
        return responseEntity;

    }

    @GetMapping("/getShortUrl/{slug}")
    public ResponseEntity<UrlDto> getUrl(@PathVariable String slug) {

        UrlDto urlDto;
        ResponseEntity responseEntity;
        try {
            urlDto = urlService.getUrl(slug);
            responseEntity = ResponseEntity.status(HttpStatus.FOUND).location(URI.create(urlDto.getLongUrl())).build();
        } catch (Exception e) {
            e.printStackTrace();
            responseEntity = ResponseEntity.badRequest().build();
        }

        return responseEntity;

    }
}
