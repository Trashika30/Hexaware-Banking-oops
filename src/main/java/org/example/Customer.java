package org.example;

import java.util.ArrayList;
import java.util.List;

public class Customer
{

        private int accno;
        private String name;
        private int  balance;
        private String accType;
        private String email;
        List<Customer> list=new ArrayList<>();




    public Customer(int accno,String name, int balance, String accType, String email) {
      this.accno = accno;
      this.name = name;
      this.balance = balance;
      this.accType = accType;
      this.email = email;

    }

    public int getAccno() {
        return accno;
    }

    public String getAccType() {
        return accType;
    }

    public void setAccType(String accType) {
        this.accType = accType;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAccno(int accno) {
        this.accno = accno;
    }

    public boolean createAccount(Customer cust) {
       if(cust!=null){
           list.add(cust);
           return true;
       }
       return false;

    }
    public boolean deposit(int accno,int amount){
        for(Customer cust:list){
            if(cust.getAccno()==accno){
                cust.setBalance(cust.getBalance()+amount);
                return true;
            }

        }
        return  false;
    }


    public boolean withdraw(int accno,int amount){
        for(Customer cust:list){
            if(cust.getAccno()==accno){
                if(cust.getBalance()>amount)
                   cust.setBalance(cust.getBalance()-amount);
                return true;
            }

        }
        return  false;
    }

    public void checkBalance(int accno){
        for(Customer cust:list){
            if(cust.getAccno()==accno)
               System.out.println(cust.getBalance());


        }
    }

    public boolean transfer(int accno1,int amount1,int accno2){
        int tramt=0;
        for(Customer cust:list){
            if(cust.getAccno()==accno1){
                tramt=cust.getBalance();
                cust.setBalance(cust.getBalance()-amount1);

            }
            if(cust.getAccno()==accno2){
                cust.setBalance(cust.getBalance()+tramt);
                return true;
            }

        }
        return  false;
    }

    public void searchCustomer(int accno){
        for(Customer cust:list){
            if(cust.getAccno()==accno) {
                System.out.println("Name: " + cust.getName());
                System.out.println("Balance: " + cust.getBalance());
                System.out.println("Account Type:" + cust.getAccType());
                System.out.println("Email: " + cust.getEmail());
            }
        }
    }


    public void displayCustomers(int accno){
        for(Customer cust:list){
           System.out.println("Account no: "+cust.getAccno());
            System.out.println("Name: "+ cust.getName());
            System.out.println("Balance: "+cust.getBalance());
            System.out.println("Account Type:"+cust.getAccType());
            System.out.println("Email: "+cust.getEmail());
        }
    }

}
