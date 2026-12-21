import java.util.*;
public class calculatemonth {
    public static void main(String args[]){
            Scanner sc = new Scanner(System.in);

        
        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int daysinMonth;
        boolean leapYear = (year % 400 == 0) ||(year % 4 == 0 && year % 100 != 0);
        switch (month) {
            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                daysinMonth = 31;
                break;

            case 4: case 6: case 9: case 11:
                daysinMonth = 30;
                break;

            case 2:
                daysinMonth = leapYear ? 29 : 28;
                break;

            default:
                System.out.println("Invalid month");
                return;
        }

        if (day < daysinMonth) {
            day++;
        } else {
            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            } else {
                month++;
            }
        }

        System.out.println(day);
        System.out.println(month);
        System.out.println(year);
    }
    
}
