import java.util.*;
public class cargo {
 public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
         char zone = sc.next().toUpperCase().charAt(0);
        double weight = sc.nextDouble();
        boolean hazardous = sc.nextBoolean();
        boolean priority = sc.nextBoolean();
         double rate = 0;

        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("not found");
                return; }

    double basecharge = weight*rate;

    double heavyfee = 0;
        if (weight > 50) {
            heavyfee = basecharge * 0.10;
        }
        double hazardfee = 0;
        if (hazardous) {
            hazardfee = 500;
        }
        double total = basecharge + heavyfee + hazardfee;

        if (priority) {
            total = total * 1.25;
        }
          System.out.println( basecharge);
        System.out.println( heavyfee);
        System.out.println(hazardfee);
        System.out.println(total);

 }
}
