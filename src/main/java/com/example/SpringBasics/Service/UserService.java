package com.example.SpringBasics.Service;

import org.springframework.stereotype.Service;
import com.example.SpringBasics.Entity.UserEntity;
import com.example.SpringBasics.Repository.UserRepository;
import java.util.List;
import java.util.Optional;

@Service 
public class UserService {

    //Dependency Injection
    private  UserRepository userRepository;
    UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserEntity> getAllUsers() {
        List<UserEntity> users = userRepository.findAllByIsDeletedFalse();
        return users;
    }

    public UserEntity findByIdAndIsDeletedFalse(Integer id) {
        return userRepository.findByIdAndIsDeletedFalse(id).orElse(null);
    }


    //save user
    public UserEntity save(UserEntity userEntity) {
        userEntity.setIsDeleted(false);
        return userRepository.save(userEntity);
    }

    //find user by id
    public UserEntity findById(int id){
        return userRepository.findById(id).orElse(null);
    }

    //find user by email
    public UserEntity findByEmail(String email){
        return userRepository.findByEmail(email).orElse(null);
    }


    //Update user details
    public UserEntity updateUser(int id, UserEntity userEntity){
        UserEntity existingUser = userRepository.findByIdAndIsDeletedFalse(id).orElse(null);
        if(existingUser != null){
            existingUser.setName(userEntity.getName());
            existingUser.setEmail(userEntity.getEmail());
            return userRepository.save(existingUser);
        }
        return null;
    }

    //Delete user by id
    public UserEntity deleteUser(int id){
        UserEntity existingUser = userRepository.findByIdAndIsDeletedFalse(id).orElse(null);
        if(existingUser != null){
            userRepository.delete(existingUser);
            return existingUser;
        }
        return null;
    }

    //softDelete
    public UserEntity softDeleteUser(Integer id){
        Optional<UserEntity> existingUser = userRepository.findById(id);
        if(existingUser.isPresent()){
            existingUser.get().setIsDeleted(true);
            return userRepository.save(existingUser.get());

        }
        return null;
    }

}

