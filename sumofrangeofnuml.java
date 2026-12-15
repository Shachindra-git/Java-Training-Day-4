import java.util.Scanner;
public class sumofrangeofnuml{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int start=sc.nextInt();
        int stop=sc.nextInt();
        int sum=0;
        while(start<=stop){
            sum=sum+start;
            start++;
        }
        System.out.println(sum);
    }
}