class Weather {
    Weather() { System.out.println("Weather created"); }
    void show() { System.out.println("General Weather"); }
}

class Storm extends Weather {
    Storm() { super(); System.out.println("Storm created"); }
    void show() { System.out.println("Stormy Weather"); }
}

class Thunderstorm extends Storm {
    Thunderstorm() { super(); System.out.println("Thunderstorm created"); }
    void show() { System.out.println("Thunderstorm Weather"); }
}

class Sunshine extends Weather {
    Sunshine() { super(); System.out.println("Sunshine created"); }
    void show() { System.out.println("Sunny Weather"); }
}

public class Test6 {
    public static void main(String[] args) {
        Weather[] arr = new Weather[3];
        arr[0] = new Thunderstorm();
        arr[1] = new Sunshine();
        arr[2] = new Storm();

        for (Weather w : arr) {
            w.show();
        }
    }
}
