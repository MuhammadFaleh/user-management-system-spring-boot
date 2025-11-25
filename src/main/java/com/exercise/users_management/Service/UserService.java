package com.exercise.users_management.Service;

import com.exercise.users_management.Model.User;
import com.exercise.users_management.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public boolean createUser(User user){
        if(getUserByEmail(user.getEmail()) != null || getUserByUsername(user.getUsername()) !=null){
            return false;
        }
        userRepository.save(user);
        return true;
    }

    public boolean updateUser(Integer id, User user){
        User u = getUserById(id);
        if(u != null){
            u.setName(user.getName());
            u.setAge(user.getAge());
            u.setEmail(user.getEmail());
            u.setUsername(user.getUsername());
            u.setPassword(user.getPassword());
            u.setRole(user.getRole());
            return true;
        }

        return false;
    }

    public boolean deleteUser(Integer id){
        User u = getUserById(id);
        if(u != null){
            userRepository.delete(u);
        }
        return false;
    }


    public User getUserById(Integer id){
        return userRepository.findUserById(id);
    }

    public User getUserByEmail(String email){
        return userRepository.findUserByEmail(email);
    }

    public User getUserByUsername(String username){
        return userRepository.findUserByUsername(username);
    }

    public List<User> getUsersByAge(Integer age){
        return userRepository.findUserByAge(age);
    }

    public List<User> getUsersByRole(String role){
        return userRepository.findUserByRole(role);
    }

    public User checkPasswordAndUsername(String username, String password){
        return userRepository.findUserByUsernameAndPassword(username,password);
    }


}
