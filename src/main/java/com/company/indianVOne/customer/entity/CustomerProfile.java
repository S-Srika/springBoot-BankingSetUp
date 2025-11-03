package com.company.indianVOne.customer.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name="customer_profile")
public class CustomerProfile {
    @Id
    @Column(name="customer_id")
     private Integer customerId;
    @Column(name="dob")
     private Date dob;
    @Column(name="gender")
     private String gender;
    @Column(name="pan")
     private String pan;
    @Column(name="aadhar")
     private String aadhar;
    @Column(name="kyc_status")
     private String kycStatus;

    @OneToOne
    @MapsId
    @JoinColumn(name="customer_id" )
    @JsonBackReference
    private Customer customer;
}
/*customer_id int primary key,
dob date,
gender varchar(10),
pan varchar(20),
aadhar varchar(30),
kyc_status varchar(20) default 'pending',*/
