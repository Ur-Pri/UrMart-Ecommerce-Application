package com.user_ms.repository;

import com.user_ms.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity,Integer> {
    public UserEntity findByEmailAndPwd(String email, String pwd);

    public UserEntity findByEmail(String email);
}
