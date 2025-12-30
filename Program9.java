public class Program9 {
    public static void main(String[] args) {

        double total = 1200;
        System.out.println("Total shopping price is : " + total);

        if (total >= 10000) {
            System.out.println("You get 40% discount");
            total = total * 0.6;

        } else if (total >= 6000) {
            System.out.println("You get 30% discount");
            total = total * 0.7;

        } else if (total >= 3000) {
            System.out.println("You get 20% discount");
            total = total * 0.8;

        } else {
            System.out.println("You get 8% discount");
            total = total * 0.92;
        }

        System.out.println("After discount you have to pay : " + total);
    }
}
