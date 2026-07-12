import java.util.Scanner;
public class Divisibleby {
    public static void main(String args[])
        {
            Scanner sc = new Scanner(System.in);
            int a= sc.nextInt();
            int b= sc.nextInt();
            if(a%5 == 0 && b%11 == 0){
            System.out.println("no. is divisible by 5 and 11 ");
        }
        else{
            System.out.println("no. is  not divisible by 5 and 11");
        }
}
}

