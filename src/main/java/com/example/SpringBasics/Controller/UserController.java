package com.example.SpringBasics.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.SpringBasics.Service.UserService;
import com.example.SpringBasics.Entity.UserEntity;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;


@RestController 
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserEntity>> getallUsers(){
        List<UserEntity> users  = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping ("/getById/{id}")
    public ResponseEntity<?> getUSerById(@PathVariable  Integer id){
        UserEntity user = userService.findByIdAndIsDeletedFalse(id);
        if(user!=null){
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");

    }

    @PostMapping("/create")
    public ResponseEntity<?> createUser(@RequestBody UserEntity userEntity){
        UserEntity existingUser  = userService.findByEmail(userEntity.getEmail());

        if(existingUser != null){
            return ResponseEntity
                   .status(HttpStatus.CONFLICT)
                   .body("User with email already exists");
        }
        UserEntity createdUser = userService.save(userEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);

    }
    @PutMapping ("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable  int id, @RequestBody  UserEntity userEntity){
        UserEntity updatedUser = userService.findById(id);
        if(updatedUser == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        UserEntity user = userService.updateUser(id, userEntity);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable  Integer id){
        UserEntity deletedUser = userService.findById(id);
        if(deletedUser == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.OK).body("User deleted successfully");
    }

    @PatchMapping("/softDelete/{id}")
    public ResponseEntity<?> softDeleteUser(@PathVariable  Integer id){
        UserEntity existingUser = userService.findByIdAndIsDeletedFalse(id);
        if(existingUser == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        userService.softDeleteUser(id);
        return ResponseEntity.status(HttpStatus.OK).body("User soft deleted successfully");
    }

}
