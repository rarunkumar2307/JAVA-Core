package RECURSION;

public class Problems {
}





// To Print till the Nth Numbers
//class Main{
//    public static void main(String[] args){
//        print(1);
//    }
//    static void print(int N){
//        if(N > 10){
//            return;
//        }
//        System.out.print(N+" ");
//        print(N+1);
//    }
//}

// To print till the Nth Numbers
class Main{
    public static void main(String[] args){
        print(50);
    }
    static void print(int N){
        if(N==0){
            return;
        }
        print(N-1);
        System.out.println(N);
    }
}

// Print the Array Elements
//class Main{
//    public static void main(String[] args){
//        int[] arr={12,14,16,18};
//        printarray(arr,0);
//    }
//    public static void printarray(int arr[],int i){
//        if(i== arr.length){
//            return;
//        }
//        System.out.print(arr[i]+" ");
//        printarray(arr,i+1);
//    }
//}

// Find the given X No. in the array if find return the index No. if not find print -1
//class Main{
//    public static void main(String[] args){
//        int[] arr={12,14,16,18};
//        int x=18;
//        int i= Findarray(arr,0,x);
//        System.out.println(i);
//    }
//    public static int Findarray(int[] arr,int i,int x){
//        if(i== arr.length){
//            return -1;
//        }
//        if(arr[i]==x){
//            return i;
//        }
//        return Findarray(arr,i+1,x);
//    }
//}

// Find the Factorial
//class Main{
//    public static void main(String[] args){
//        int N=factorial(5);
//        System.out.println(N);
//    }
//    static int factorial(int N){
//        if(N<=1){
//            return 1;
//        }
//        return (N*factorial(N-1));
//    }
//}

//Sum of Array
//class Main {
//    public static void main(String[] args) {
//        int[] arr = {10, 10, 10, 10, 10, 50};
//        int i = SumOfArray(arr,0);
//        System.out.println(i);
//    }
//    static int SumOfArray(int[]arr,int i){
//        if(i==arr.length){
//            return 0;
//        }
//        return arr[i]+SumOfArray(arr,i+1);
//    }
//}

// Sum of Natural No.
//class Main {
//    public static void main(String[] args){
//        int s=sumofno(5);
//        System.out.println(s);
//    }
//    static int sumofno(int N){
//        if(N==1){
//            return 1;
//        }
//        return N+(sumofno(N-1));
//    }
//}

// Find the total Digit
//class Main {
//    public static void main(String[] args) {
//        int N=Reverse(10000000);
//        System.out.println(N);
//    }
//    static int Reverse(int N){
//        if(N==0){
//           return 0;
//        }
//        return 1+Reverse(N/10);
//    }
//}

//Sum of Digit
//class Main {
//    public static void main(String[] args) {
//        int N=Reverse(11111);
//        System.out.println(N);
//    }
//    static int Reverse(int N){
//        if(N==0){
//            return 0;
//        }
//        return N%10+Reverse(N/10);
//    }
//}

//Reverse the No.
//class Main {
//    public static void main(String[] args) {
//        int N=54321;
//        Reverse(N);
//    }
//    static void Reverse(int N){
//        if(N==0){
//            return;
//        }
//        System.out.print(N%10);
//        Reverse(N/10);
//    }
//}

//Whether check the string is palindrome or not
//class Main {
//    public static void main(String[] args) {
//        String st = "madam";
//        if(Palindrome(st,0,st.length()-1)){
//            System.out.println("Itz Palindrome");
//        }
//        else{
//            System.out.println("Itz not");
//        }
//    }
//    static Boolean Palindrome(String st,int start,int end){
//        if(start>=end){
//            return true;
//        }
//        if (st.charAt(start)!=st.charAt(end)) {
//            return false;
//        }
//        return Palindrome(st,start+1,end-1);
//    }
//}

// Print the Fibonacci till the N number
//class Main {
//    public static void main(String[] args) {
//        int n=20;
//        for(int i=0;i<n;i++){
//            System.out.print(Fibonacci(i)+" ");
//        }
//    }
//    static int Fibonacci(int n){
//        if(n==0){
//            return 0;
//        }
//        if(n==1){
//            return 1;
//        }
//        return Fibonacci(n-1)+Fibonacci(n-2);
//    }
//}

//Find the power of number
//class Main {
//    public static void main(String[] args) {
//        int base=5;
//        int pow=3;
//        int res=findpow(5,3);
//        System.out.println(res);
//    }
//    static int findpow(int base,int pow){
//        if(pow==0){
//            return 1;
//        }
//        if(pow==1){
//            return base;
//        }
//        return base*findpow(base,pow-1);
//    }
//}

//Whether check the given No. is prime or not
//class Main {
//    public static void main(String[] args) {
//        if(prime(29,2)){
//            System.out.println("Its prime");
//        }
//        else{
//            System.out.println("its not");
//        }
//    }
//    static boolean prime(int b, int r){
//        if(b <2){
//            return false;
//        }
//        if(r * r > b){
//            return true;
//        }
//        if(b % r ==0){
//            return false;
//        }
//        return prime(b, r +1);
//    }
//}