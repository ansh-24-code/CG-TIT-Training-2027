import java.util.*;
public class slabcalculator{
public static void main(String args[]){

    Scanner sc = new Scanner(System.in);
      
    double income = sc.nextDouble();
    double basetax = 0;
    double cess ;
    double totaltax;
    double netincome;

     if (income<=300000) {
            basetax = 0;
        } 
        else if (income<= 700000) {
            basetax = (income - 300000)* 0.05;
        } 
        else if (income<=1200000) {
            basetax = (400000 * 0.05)+(income - 700000)* 0.10;
        } 
        else {
            basetax = (400000 * 0.05)+(500000 * 0.10)+(income - 1200000)* 0.15;

        }

        cess =basetax*0.04;
        totaltax=basetax+cess;
        netincome = income - totaltax;
        System.out.println(netincome);
        System.out.println(totaltax);
        System.out.println(basetax);
        System.out.println(cess);

}
}