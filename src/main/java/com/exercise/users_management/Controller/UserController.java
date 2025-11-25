package com.exercise.users_management.Controller;

import com.exercise.users_management.Api.ApiResponse;
import com.exercise.users_management.Model.User;
import com.exercise.users_management.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    //crud
    @GetMapping("/get-users")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/create-user")
    public ResponseEntity<?> createUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        if(userService.createUser(user)){
            return ResponseEntity.status(200).body(new ApiResponse("user created successfully"));

        }
        return ResponseEntity.status(400).body(new ApiResponse("user already exist"));
    }

    @PutMapping("/update-user/{id}")
    public ResponseEntity<?> updateUser(@RequestBody @Valid User user, @PathVariable Integer id, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        if(userService.updateUser(id,user)){
            return ResponseEntity.status(200).body(new ApiResponse("user updated successfully"));

        }
        return ResponseEntity.status(400).body(new ApiResponse("user failed to update"));
    }

    @DeleteMapping("/delete-user/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        if(userService.deleteUser(id)){

            return ResponseEntity.status(200).body(new ApiResponse("user deleted successfully"));

        }
        return ResponseEntity.status(400).body(new ApiResponse("failed to delete"));
    }

    @GetMapping("/check-username-password/{username}/{password}")
    public ResponseEntity<?> checkUsernamePassword(@PathVariable String username, @PathVariable String password){
        User u = userService.checkPasswordAndUsername(username,password);
        if(u != null){
            return ResponseEntity.status(200).body(u);

        }
        return ResponseEntity.status(400).body(new ApiResponse("failed to find user"));
    }

    @GetMapping("/get-user-email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email){
        User u = userService.getUserByEmail(email);
        if(u != null){
            return ResponseEntity.status(200).body(u);

        }
        return ResponseEntity.status(400).body(new ApiResponse("failed to find user"));
    }

    @GetMapping("/get-users-role/{role}")
    public ResponseEntity<?> getUserByRole(@PathVariable String role){
        List<User> u = userService.getUsersByRole(role);
        if(!u.isEmpty()){
            return ResponseEntity.status(200).body(u);

        }
        return ResponseEntity.status(400).body(new ApiResponse("failed to find users"));
    }

    @GetMapping("/get-users-age/{age}")
    public ResponseEntity<?> getUserByAge(@PathVariable Integer age){
        List<User> u = userService.getUsersByAge(age);
        if(!u.isEmpty()){
            return ResponseEntity.status(200).body(u);

        }
        return ResponseEntity.status(400).body(new ApiResponse("failed to find users"));
    }
}
