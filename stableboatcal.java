import java.util.Scanner;
public class stableboatcal{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter maximum weight:");
        int max=sc.nextInt();
        System.out.println("Enter number of adults:");
        int an=sc.nextInt();
        System.out.println("Enter number of children:");
        int cn=sc.nextInt();

        int tw=(an*75)+(cn*50);
        if(tw<=max)
            System.out.println("Boat is stable");
        else
            System.out.println("Boat will drown");
    }
}
