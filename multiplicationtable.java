import java.util.Scanner;
public class multiplicationtable{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the multiplication table number:");
        int a=sc.nextInt();
        System.out.println("Enter the range:");
        int b=sc.nextInt();
        int i=1;
        while(i<=b){
            System.out.println(a + " * " + i + " = " + (a*i));
            i++;
        }
    }
}