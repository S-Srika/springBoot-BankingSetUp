package com.company.indianVOne.accounts.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Data
@Table(name="accounts")
public class Accounts {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="account_number",unique=true,nullable = false)
    private String accountNumber;

    @Column(name = "account_type")
    private String accountType;

    @Column(name = "currency")
    private String currency;

    @Column(name="balance")
    private Float balance;

    @OneToMany(mappedBy = "account",cascade=CascadeType.ALL)
    @JsonManagedReference
    private Set<AccountOwner> owners;

}
/*id int auto_increment primary key,
account_number varchar(20) unique not null,
account_type varchar(50) not null,
currency varchar(10) default 'INR',
balance decimal(18,2) default 0.00,
customer_id int not null,
opened_at timestamp default current_timestamp,
is_active boolean default true,
foreign key (customer_id ) references customers(id) on delete cascade,
index idx_accounts_customer (customer_id)*/
