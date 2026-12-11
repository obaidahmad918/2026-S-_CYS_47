import java.util.Scanner;

class Walls {

    private String flavor;
    private int scoops;
    private String coneType;
    private int price;

    public Walls() {
        this("Vanilla", 1, "Sugar");
    }

    public Walls(String flavor, int scoops, String coneType) {
        this.flavor = flavor;
        this.scoops = scoops;
        this.coneType = coneType;

        price = scoops * 75;
        if (coneType.equalsIgnoreCase("Waffle")) {
            price = price + 40;
        }
    }

    public void display() {
        System.out.println("\n--- Your Order ---");
        System.out.println("Flavor    : " + flavor);
        System.out.println("Scoops    : " + scoops);
        System.out.println("Cone type : " + coneType);
        System.out.println("Price     : Rs. " + price);
    }
}

public class Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Walls Ice Cream!");
        System.out.println("Flavors:");
        System.out.println("1. Chocolate");
        System.out.println("2. Vanilla");
        System.out.println("3. Strawberry");
        System.out.println("4. Mango");
        System.out.println("5. Tutti Fruit");
        System.out.println("6. Almond Crunch");
        System.out.println("7. Coffee");
        System.out.print("Choose flavor (1-7): ");
        int f = input.nextInt();

        String flavor;
        switch (f) {
            case 1: flavor = "Chocolate"; break;
            case 2: flavor = "Vanilla"; break;
            case 3: flavor = "Strawberry"; break;
            case 4: flavor = "Mango"; break;
            case 5: flavor = "Tutti Fruit"; break;
            case 6: flavor = "Almond Crunch"; break;
            case 7: flavor = "Coffee"; break;
            default:
                System.out.println("Invalid flavor, using Vanilla.");
                flavor = "Vanilla";
        }

        System.out.print("How many scoops? ");
        int scoops = input.nextInt();
        if (scoops < 1) {
            System.out.println("Scoops cannot be less than 1, setting it to 1.");
            scoops = 1;
        }

        System.out.println("Cone type: 1. Sugar   2. Waffle");
        System.out.print("Choose cone (1 or 2): ");
        int c = input.nextInt();

        String cone;
        if (c == 2) {
            cone = "Waffle";
        } else {
            cone = "Sugar";
        }

        Walls order = new Walls(flavor, scoops, cone);
        order.display();

        System.out.println("\nDefault ice cream (no arguments):");
        Walls def = new Walls();
        def.display();

        input.close();
    }
}
