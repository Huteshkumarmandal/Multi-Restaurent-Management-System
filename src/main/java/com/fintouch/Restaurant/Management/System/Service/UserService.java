package com.fintouch.Restaurant.Management.System.Service;

import com.fintouch.Restaurant.Management.System.model.User;
import com.fintouch.Restaurant.Management.System.respository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;

public interface UserService {


    public User findUserByJwtToken(String jwt) throws  Exception;

    public User findUserByEmail(String email) throws  Exception;
}
