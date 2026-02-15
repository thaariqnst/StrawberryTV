package members;

import content.*;

public class RegularMember extends Member implements CoinOperated {
    protected int coins;

    public RegularMember(String name) {
        super(name, 0); // Regular members don't need money balance initially, but we allow it
        this.coins = 0;
    }

    public RegularMember(String name, double balance) {
        super(name, balance);
        this.coins = 0;
    }

    @Override
    public void earnCoins(int amount) {
        this.coins += amount;
        System.out.println(name + " earned " + amount + " coins. Total Coins: " + coins);
    }

    @Override
    public boolean deductCoins(int amount) {
        if (coins >= amount) {
            coins -= amount;
            return true;
        }
        return false;
    }

    @Override
    public int getCoins() {
        return coins;
    }

    @Override
    public void watch(Content content) {
        if (content instanceof ShortDrama) {
            int cost = 1; // Assume 1 coin per ShortDrama for simplicity
            if (deductCoins(cost)) {
                System.out.println("");
                System.out.println(name + " (Regular) is watching Short Drama: " + content.getTitle());
                System.out.println("Coins remaining: " + coins);
            } else {
                System.out.println(name + " (Regular) failed to watch " + content.getTitle() + ". Not enough coins.");
            }
        } else {
            System.out.println("");
            System.out.println(name + " (Regular) cannot watch " + content.getType() + ": " + content.getTitle()
                    + ". Upgrade to Basic or Premium.");
        }
    }
}
