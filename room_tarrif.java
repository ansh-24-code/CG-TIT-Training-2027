
import java.util.*;

public class room_tarrif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter room ");
        char room = sc.next().toUpperCase().charAt(0);

        System.out.print("enter number of night:");
        int nights = sc.nextInt();

        System.out.print("peak season? (true or false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("weekend? (true or false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print(" include breakfast? (true orfalse): ");
        boolean breakfast = sc.nextBoolean();
        double baserate;
        switch (room) {
            case 'S': baserate = 2500;
                break;
            case 'D':baserate = 4000;
                break;
            case 'U':baserate = 7000;
                break;
            default:System.out.println("invalid room");
                return;
        }
        double nightlyrate = baserate;

        if (peak) {
            nightlyrate += baserate * 0.25;
        }
        if (weekend) {
            nightlyrate += 500;
        }
        if (breakfast) {
            nightlyrate += 350;
        }
        double total = nightlyrate * nights;
        System.out.println("nightly rate :"+ nightlyrate);
        System.out.printf("3-night total: "+ total);

        
    }
}
