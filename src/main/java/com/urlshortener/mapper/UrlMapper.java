package com.urlshortener.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.urlshortener.dto.UrlDto;
import com.urlshortener.model.Url;

@Mapper(componentModel = "spring")
public interface UrlMapper {
    UrlDto toUrlDto(Url url);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "expiresAt", ignore = true)
    @Mapping(target = "clicks", ignore = true)
    Url toUrl(UrlDto urlDto);
}