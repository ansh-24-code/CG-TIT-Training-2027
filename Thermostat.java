import java.util.*;
public class Thermostat {
      static void selectMode(char season, int temp) {
        String mode;

        if (season =='S') {
            if (temp > 28) {
                mode = "High Cool";
            } else if (temp >= 23) {
                mode = "Eco Cool";
            } else {
                mode = "Fan only";
            }
            System.out.println("Season: Summer Temp: " + temp + " C->Mode:" + mode);
        } 
        else if (season =='W') {
            if (temp <16) {
                mode = "High Heat";
            } else if (temp <=22) {
                mode = "Eco Heat";
            } else {
                mode = "fan Only";  }
            System.out.println("Season: Winter Temp: " + temp + " C ->Mode:" + mode);
        } 
        else {
            System.out.println("nor a season");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season S or W:");
        char season = sc.next().toUpperCase().charAt(0);
        System.out.print("Enter room Temperature:");
        int temp = sc.nextInt();

        selectMode(season, temp);

    
    }
}
