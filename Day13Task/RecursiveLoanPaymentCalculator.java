import java.util.Scanner;

class RecursiveLoanPaymentCalculator {

    static int calculateTotal(int payment, int months) {

        if (months == 1) {
            return payment;
        }

        return payment + calculateTotal(payment, months - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int payment = sc.nextInt();
        int months = sc.nextInt();

        System.out.println("Total Payment: " +
        calculateTotal(payment, months));
    }
}