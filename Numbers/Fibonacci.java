package Numbers;

class A{
     public void print(int n){
        for(int i=0; i<n;i++){
            System.out.print(fibonacci(i) + " ");
        }
    }
    public int fibonacci(int num){
        if(num==0){
            return 0;
        }
        if(num==1){
            return 1;
        }
        return fibonacci(num-1) + fibonacci(num-2);
    }
}
public class Fibonacci {
    public static void main(String[] args) {
        A a = new A();
        a.print(7

        );
    }
}

