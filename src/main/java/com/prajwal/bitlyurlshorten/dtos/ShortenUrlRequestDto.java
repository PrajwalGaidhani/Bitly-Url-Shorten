package com.prajwal.bitlyurlshorten.dto;

import lombok.Data;

@Data
public class ShortenUrlRequestDto {
    private String originalUrl;
    private int userId;
}