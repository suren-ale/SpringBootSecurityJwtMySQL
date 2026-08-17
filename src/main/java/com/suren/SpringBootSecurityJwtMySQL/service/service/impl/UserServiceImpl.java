package com.suren.SpringBootSecurityJwtMySQL.service.service.impl;

import com.suren.SpringBootSecurityJwtMySQL.model.User;
import com.suren.SpringBootSecurityJwtMySQL.repository.UserRepository;
import com.suren.SpringBootSecurityJwtMySQL.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserRepository userRepository; //  HAS-A relation
    @Override
    public Integer saveUser(User user) {
        userRepository.save(user);
        return 0;
    }
}
