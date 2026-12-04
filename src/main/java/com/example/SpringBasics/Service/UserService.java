package com.example.SpringBasics.Service;

import org.springframework.stereotype.Service;
import com.example.SpringBasics.Entity.UserEntity;
import com.example.SpringBasics.Repository.UserRepository;
import java.util.List;

@Service 
public class UserService {

    //Dependency Injection
    private  UserRepository userRepository;
    UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }


    //save user
    public UserEntity save(UserEntity userEntity) {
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
        UserEntity existingUser = userRepository.findById(id).orElse(null);
        if(existingUser != null){
            existingUser.setName(userEntity.getName());
            existingUser.setEmail(userEntity.getEmail());
            return userRepository.save(existingUser);
        }
        return null;
    }

    //Delete user by id
    public UserEntity deleteUser(int id){
        UserEntity existingUser = userRepository.findById(id).orElse(null);
        if(existingUser != null){
            userRepository.delete(existingUser);
            return existingUser;
        }
        return null;
    }

}

