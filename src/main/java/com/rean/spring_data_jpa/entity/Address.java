package com.rean.spring_data_jpa.entity;

@jakarta.persistence.Embeddable
public class Address {
    private String street;
    private String city;
    private String state;
    private String zipCode;
}
