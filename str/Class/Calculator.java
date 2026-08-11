package Class;

import java.util.Scanner;
public class Calculator {
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        System.out.println("1.Addition");
        System.out.println("2.Subtract");
        System.out.println("3.Multiply");
        System.out.println("4.Divide");

        System.out.print("\t\t\tSelect the Input:");
        int n=sc.nextInt();
        if(n>=5){
            System.out.println("Invalid Input");
            return;
        }
        System.out.print("\t\t\tEnter 1st number:");
        int a=sc.nextInt();
        System.out.print("\t\t\tEnter 2nd number:");
        int b=sc.nextInt();


        System.out.println("Processing...");
        Thread.sleep(1500);


        if(n==1) System.out.println("RESULT:"+add(a,b));
        else if(n==2) System.out.println("RESULT:"+sub(a,b));
        else if(n==3) System.out.println("RESULT:"+mul(a,b));
        else if(n==4) System.out.println("RESULT:"+div(a,b));
    }
    public static int add(int a,int b){
        return a+b;
    }
    public static int sub(int a,int b){
        return a-b;
    }
    public static int mul(int a,int b){
        return a*b;
    }
    public static int div(int a,int b){
        return a/b;
    }
}
