package com.prajwal.bitlyurlshorten.services;

import com.prajwal.bitlyurlshorten.exceptions.UrlNotFoundException;
import com.prajwal.bitlyurlshorten.exceptions.UserNotFoundException;
import com.prajwal.bitlyurlshorten.models.ShortenedUrl;

public interface UrlService {
    public ShortenedUrl shortenUrl(String url, int userId) throws UserNotFoundException;

    public String resolveShortenedUrl(String shortUrl) throws UrlNotFoundException;
}