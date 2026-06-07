public class Crypto {

    String rank;
    String name;
    String symbol;
    String price;

    public Crypto(String rank, String name,
                  String symbol, String price) {

        this.rank = rank;
        this.name = name;
        this.symbol = symbol;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Rank : " + rank +
                "\nNama : " + name +
                "\nSymbol : " + symbol +
                "\nHarga USD : " + price;
    }
}