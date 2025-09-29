class Tool {
    private String id = "T-001";
    protected String name = "Generic Tool";
    public String type = "Hand Tool";

    public String getId() {
        return id;
    }
}

class Hammer extends Tool {
    void display() {
        System.out.println(getId());
        System.out.println(name);
        System.out.println(type);
    }
}

public class Test2 {
    public static void main(String[] args) {
        new Hammer().display();
    }
}
 