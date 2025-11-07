package com.example.banksystem.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BankSystem {
    private int id;
    private String userName;
    private int balance;
}
