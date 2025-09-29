class Fruit {
    protected String color;
    protected String taste;
}

class Apple extends Fruit {
    String variety;

    Apple(String color, String taste, String variety) {
        this.color = color;
        this.taste = taste;
        this.variety = variety;
    }

    void show() {
        System.out.println("Apple variety: " + variety + ", Color: " + color + ", Taste: " + taste);
    }
}

public class Test1 {
    public static void main(String[] args) {
        Apple a = new Apple("Red", "Sweet", "Fuji");
        a.show();
    }
}