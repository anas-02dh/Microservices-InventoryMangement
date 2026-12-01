package com.efacture.customerservice.entity;

import org.springframework.data.rest.core.config.Projection;

import static org.aspectj.apache.bcel.Constants.types;

@Projection(name = "summary", types = Customer.class)
public interface CustomerProjection {

    String getName();
    String getEmail();

}
