package com.java.springboot.delivery.food_delivery.model;

import com.java.springboot.delivery.food_delivery.emumeration.PaymentMethod;
import com.java.springboot.delivery.food_delivery.emumeration.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "tbl_payment")
public class Payment extends BaseEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;
    private String description;
    private String status;
    private Long orderId;

}
