package com.student.student.management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Product {

    private int Id;
    private String name;
    private double price;
    private int quantity;
    private LocalDate date;
    private String category;


}
