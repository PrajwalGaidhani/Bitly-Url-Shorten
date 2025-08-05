package com.prajwal.bitlyurlshorten.exceptions;

public class UrlNotFoundException extends Exception{
    public UrlNotFoundException(String message) {
        super(message);
    }
}