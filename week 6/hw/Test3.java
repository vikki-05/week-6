class Game {
    String title;

    Game(String title) {
        this.title = title;
    }

    public String toString() {
        return "Game: " + title;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Game)) return false;
        Game g = (Game) o;
        return this.title.equals(g.title);
    }

    public int hashCode() {
        return title.hashCode();
    }
}

class CardGame extends Game {
    int players;

    CardGame(String title, int players) {
        super(title);
        this.players = players;
    }

    public String toString() {
        return super.toString() + ", Players: " + players;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CardGame)) return false;
        CardGame cg = (CardGame) o;
        return super.equals(cg) && this.players == cg.players;
    }

    public int hashCode() {
        return super.hashCode() + players;
    }
}

public class Test3 {
    public static void main(String[] args) {
        Game g1 = new Game("Chess");
        Game g2 = new Game("Chess");
        CardGame cg1 = new CardGame("Poker", 4);
        CardGame cg2 = new CardGame("Poker", 4);

        System.out.println(g1);
        System.out.println(cg1);
        System.out.println(g1.equals(g2));
        System.out.println(cg1.equals(cg2));
    }
}
