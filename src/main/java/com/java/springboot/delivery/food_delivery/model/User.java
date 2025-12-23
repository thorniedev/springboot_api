package com.java.springboot.delivery.food_delivery.model;

import com.java.springboot.delivery.food_delivery.emumeration.UserType;
import jakarta.persistence.*;
import lombok.*;


import java.util.Date;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tbl_user")
public class  User extends BaseEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "username", unique = true, nullable = false)
    private String Username;

    private String firstName;

    private String lastName;

    @Column(name = "gender", length = 10)
    private String gender;
    private Date dateOfBirth;
    private String Email;
    private String phoneNumber;
    private String address;

    @Column(name = "user_type")
    private UserType userType;
    private String status;
}
