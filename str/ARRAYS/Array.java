package ARRAYS;

import java.util.Scanner;
class Array {
    static Scanner sc = new Scanner(System.in);

//    Fing Avg of Integer
//    static float GetAvg(float... varargs) {
//        System.out.println(varargs.getClass().getSimpleName());
//        float sum = 0;
//        for (float x : varargs) {
//            sum += x;
//        }
//        return sum / varargs.length;
//    }
//    public static void main(String[] args) {
//        float a1=GetAvg(12,13,14,15,16,17,18,157);
//        float a2=GetAvg(12,23,11);
//        System.out.println(a1);
//        System.out.println(a2);

//        2D Fundamentals.Array
//        int[][] arr={
//                {1,2,3},
//                {1,4,7},
//                {12,18,9},
//                {12,23,0}
//        };
//
//        for(int j=0;j<arr[0].length;j++){      //Perform arr Transport
//            for(int i=0;i< arr.length;i++){
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
//
//
//        for(int i=0;i< arr.length;i++){       //Printing 2d Fundamentals.Array
//            for(int j=0;j<arr[i].length;j++){
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }


//       Getting And Printing 2D Fundamentals.Array
//        Scanner sc=new Scanner(System.in);
//        int r=sc.nextInt();
//        int c=sc.nextInt();
//        int[][] arr=new int[r][c];
//
//        for(int i=0;i< arr.length;i++){
//            for(int j=0;j<arr[i].length;j++){
//                arr[i][j]=sc.nextInt();
//            }
//        }
//
//        for(int i=0;i< arr.length;i++){
//            for(int j=0;j<arr[i].length;j++){
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }


//        SUM of two Fundamentals.Array
//        int r = sc.nextInt();
//        int c = sc.nextInt();
//        int[][] arr1 = new int[r][c];
//        int[][] arr2 = new int[r][c];
//
//        matrixread(arr1);
//        matrixread(arr2);
//        int[][] added = new int[r][c];
//
//        for (int i = 0; i < r; i++) {
//            for (int j = 0; j < c; j++) {
//                added[i][j] = arr1[i][j] + arr2[i][j];
//                System.out.print(added[i][j]+" ");
//            }
//            System.out.println();
//        }
//    }
//    static void matrixread( int[][] mat){
//            for (int i = 0; i < mat.length; i++) {
//                for (int j = 0; j < mat[i].length; j++) {
//                    mat[i][j] = sc.nextInt();
//                }
//            }


//        AutoBoxing
    public static void main(String[] args){
//        int i=123;
//        float f=2.234F;
//        long l=76546;
//
//        Integer intObj=i;
//        Float floatObj=f;
//        Long longObj=l;
//
//        System.out.println(i);
//        System.out.println(f);
//        System.out.println(l);

//        Unboxing - Its automatically done by JDK
//        Integer a=15;
//        Character b='D';
//        int aa=a;
//        char bb=b;
//        System.out.println(aa+" "+a);
//        System.out.println(bb+" "+b);


//        ROUNDING THE VALUE
//        double x=Math.floor(3.8);
//        double y=Math.ceil(3.2);
//        double z=Math.round(3.8);
//        double a=Math.round(3.2);
//        double b=Math.round(3.5);
//        System.out.println(x);     //3.0
//        System.out.println(y);     //4.0
//        System.out.println(z);     //4.0
//        System.out.println(a);     //3.0
//        System.out.println(b);     //4.0

//        double x=Math.pow(10,5);
//        System.out.println(x);
//        double y=Math.sqrt(100);
//        System.out.println(y);

//        double Pi=Math.PI;
//        System.out.println(Pi);
//        System.out.println(Math.sin(Pi/6));
//        System.out.println(Math.cos(Pi/3));

//        BigInteger
//        BigInteger x=new BigInteger("34483248623487438776");
//        BigInteger y=new BigInteger("34783476255272675877");
//        BigInteger sum=x.add(y);
//        System.out.println(sum);
//        BigInteger mul=x.multiply(y);
//        System.out.println(mul);
//        BigInteger pow=x.pow(254);
//        System.out.println(pow);

//        Converting int to BigInteger
//        int i=142;
//        BigInteger b=new BigInteger(i+"");

        }

    static class ProblemsOfArrays {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
    //        System.out.print("Enter the length of Fundamentals.Array:");
    //        int n= sc.nextInt();

    //        int[] arr=new int[n];

    //        FIND SUM OF ARRAY ELEMENT
    //        int sum=0;
    //        for(int i=0;i<n;i++){
    //            arr[i]= sc.nextInt();
    //            sum=sum+arr[i];
    //        }
    //        System.out.println("Sum of Fundamentals.Array Element:"+sum);


    //        FIND MAX AND MIN
    //        int MIN=Integer.MIN_VALUE;
    //        int MAX=Integer.MAX_VALUE;
    //        for(int i=0;i<n;i++){
    //            arr[i]= sc.nextInt();
    //
    //            MIN=Math.max(arr[i],MIN);
    //            MAX=Math.min(arr[i],MAX);
    //        }
    //        System.out.println("MAX Value of Fundamentals.Array:"+MIN);
    //        System.out.println("MIN Value of Fundamentals.Array:"+MAX);


    //        REVERSE THE ARRAY
    //        for(int i=0;i< arr.length;i++){
    //            arr[i]= sc.nextInt();
    //            System.out.print(arr[i]+" ");
    //        }
    //        System.out.println();
    //        for(int i = arr.length-1; i >= 0; i--){
    //            System.out.print(arr[i]+" ");


    //        PRINT THE SUBARRAYS OF ARRAY
    //        for(int i=0;i< arr.length;i++){
    //            arr[i]= sc.nextInt();
    //            }
    //        for(int a=0;a< arr.length;a++){
    //            for(int b=a;b< arr.length;b++){
    //
    //                for(int c=a;c<=b;c++){
    //                    System.out.print(arr[c]+" ");
    //                }
    //                System.out.println();


    //        2D ARRAY
    //        int[][] arr2=new int[3][9];
    //        arr2[0][1]=2;
    //        for(int i=0;i< arr2.length;i++){
    //            for(int j=0;j<arr2[0].length;j++){
    //                System.out.print(arr2[i][j]+" ");
    //            }
    //            System.out.println();
    //        }


    //        TRANSPORT THE ARRAY    AND    ROTATE THE CLOCKWISE TO 90degree
    //        int row = sc.nextInt();
    //        int column = sc.nextInt();
    //        int[][] arr2 = new int[row][column];

    //        Get the Input & Print
    //        for (int i = 0; i < row; i++) {
    //            for (int j = 0; j < column; j++) {
    //                arr2[i][j] = sc.nextInt();
    //                System.out.print(arr2[i][j] + " ");
    //            }
    //            System.out.println();
    //        }
    //        System.out.println();

    //        Transport and store the Transported value
    //        int[][] trans =new int[column][row];
    //        for (int j = 0; j < column; j++) {
    //            for (int i = 0; i<row; i++) {
    //                System.out.print(arr2[i][j] + " ");
    //                trans[i][j]=arr2[i][j];
    //            }
    //            System.out.println();
    //        }
    //        System.out.println();

    //        Reverse the ROW of stored Transported value
    //        for (int i = 0; i < column; i++) {
    //            for (int j = row - 1; j >= 0; j--) {
    //                System.out.print(trans[j][i] + " ");
    //            }
    //            System.out.println();
    //        }


    //        ONLY SWAP THE VOWELS IN THE SENTENCE
    //        String st="happy ending only happened in movies";
    //        System.out.println(st);
    //        char[] c=st.toCharArray();
    //        int f=0;
    //        int l=st.length()-1;
    //
    //        while(f<l){
    //
    //            while(c[f] != 'a' && c[f] != 'e' && c[f] != 'i' && c[f] != 'o' && c[f] != 'u' ){
    //               f++;
    //            }
    //            while(c[l] != 'a' && c[l] != 'e' && c[l] != 'i' && c[l] != 'o' && c[l] != 'u' ){
    //               l--;
    //            }
    //
    //            char cs=c[f];
    //            c[f]=c[l];
    //            c[l]=cs;
    //
    //            f++;
    //            l--;
    //
    //        }
    //        for(char d:c){
    //            System.out.print(d);
    //        }


    //        SELECTION SORT
    //        int[] arr={4,2,4,42,-1,45,-42,5};
    //
    //        for(int i=0;i< arr.length-1;i++) {
    //            int minval = arr[i];
    //            int minind = i;
    //
    //            for (int j = i + 1; j < arr.length; j++) {
    //                if (arr[j] < minval) {
    //                    minval = arr[j];
    //                    minind = j;
    //                }
    //            }
    //            int temp = arr[i];
    //            arr[i] = arr[minind];
    //            arr[minind] = temp;
    //        }
    //            for(int result:arr){
    //                System.out.print(result+" ");

    //        BUBBLE SHORT
    //        int[] arr={83,4,52,-4,44,4};
    //            for(int i=0;i<arr.length-1;i++){
    //                for(int j=0;j< arr.length-1-i;j++){
    //
    //                    if(arr[j]>arr[j+1]){
    //                        int t=arr[j];
    //                        arr[j]=arr[j+1];
    //                        arr[j+1]=t;
    //                    }
    //                }
    //            }
    //            for(int res:arr){
    //                System.out.print(res+" ");
    //            }

    //        DEFAULT ARRAY SORT METHOD
    //        int[] arr={4,2,4,42,-1,45,-42,5};
    //        Arrays.sort(arr);
    //        for(int re:arr)
    //        System.out.print(re+" ");

    //        DEFAULT SORT METHOD FOR ARRAYLIST
    //        ArrayList<Integer> l1=new ArrayList<Integer>();  //Right side <Integer> is not necessary
    //        List<Integer> l2=new ArrayList<>();              //Itz also valid
    //        l1.add(12);
    //        l1.add(16);
    //        l1.add(-3);
    //        l1.add(864);
    //        l1.add(-28);
    //        l1.add(17);
    //        Collections.sort(l1);
    //        for(int res:l1){
    //            System.out.print(res+" ");
            }

    }
}

