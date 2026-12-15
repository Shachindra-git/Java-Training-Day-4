import java.util.Scanner;
public class automorphic{
    public static void main(String[]args){
        System.out.println("Enter a number:");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int sq=a*a;
        if (sq%10==a||sq%100==a||sq%1000==a)
            System.out.println("Automorphic Number");
        else
            System.out.println("Not Automorphic Number");
    }
}