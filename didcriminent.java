import java.util.*;
public class didcriminent {
    public static void main(String args[]){
       Scanner sc =new Scanner(System.in);

              System.out.print("Enter a:");
        double a = sc.nextDouble();

        System.out.print("Enter b:");
        double b = sc.nextDouble();

        System.out.print("Enter c:");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("invalid: not a quadratic equation");
        }

        double D = (b * b) - (4 * a * c);

        System.out.println("discriminant: "+ D);

        if (D > 0) {
            double root1 = (-b + Math.sqrt(D)) / (2 * a);
            double root2 = (-b - Math.sqrt(D)) / (2 * a);

            System.out.println("nature: two real roots");

            System.out.printf("root 1: root 2"+
                              root1, root2);
        }
        else if (D == 0) {
            double root = -b / (2 * a);

            System.out.println("nature: one repeated real root");
            System.out.printf("Root:"+ root);
        }
        else {
            System.out.println("nature: complex (no real roots)");
        }




    }
    
}

