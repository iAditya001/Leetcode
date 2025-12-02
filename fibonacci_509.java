import java.util.Scanner;

public class fibonacci_509{
    public static int fib(int n) {
        if(n==0){
            return 0;
        }
        else if(n==1){
            return 1;
        }
        int firstTerm=0;
        int secondTerm=1;
        for(int i=1;i<=n;i++){
            int thirdTerm = firstTerm + secondTerm;
            firstTerm = secondTerm;
            secondTerm = thirdTerm;
        }
            return firstTerm;
        
    }
    public static void main(String[] args) {
       
        System.out.print("Enter the value: ");
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("Fibonacci number for "+n+" is "+fib(n)+".");

        
        
    }
}