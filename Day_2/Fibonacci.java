package Day_2;

import java.util.Scanner;

public class Fibonacci {

    public void fibonacciSeries(int n){

        if(n >= 2){

            int a = 0;
            int b = 1;
            int next;

            System.out.print(a + " " + b + " ");

            for(int i = 2; i < n; i++){

                next = a + b;

                System.out.print(next + " ");

                a = b;
                b = next;
            }
        }
        else{
            System.out.println("Enter a value greater than or equal to 2");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        Fibonacci fb = new Fibonacci();
        fb.fibonacciSeries(n);

        sc.close();
    }
}