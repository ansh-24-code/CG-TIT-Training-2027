import java.util.*;
public class WaterSupply_bill {
     public static double calculateUsageCharge(double usage) {
        double charge;
        if (usage <= 20) {
            charge = usage * 15;
        }
        else if (usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        }
        else {
            charge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }
        return charge;
    }
     public static double calculateRebate(double usage) {
        if (usage < 15) {
            return 100;
        }
        else {
            return 0;
        }
    }
    public static double calculateLevy(double usage, double charge) {
        if (usage > 60) {
            return charge * 0.12;
        }
        else {
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter water usage : ");
        double usage = sc.nextDouble();
        double charge = calculateUsageCharge(usage);
        double rebate = calculateRebate(usage);
        double levy = calculateLevy(usage, charge);

        double total = charge - rebate + levy;
        System.out.print("Usage Charge: Rs"+ charge);

        if (levy > 0) {
            System.out.print(" | Levy (12%): Rs"+levy);
        }
        else if (rebate > 0) {
            System.out.print(" | Rebate: Rs"+ rebate);
        }
        System.out.print(" | Total: Rs" + total);
    }


    }
    

