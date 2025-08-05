package com.prajwal.bitlyurlshorten.services;

import com.prajwal.bitlyurlshorten.exceptions.UrlNotFoundException;
import com.prajwal.bitlyurlshorten.exceptions.UserNotFoundException;
import com.prajwal.bitlyurlshorten.models.ShortenedUrl;
import com.prajwal.bitlyurlshorten.models.UrlAccessLog;
import com.prajwal.bitlyurlshorten.models.User;
import com.prajwal.bitlyurlshorten.repositories.ShortenedUrlRepository;
import com.prajwal.bitlyurlshorten.repositories.UrlAccessLogRepository;
import com.prajwal.bitlyurlshorten.repositories.UserRepository;
import com.prajwal.bitlyurlshorten.utils.ShortUrlGenerator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UrlServiceImpl implements UrlService {

    private final ShortenedUrlRepository shortenedUrlRepository;
    private final UrlAccessLogRepository urlAccessLogRepository;
    private final UserRepository userRepository;
    
    @Autowired
    public UrlServiceImpl(
            ShortenedUrlRepository shortenedUrlRepository,
            UrlAccessLogRepository urlAccessLogRepository,
            UserRepository userRepository
    ) {
        this.shortenedUrlRepository = shortenedUrlRepository;
        this.urlAccessLogRepository = urlAccessLogRepository;
        this.userRepository = userRepository;
    }

    @Override
    public ShortenedUrl shortenUrl(String url, int userId) throws UserNotFoundException {
        Optional<User> userOptional = userRepository.findUserById(userId);
        if (userOptional.isEmpty()) {
            throw new UserNotFoundException("User not found!");
        }

        User user = userOptional.get();

        long expiryTimeInMillis = switch (user.getUserPlan()) {
            case FREE -> 1L * 24 * 60 * 60 * 1000;
            case TEAM -> 7L * 24 * 60 * 60 * 1000;
            case BUSINESS -> 30L * 24 * 60 * 60 * 1000;
            case ENTERPRISE -> 365L * 24 * 60 * 60 * 1000;
        };

        ShortenedUrl shortenedUrl = new ShortenedUrl();
        shortenedUrl.setOriginalUrl(url);
        shortenedUrl.setShortUrl(ShortUrlGenerator.generateShortUrl());
        shortenedUrl.setExpiresAt(System.currentTimeMillis() + expiryTimeInMillis);
        shortenedUrl.setUser(user);

        return shortenedUrlRepository.save(shortenedUrl);
    }

    @Override
    public String resolveShortenedUrl(String shortUrl) throws UrlNotFoundException {
        Optional<ShortenedUrl> optionalUrl = shortenedUrlRepository.findByShortUrl(shortUrl);
        if (optionalUrl.isEmpty()) {
            throw new UrlNotFoundException("URL not found!");
        }

        ShortenedUrl shortenedUrl = optionalUrl.get();

        if (System.currentTimeMillis() > shortenedUrl.getExpiresAt()) {
            throw new UrlNotFoundException("URL has expired.");
        }

        // Log access
        UrlAccessLog accessLog = new UrlAccessLog();
        accessLog.setShortenedUrl(shortenedUrl);
        accessLog.setAccessedAt(System.currentTimeMillis());
        urlAccessLogRepository.saveAccess(accessLog);

        return shortenedUrl.getOriginalUrl();
    }
}

// package com.prajwal.bitlyurlshorten.services;

// import java.util.Optional;

// import com.prajwal.bitlyurlshorten.exceptions.UrlNotFoundException;
// import com.prajwal.bitlyurlshorten.exceptions.UserNotFoundException;
// import com.prajwal.bitlyurlshorten.models.ShortenedUrl;
// import com.prajwal.bitlyurlshorten.models.User;
// import com.prajwal.bitlyurlshorten.repositories.ShortenedUrlRepository;
// import com.prajwal.bitlyurlshorten.repositories.UrlAccessLogRepository;
// import com.prajwal.bitlyurlshorten.repositories.UserRepository;
// import com.prajwal.bitlyurlshorten.utils.ShortUrlGenerator;

// public class UrlServiceImpl implements UrlService {
//     ShortenedUrlRepository shortenedUrlRepository;
//     UrlAccessLogRepository urlAccessLogRepository;
//     UserRepository userRepository;
//     public UrlServiceImpl(
//             ShortenedUrlRepository shortenedUrlRepository, UrlAccessLogRepository urlAccessLogRepository,
//             UserRepository userRepository) {
//         this.shortenedUrlRepository = shortenedUrlRepository;
//         this.urlAccessLogRepository = urlAccessLogRepository;
//         this.userRepository = userRepository;
//     }
//     @Override
//     public ShortenedUrl shortenUrl(String url, int userId) throws UserNotFoundException {
//         Optional<User> uOptional=userRepository.findUserById(userId);
//         if(uOptional.isEmpty()){throw new UserNotFoundException("invalid user");}
        
//         String shorUrl=ShortUrlGenerator.generateShortUrl();
//         ShortenedUrl shortenedUrl=new ShortenedUrl();
//         shortenedUrl.setOriginalUrl(url);
//         shortenedUrl.setShortUrl(shorUrl);
//         shortenedUrl.setUser(uOptional.get());
//         long currtime=System.currentTimeMillis();
//         long userSpcificExpirytime=    
//         switch (uOptional.get().getUserPlan()) {
//             case FREE-> 1*24*60*60*100L;
//             case TEAM-> 7*24*60*60*100L;
//             case BUSINESS->30*24*60*60*100L;
//             case ENTERPRISE->365*24*60*60*100L;
//             default -> throw new RuntimeException("invalid user Plan");        // default to 1 day

//         };
//         shortenedUrl.setExpiresAt(currtime+userSpcificExpirytime);
//         shortenedUrlRepository.saveShort(shortenedUrl);
//         return shortenedUrl;
//     }
//     @Override
//     public String resolveShortenedUrl(String shortUrl) throws UrlNotFoundException {
//         Optional<ShortenedUrl> shortenedUrl=shortenedUrlRepository.getOrignal(shortUrl);
//         if(shortenedUrl.isEmpty()){ throw new UrlNotFoundException("url not found");}
//         ShortenedUrl shorturlObj=shortenedUrl.get();
//         long ExpiresAt=shorturlObj.getExpiresAt();
//         long currtime=System.currentTimeMillis();
//         if(currtime>ExpiresAt){
//             throw new UrlNotFoundException("url not found"); 
//         }
//         return shorturlObj.getOriginalUrl();
//     }
// }
