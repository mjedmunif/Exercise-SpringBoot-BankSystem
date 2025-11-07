package com.example.banksystem.Controller;

import com.example.banksystem.Api.ApiResponse;
import com.example.banksystem.Model.BankSystem;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/bank")
public class BankSystemController {

    ArrayList<BankSystem>customers = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<BankSystem> getAllCustomer(){
        return customers;
    }

    @PostMapping("/add")
    public ApiResponse addNewCustomer(@RequestBody BankSystem b){
        customers.add(b);
        return new ApiResponse("Added new customer");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateCustomer(@PathVariable int index , @RequestBody BankSystem b){
        customers.set(index , b);
        return new ApiResponse("Updated customer Successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteCustomer(@PathVariable int index){
        customers.remove(index);
        return new ApiResponse("Deleted successfully");
    }


    @PutMapping("/deposit/{id}/{money}")
    public ApiResponse depositMoneyToCustomer(@PathVariable int id , @PathVariable int money){
       for (BankSystem b : customers){
           if (id == b.getId()){
             money += b.getBalance();
             b.setBalance(money);
             return new ApiResponse("deposit successfully ، your new balance : " + money);
           }
       }
       return new ApiResponse("invalid input");
    }

    @PutMapping("withdraw/{id}/{money}")
    public ApiResponse withdrawMoneyFromCustomer(@PathVariable int id , @PathVariable int money){
    for (BankSystem b : customers)
        if (id == b.getId() ){
            if (b.getBalance() > 0 && money < b.getBalance() ){
                 money = b.getBalance() - money;
                 b.setBalance(money);
            return new ApiResponse("withdraw successfully , you new balance : " + money);
            }else {
                return new ApiResponse ("Insufficient balance !");
            }
        }
    return new ApiResponse("invalid input");
    }
    }


