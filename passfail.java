import java.util.Scanner;
public class passfail
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter marks :");
        int i = sc.nextInt();
    if(i>=33)
    {
        System.out.println("Student is pass");
    }
    else{
        System.out.println("Student is fail");
    }
}
}
