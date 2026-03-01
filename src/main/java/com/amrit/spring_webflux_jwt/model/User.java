//package com.amrit.spring_webflux_jwt.model;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
//import lombok.*;
//
//
//@Entity
//public class User {
//
//    @Id
//    private String id;
//    @Setter
//    private String username;
//    @Setter
//    private String password;
//
//    public User(String id) {
//        this.id = id;
//    }
//
//    public User() {
//
//    }
//
//    public String getId() {
//        return id;
//    }
//
//    public void setId(String id) {
//        this.id = id;
//    }
//
//    public String getUsername() {
//        return username;
//    }
//
//    public void setUsername(String username) {
//        this.username = username;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }
////    public void setPassword(String password) {
////        this.password = new BCryptPasswordEncoder().encode(password);
////    }
////
////    public String getUsername() {
////        return username;
////    }
//}