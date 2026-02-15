package members;

import content.Content;

public abstract class Member {
    protected String name;
    protected double balance;

    public Member(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void topUp(double amount) {
        this.balance += amount;
        System.out.println(name + " topped up Rp " + amount + ". New Balance: Rp " + balance);
    }

    public abstract void watch(Content content);
}
