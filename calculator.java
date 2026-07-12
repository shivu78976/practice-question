import java.util.Scanner;
public class calculator
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first no. :");
        int a = sc.nextInt();
        System.out.println("Enter secobd no. :");
        int b = sc.nextInt();
        System.out.println("enter operators(+,*,-,/");
        char op = sc.next().charAt(0);
        if(op == '+')
       {
        System.out.println("Answer = "+ (a+b));
       }
       else if(op == '*')
       {
        System.out.println("Answer = "+(a*b));
       }
       else if (op == '-')
       {
        System.out.println("Answer = "+(a-b));
       }
       else if(op == '/')
       {
        System.out.println("Answer = "+(a/b));
       }
       else
       {
        System.out.println("Invalid operator");
       }
    }
}