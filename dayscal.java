import java.util.Scanner;
public class dayscal{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter month:");
        int m=sc.nextInt();
        System.out.println("Enter year:");
        int y=sc.nextInt();

        switch(m){
            case 1,3,5,7,8,10,12:
                System.out.println("Number of days is 31");
                break;
            case 4,6,9,11:
                System.out.println("Number of days is 30");
                break;
            case 2:
                if(y%4==0)
                    System.out.println("Number of days is 29");
                else
                    System.out.println("Number of days is 28");
        }
    }
}