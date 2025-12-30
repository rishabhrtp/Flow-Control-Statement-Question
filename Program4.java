public class Program4 {
    public static void main(String[] args) {
        int a = 100;
        int b = 70;
        int c = 90;

        if (a + b > c && a + c > b && b + c > a) {

            if (a == b && b == c)
                System.out.println("Equilateral triangle");
            else if (a == b || b == c || a == c)
                System.out.println("Isosceles triangle");
            else
                System.out.println("Scalene triangle");

        } else {
            System.out.println("Invalid triangle");
        }
    }
}
