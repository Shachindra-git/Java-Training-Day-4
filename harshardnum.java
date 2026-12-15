import java.util.Scanner;
public class harshardnum{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        int sum=0;
        int temp=n;
        while(temp>0){
            sum=sum+(temp%10);
            temp=temp/10;
        }
        if(n>0 && n%sum==0)
            System.out.println("Harshard Number");
        else
            System.out.println("Not Harshard Number");
    }
}