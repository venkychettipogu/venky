package aravind;

public class fan {
    String shape;
    String colour;
    int price;
    String company_name;

    public void rotate() {
        System.out.println("fan is rotating");
    }

    public static void main(String[] args) {
        fan f = new fan();

        f.rotate();

        f.shape = "triangle";
        f.colour = "brown";
        f.price = 1500;
        f.company_name = "usha";

        System.out.println(f.shape);
        System.out.println(f.colour);
        System.out.println(f.price);
        System.out.println(f.company_name);
    }
}
