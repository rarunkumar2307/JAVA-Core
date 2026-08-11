package Class;

import java.util.Scanner;

public class Dummy {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Tables You Want:");
        int n = sc.nextInt();
        tables(n);

        for(char c='A';c<='Z';c++){
            System.out.print(c+"\t");
        }
    }
    public static void tables(int n){
        if(n==0){
            System.out.println("Invalid Number");
            return;
        }
        for(int i=1;i<=10;i++){
            System.out.println(i+"*"+n+"="+i*n);
        }
    }
}