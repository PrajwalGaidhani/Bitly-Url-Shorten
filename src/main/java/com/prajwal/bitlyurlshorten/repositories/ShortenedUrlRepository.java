package com.prajwal.bitlyurlshorten.repositories;

import java.util.Optional;

import com.prajwal.bitlyurlshorten.models.ShortenedUrl;

public interface ShortenedUrlRepository  {
    public ShortenedUrl save(ShortenedUrl shorturl);

    
    public Optional<ShortenedUrl> findByShortUrl(String sUrl);
    public void deleteAll();
}