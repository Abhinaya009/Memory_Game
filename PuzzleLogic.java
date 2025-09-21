import java.util.*;

public class PuzzleLogic {
    private Tile[] tiles;

    public PuzzleLogic() {
        prepareTiles();
    }

    private void prepareTiles() {
        // Using numbers instead of emojis
        String[] values = {"1", "1", "2", "2", "3", "3", "4", "4"};

        ArrayList<Tile> temp = new ArrayList<>();
        for (String val : values) {
            temp.add(new Tile(val));
        }

        Collections.shuffle(temp);
        tiles = temp.toArray(new Tile[0]);
    }

    public Tile[] getTiles() {
        return tiles;
    }

    public boolean checkMatch(int first, int second) {
        return tiles[first].getSymbol().equals(tiles[second].getSymbol());
    }

    public void markRevealed(int first, int second) {
        tiles[first].setRevealed(true);
        tiles[second].setRevealed(true);
    }

    public boolean allRevealed() {
        for (Tile t : tiles) {
            if (!t.isRevealed()) return false;
        }
        return true;
    }
}
