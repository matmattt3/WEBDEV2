package com.example.webdev2.entity;

import jakarta.persistence.*;

@Entity
public class Pet {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String petName;
private String type;
private int age;
private String ownerName;

public Long getId() { return id; }
public void setId(Long id) { this.id = id; }
public String getPetName() { return petName; }
public void setPetName(String petName) { this.petName = petName; }
public String getType() { return type; }
public void setType(String type) { this.type = type; }
public int getAge() { return age; }
public void setAge(int age) { this.age = age; }
public String getOwnerName() { return ownerName; }
public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
}
