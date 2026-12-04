package com.example.SpringBasics.Repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.SpringBasics.Entity.UserEntity;
import java.util.Optional;

@Repository 
public interface  UserRepository extends JpaRepository<UserEntity, Integer> {

    Optional<UserEntity> findByEmail(String email);



}
