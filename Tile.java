public class Tile {
    private String symbol;
    private boolean revealed;

    public Tile(String symbol) {
        this.symbol = symbol;
        this.revealed = false;
    }

    public String getSymbol() {
        return symbol;
    }

    public boolean isRevealed() {
        return revealed;
    }

    public void setRevealed(boolean revealed) {
        this.revealed = revealed;
    }
}
