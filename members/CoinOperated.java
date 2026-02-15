package members;

public interface CoinOperated {
    void earnCoins(int amount);

    boolean deductCoins(int amount);

    int getCoins();
}
