package Oops2;


public class Hierarchical {
    public static void main(String[] args) {
        Apple a = new Apple("Apple", 1.2f, 150, "Red");
        a.displayApple();

        Mango m = new Mango("Mango", 1.5f, 100, "Alphonso");
        m.displayMango();

        Orange o = new Orange("Orange", 1.0f, "Nagpur");
        o.displayOrange();
    }
}


class Fruits {
    private String name;
    private float weight;

 
    public Fruits(String name, float weight) {
        this.name = name;
        this.weight = weight;
    }

   
    public String getName() {
        return name;
    }

    public float getWeight() {
        return weight;
    }
}


class Apple extends Fruits {
    private int price;
    private String color;

    public Apple(String name, float weight, int price, String color) {
        super(name, weight);
        this.price = price;
        this.color = color;
    }

    public int getApplePrice() {
        return price;
    }

    public void appleColour() {
        System.out.println("Apple Color: " + color);
    }

    public void displayApple() {
        System.out.println("\n--- Apple Details ---");
        System.out.println("Name  : " + getName());
        System.out.println("Weight: " + getWeight() + " kg");
        System.out.println("Price : ₹" + getApplePrice());
        appleColour();
    }
}


class Mango extends Fruits {
    private int price;
    private String variety;

    public Mango(String name, float weight, int price, String variety) {
        super(name, weight);
        this.price = price;
        this.variety = variety;
    }

    public void displayMango() {
        System.out.println("\n--- Mango Details ---");
        System.out.println("Name   : " + getName());
        System.out.println("Weight : " + getWeight() + " kg");
        System.out.println("Variety: " + variety);
        System.out.println("Price  : ₹" + price);
    }
}


class Orange extends Fruits {
    private String origin;

    public Orange(String name, float weight, String origin) {
        super(name, weight);
        this.origin = origin;
    }

    public void displayOrange() {
        System.out.println("\n--- Orange Details ---");
        System.out.println("Name  : " + getName());
        System.out.println("Weight: " + getWeight() + " kg");
        System.out.println("Origin: " + origin);
    }
}




