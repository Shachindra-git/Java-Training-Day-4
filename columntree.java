import java.util.Scanner;
public class columntree{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of columns:");
        int cols=sc.nextInt();
        System.out.println("Enter number of rows:");
        int rows=sc.nextInt();
        System.out.println("Enter tree number:");
        int n=sc.nextInt();

        if(n>cols && n<=2*cols || (n>(rows-2)*cols && n<=(rows-1)*cols))
            System.out.println("It is a mango tree");
        else
            System.out.println("It is not a mango tree");
    }
}