package com.java.springboot.delivery.food_delivery.model;


import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tbl_device")
public class Device extends BaseEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long deviceId;
    private String deviceName;
    private String deviceType;
    private String osVersion;
    private String appVersion;
    private Date lastLogin;
    private boolean trustDevice;
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    private User   user;
}
