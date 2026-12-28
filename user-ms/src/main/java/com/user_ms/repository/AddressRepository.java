package com.user_ms.repository;

import com.user_ms.entity.ShippingAddressEntity;
import com.user_ms.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AddressRepository extends JpaRepository<ShippingAddressEntity, Integer> {
    public List<ShippingAddressEntity> findByUserUserId(Integer userId);

   // Integer user(UserEntity user);
}