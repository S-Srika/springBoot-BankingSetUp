package com.company.indianVOne.accounts.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "accounts_owners")

public class AccountOwner {

    @EmbeddedId
    private Integer accountId;



    @ManyToOne
    @JoinColumn(name="account_id" )
    @JsonBackReference
    private Accounts account;
}
/*
account_id int not null,
customer_id int not null,*/
