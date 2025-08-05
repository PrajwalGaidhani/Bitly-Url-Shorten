package com.prajwal.bitlyurlshorten.repositories;

import java.util.Optional;

import com.prajwal.bitlyurlshorten.models.User;

public interface UserRepository  {

    public User save(User user);

    public Optional<User> findUserById(Integer id);
    public void deleteAll();

}