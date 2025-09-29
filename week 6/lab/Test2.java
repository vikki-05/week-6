class Phone {
    String brand, model;

    Phone() {
        System.out.println("Phone default constructor");
    }

    Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
        System.out.println("Phone parameterized constructor");
    }
}

class SmartPhone extends Phone {
    String operatingSystem;

    SmartPhone(String brand, String model, String os) {
        super(brand, model);
        this.operatingSystem = os;
        System.out.println("SmartPhone constructor");
    }
}

public class Test2 {
    public static void main(String[] args) {
        new Phone();
        new SmartPhone("Apple", "iPhone 15", "iOS");
        new SmartPhone("Samsung", "S24", "Android");
    }
}