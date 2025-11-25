package com.exercise.users_management.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "name can't be empty")
    @Size(message = "name must be at least 5 character long", min=5)
    @Column(columnDefinition = "varchar(50) not null check(Length(name)>4)")
    private String name;
    @NotBlank(message = "username can't be empty")
    @Size(message = "username must be at least 5 character long", min=5)
    @Column(columnDefinition = "varchar(50) not null unique check(Length(username)>4)")
    private String username;
    @NotBlank(message = "password can't be empty")
    @Column(columnDefinition = "varchar(40) not null")
    private String password;
    @NotBlank(message = "email can't be empty")
    @Email(message = "enter a valid email")
    @Column(columnDefinition = "varchar(200) not null unique")
    private String email;
    @NotBlank(message = "rule must not be empty")
    @Pattern(regexp = "^(user|admin)$")
    @Column(columnDefinition = "varchar(6) not null check(role='admin' or role='user')")
    private String role;
    @NotNull(message = "age can not be empty")
    @Positive(message = "age must be a positive number")
    @Column(columnDefinition = "int not null check(age>0)")
    private Integer age;
}
