package com.suren.SpringBootSecurityJwtMySQL.service;

import com.suren.SpringBootSecurityJwtMySQL.model.User;

public interface IUserService {

   Integer saveUser(User user);
}
