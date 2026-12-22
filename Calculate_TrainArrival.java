import java.util.*;
public class Calculate_TrainArrival {
    public static int calculateTotalMinutes(int hour, int minute, int duration) {
        return (hour * 60) + minute + duration;
    }
    public static int calculateDays(int totalMinutes) {
        return totalMinutes / 1440;
    }
    public static int calculateHour(int totalMinutes) {
        return (totalMinutes % 1440) / 60;
    }
    public static int calculateMinute(int totalMinutes) {
        return totalMinutes % 60;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter departure minute: ");
        int minute = sc.nextInt();

        System.out.print("Enter travel duration in minutes: ");
        int duration = sc.nextInt();

        int totalMinutes = calculateTotalMinutes(hour, minute, duration);

        int days = calculateDays(totalMinutes);

        int arrivalHour = calculateHour(totalMinutes);

        int arrivalMinute = calculateMinute(totalMinutes);

        System.out.println(
            "Arrival Time:"+ arrivalHour+ ":" + arrivalMinute+ "(+"+ days+ " day)" );

        
    }
}
