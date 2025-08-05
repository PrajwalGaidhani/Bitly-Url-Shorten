package com.prajwal.bitlyurlshorten.controller;

import com.prajwal.bitlyurlshorten.dtos.ShortenUrlResponseDto;
import org.springframework.web.bind.annotation.RestController;

import com.prajwal.bitlyurlshorten.dtos.ResolveShortenUrlRequestDto;
import com.prajwal.bitlyurlshorten.dtos.ResolveShortenUrlResponseDto;
import com.prajwal.bitlyurlshorten.dtos.ResponseStatus;
import com.prajwal.bitlyurlshorten.dtos.ShortenUrlRequestDto;
import com.prajwal.bitlyurlshorten.models.ShortenedUrl;
import com.prajwal.bitlyurlshorten.services.UrlService;

@RestController
public class UrlController {

    private UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    public ShortenUrlResponseDto shortenUrl(ShortenUrlRequestDto requestDto) {
        ShortenUrlResponseDto responseDto=new ShortenUrlResponseDto();
        try{
            ShortenedUrl s=urlService.shortenUrl(requestDto.getOriginalUrl(), requestDto.getUserId());
            responseDto.setExpiresAt(s.getExpiresAt());
            responseDto.setShortUrl(s.getShortUrl());
            responseDto.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception e){
            e.printStackTrace();
            responseDto.setStatus(ResponseStatus.FAILURE);

        }
        return responseDto;
    }

    public ResolveShortenUrlResponseDto resolveShortenedUrl(ResolveShortenUrlRequestDto requestDto) {
        ResolveShortenUrlResponseDto responseDto=new ResolveShortenUrlResponseDto();
        try{
            String origurl=urlService.resolveShortenedUrl(requestDto.getShortenUrl());
            responseDto.setOriginalUrl(origurl);
            responseDto.setStatus(ResponseStatus.SUCCESS);

        }catch(Exception e){
            e.printStackTrace();
            responseDto.setStatus(ResponseStatus.FAILURE);
        }
        return responseDto;
    }

}
