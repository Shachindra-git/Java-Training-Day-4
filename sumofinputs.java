import java.util.Scanner;
public class sumofinputs{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int num,sum=0;
        do{
            num=sc.nextInt();
            if(num!=-1)
                sum=sum+num;
        }while(num!=-1);
        System.out.println(sum);
    }
}