package PROBLEMS;

public class Complex {
    int real;
    int imaginary;

    Complex(int real,int imaginary){
        this.real=real;
        this.imaginary=imaginary;
    }

    Complex add(Complex result){
        return new Complex(this.real+result.real,this.imaginary+result.imaginary);
    }

    void print(){
        System.out.println(real+"+"+imaginary+"i");
    }

    public static void main(String[] args){
        Complex result1=new Complex(12,767);
        Complex result2=new Complex(14,-100);

        Complex sum=result1.add(result2);
        sum.print();
    }
}

