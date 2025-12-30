public class Program2 {
    public static void main(String[] args) {
        int a = 10;
        int b = 10;
        int c = 10;

        if (a == b && b == c) {
            System.out.println("All are equal");
        } else if (a > b && a > c) {
            System.out.println("Biggest value is: " + a);
        } else if (b > a && b > c) {
            System.out.println("Biggest value is: " + b);
        } else {
            System.out.println("Biggest value is: " + c);
        }
    }
}
