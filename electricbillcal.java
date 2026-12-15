import java.util.Scanner;
public class electricbillcal{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of units:");
        int unit=sc.nextInt();
        double cost;
        if(unit<=200){
            cost=(unit * 0.5);
            System.out.println("Rs."+Math.round(cost));
        }
        else if(unit<=400){
            cost=(unit * 0.65)+100;
            System.out.println("Rs."+Math.round(cost));
        }
        else if(unit<=600){
            cost=(unit * 0.65)+200;
            System.out.println("Rs."+Math.round(cost));
        }
        else{
            cost=(unit * 1.25)+425;
            System.out.println("Rs."+Math.round(cost));
        }
    }
}