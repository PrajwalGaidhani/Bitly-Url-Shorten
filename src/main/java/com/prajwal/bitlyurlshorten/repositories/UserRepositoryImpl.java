package com.prajwal.bitlyurlshorten.repositories;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.prajwal.bitlyurlshorten.models.User;
@Repository
public class UserRepositoryImpl implements UserRepository {
    public Map<Integer,User> users=new HashMap<>();
    @Override
    public User save(User user){
        users.put(user.getId(),user);
        return user;
    }
    @Override
    public Optional<User> findUserById(Integer id){
        return Optional.ofNullable(users.get(id));
    }
    @Override
    public void deleteAll() {
        // TODO Auto-generated method stub
        users.clear();
        //throw new UnsupportedOperationException("Unimplemented method 'deleteAll'");
    }
    

}
