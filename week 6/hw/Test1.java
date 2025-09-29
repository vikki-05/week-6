class Light {
    String type;
    int brightness;

    Light() {
        this("Generic", 0);
        System.out.println("Light default constructor");
    }

    Light(String type) {
        this(type, 50);
        System.out.println("Light single-arg constructor");
    }

    Light(String type, int brightness) {
        this.type = type;
        this.brightness = brightness;
        System.out.println("Light two-arg constructor");
    }
}

class LED extends Light {
    int power;

    LED() {
        this("LED", 100, 10);
        System.out.println("LED default constructor");
    }

    LED(String type, int brightness) {
        super(type, brightness);
        System.out.println("LED two-arg constructor");
    }

    LED(String type, int brightness, int power) {
        super(type, brightness);
        this.power = power;
        System.out.println("LED three-arg constructor");
    }
}

public class Test1 {
    public static void main(String[] args) {
        new LED();
    }
}




