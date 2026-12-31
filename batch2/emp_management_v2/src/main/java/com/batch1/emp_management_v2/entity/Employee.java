package com.batch1.emp_management_v2.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "employee_inf")  // Batch 2 -> employee, Batch 1 -> employee_inf
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name", length = 50, nullable = false)
    private String name;
    @Column(name = "branch", length = 15, nullable = false)
    private String branch;
    @Column(name = "salary", precision = 10, scale = 2, nullable = false)
    private BigDecimal salary;
}
