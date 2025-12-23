package com.java.springboot.delivery.food_delivery.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "tbl_feedback")
public class FeedBack extends  BaseEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "comment", length = 200)
    private String comment;
    private Double rating;
    private Date FeedbackDate;
    private Long userId;
    private String FeedbackContent;
    private Long restaurantId;
    private Long OrderI;
    private Long deliveryId;


}
