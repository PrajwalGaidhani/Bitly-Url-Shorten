package com.prajwal.bitlyurlshorten.repositories;

import java.util.List;

import com.prajwal.bitlyurlshorten.models.ShortenedUrl;
import com.prajwal.bitlyurlshorten.models.UrlAccessLog;

public interface UrlAccessLogRepository  {
    public Integer saveAccess(UrlAccessLog accessLog) ;
    public List<UrlAccessLog> findAll();
    public void deleteAll();

}