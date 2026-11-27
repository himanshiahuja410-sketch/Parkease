package com.parkease.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="users")
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false, unique=true) private String email;
 @Column(nullable=false) private String phone;
 @Column(nullable=false) private String password;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role=Role.USER;
 @Column(nullable=false) private LocalDateTime createdAt=LocalDateTime.now();
 protected User() {}
 public User(String name,String email,String phone,String password){this.name=name;this.email=email;this.phone=phone;this.password=password;this.role=Role.USER;}
 public Long getId(){return id;} public String getName(){return name;} public String getEmail(){return email;}
 public String getPhone(){return phone;} public String getPassword(){return password;} public Role getRole(){return role;}
 public LocalDateTime getCreatedAt(){return createdAt;}
 public void setRole(Role role){this.role=role;}
}
