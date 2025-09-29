class Color {
    String name;

    Color(String name) {
        this.name = name;
        System.out.println("Color constructor");
    }
}

class PrimaryColor extends Color {
    int intensity;

    PrimaryColor(String name, int intensity) {
        super(name);
        this.intensity = intensity;
        System.out.println("PrimaryColor constructor");
    }
}

class RedColor extends PrimaryColor {
    String shade;

    RedColor(String name, int intensity, String shade) {
        super(name, intensity);
        this.shade = shade;
        System.out.println("RedColor constructor");
    }

    void show() {
        System.out.println("Name: " + name + ", Intensity: " + intensity + ", Shade: " + shade);
    }
}

public class Test4 {
    public static void main(String[] args) {
        RedColor rc = new RedColor("Red", 80, "Dark Red");
        rc.show();
    }
}