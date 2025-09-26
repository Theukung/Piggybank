package com.learning;

public class PiggyBank {
    private String ownerName;
    private double money;

    public PiggyBank(String ownerName) {
        this.ownerName = ownerName;
        this.money = 0.0;
    }

    public void addMoney(double amount) {
        this.money += amount;
        System.out.println("Add " + this.ownerName + " with " + amount + " Baht");
    }

    public void showMoney() {
        System.out.println("In " + this.ownerName + " have " + this.money + " Baht");
    }

    public static void main(String[] args) {
    }
}
