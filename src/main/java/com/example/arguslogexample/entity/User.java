package com.example.arguslogexample.entity;

import lombok.Data;

/**
 * @author chenenwei
 */
@Data
public class User {

    private Long id;
    private String name;
    private Integer age;

    public User() {

    }

    public User(Long id, String name, Integer age)
    {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}
