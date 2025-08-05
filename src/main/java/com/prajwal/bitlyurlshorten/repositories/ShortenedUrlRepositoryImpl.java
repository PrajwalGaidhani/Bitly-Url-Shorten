package com.prajwal.bitlyurlshorten.repositories;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.prajwal.bitlyurlshorten.models.ShortenedUrl;
import com.prajwal.bitlyurlshorten.utils.ShortUrlGenerator;

import org.springframework.stereotype.Repository;

@Repository
public class ShortenedUrlRepositoryImpl implements ShortenedUrlRepository {
    public Map<String,ShortenedUrl> urlMap=new HashMap<>();
    @Override
    public ShortenedUrl save(ShortenedUrl shorturl) {
        urlMap.put(shorturl.getShortUrl(),shorturl);
        return shorturl;

    }

    @Override
    public Optional<ShortenedUrl> findByShortUrl(String sUrl) {
      return Optional.ofNullable(urlMap.get(sUrl));

    }

    @Override
    public void deleteAll() {
      // TODO Auto-generated method stub
      urlMap.clear();
      // throw new UnsupportedOperationException("Unimplemented method 'deleteAll'");
    }

    
}
