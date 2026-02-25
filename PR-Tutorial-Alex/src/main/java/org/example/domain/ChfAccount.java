package main.java.org.example.domain;

public class ChfAccount {

    String name;
    Double balance;
    public ChfAccount(String name) {
        this.name = name;
        this.balance = 0.0;
    }

    public Double getBalance() {
        return this.balance;
    }

    public String toString() {
        return this.name + " has " + this.balance;
    }

}