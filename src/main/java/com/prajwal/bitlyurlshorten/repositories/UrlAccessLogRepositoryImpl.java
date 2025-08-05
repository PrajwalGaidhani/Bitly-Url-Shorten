package com.prajwal.bitlyurlshorten.repositories;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import com.prajwal.bitlyurlshorten.models.ShortenedUrl;
import com.prajwal.bitlyurlshorten.models.UrlAccessLog;
import org.springframework.stereotype.Repository;

@Repository
public class UrlAccessLogRepositoryImpl implements UrlAccessLogRepository {
    public Map<String,List<UrlAccessLog>> logs=new HashMap<>(); // list save count and access time
    public Integer saveAccess(UrlAccessLog accessLog) {
        logs.computeIfAbsent(accessLog.getShortenedUrl().getShortUrl(), k -> new ArrayList<>())
            .add(accessLog);
        return logs.get(accessLog.getShortenedUrl().getShortUrl()).size();
    }
    public List<UrlAccessLog> findAll( ){
    return logs.values()
        .stream()
        .flatMap(List::stream)
        .toList();
    }
    @Override
    public void deleteAll() {
        logs.clear();
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'deleteAll'");
    }
       
}
