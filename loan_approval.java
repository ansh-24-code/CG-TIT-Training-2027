import java.util.*;
public class loan_approval{
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);

        int cred_score =sc.nextInt();

        double income =sc.nextDouble();
        double debt =sc.nextDouble();

        String verdict ;
        if (cred_score < 600){
            verdict = "rejected";
        }
        else if (cred_score >=750 && debt <=40){
            verdict ="approved(prime 9.0%)";
        }

         
        else if (cred_score >= 600 && cred_score <= 749 && debt <= 35 && income >= 400000) {
            verdict = "approved (standard 11.5%)";
        }
        else {
            verdict = "manual review";}
        

        
      
                    System.out.println("loan verdict: " + verdict);
                }
            }    
