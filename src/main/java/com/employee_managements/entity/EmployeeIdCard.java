package com.employee_managements.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="employee_id_cards")
@Data
public class EmployeeIdCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cardNumber;

    @OneToOne
    @JoinColumn(name="employee_id")
    private Employee employee;

}
