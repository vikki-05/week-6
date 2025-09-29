class Box {
    void pack() {
        System.out.println("Packing the box");
    }

    void unpack() {
        System.out.println("Unpacking the box");
    }
}

class GiftBox extends Box {
    @Override
    void pack() {
        super.pack();
        System.out.println("Adding ribbons and decorations");
    }

    @Override
    void unpack() {
        super.unpack();
        System.out.println("Removing gift wrap");
    }
}

public class Test6 {
    public static void main(String[] args) {
        GiftBox g = new GiftBox();
        g.pack();
        g.unpack();
    }
}