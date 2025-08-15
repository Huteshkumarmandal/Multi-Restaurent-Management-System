package com.fintouch.Restaurant.Management.System.respository;

import com.fintouch.Restaurant.Management.System.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {


    public  User findByEmail(String username);
}
