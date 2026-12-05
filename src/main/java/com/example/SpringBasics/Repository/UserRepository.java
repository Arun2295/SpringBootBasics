package com.example.SpringBasics.Repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.SpringBasics.Entity.UserEntity;
import java.util.Optional;
import java.util.List;

@Repository 
public interface  UserRepository extends JpaRepository<UserEntity, Integer> {

    Optional<UserEntity> findByEmail(String email);

    List<UserEntity> findAllAndIsDeletedFalse();
    Optional<UserEntity> findByIdAndIsDeletedFalse(Integer id);
    Optional<UserEntity> findByEmailAndIsDeletedFalse(String email);



}
