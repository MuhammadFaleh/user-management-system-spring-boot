package com.exercise.users_management.Repository;

import com.exercise.users_management.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    User findUserById(Integer id);
    User findUserByEmail(String email);
    User findUserByUsername(String username);
    List<User> findUserByRole(String role);
    @Query("select o from User o where o.age>=?1")
    List<User> findUserByAge(Integer age);
    @Query("select u from User u where u.username=?1 and u.password=?2")
    User findUserByUsernameAndPassword(String username, String password);
}
