class Instrument {
    String name, material;

    Instrument(String name, String material) {
        this.name = name;
        this.material = material;
    }

    void play() {
        System.out.println("Playing " + name);
    }
}

class Piano extends Instrument {
    int keys;
    Piano(String material, int keys) {
        super("Piano", material);
        this.keys = keys;
    }
    void play() { System.out.println("Playing Piano with " + keys + " keys"); }
}

class Guitar extends Instrument {
    int strings;
    Guitar(String material, int strings) {
        super("Guitar", material);
        this.strings = strings;
    }
    void play() { System.out.println("Playing Guitar with " + strings + " strings"); }
}

class Drum extends Instrument {
    int size;
    Drum(String material, int size) {
        super("Drum", material);
        this.size = size;
    }
    void play() { System.out.println("Playing Drum of size " + size); }
}

public class Test5 {
    public static void main(String[] args) {
        Instrument[] instruments = {
            new Piano("Wood", 88),
            new Guitar("Metal", 6),
            new Drum("Leather", 20)
        };
        for (Instrument i : instruments) {
            i.play();
        }
    }
}
