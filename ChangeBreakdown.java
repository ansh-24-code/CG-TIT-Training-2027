import java.util.*;
public class ChangeBreakdown {
public static void calculateChange(int change) {

        int[] rupees = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int i = 0; i < rupees.length; i++) {
            int count = change / rupees[i];
 
            if (count > 0) {
                System.out.print(rupees[i] + "x" + count + " | ");
            }
            change = change % rupees[i];
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("paid amount: ");
        int paid = sc.nextInt();
        System.out.print("ticket fare: ");
        int fare = sc.nextInt();

        if (paid < fare) {
            System.out.println("Insufficient payment");
        }
        else {
            int change = paid - fare;
            System.out.println("Change Owed: Rs " + change);
            calculateChange(change);
        }

    }
    
}
