import java.util.Scanner;
public class Task1 {
    // Task 1A: Print numbers from 1 to 10 using a loop
    public static void task1A() {
        int i=1;
        while(i<=10){
            System.out.println(i);
            i++;
        }
    }
    // Task 1B: Print numbers from 1 to 10 using recursion
    public static void task1B_recursive(int i) {
        if(i==1){
            System.out.println(1);
            return;
        }
        task1B_recursive(i-1);
        System.out.println(i);
    }
    // Task 1C: Print numbers from 1 to n using a loop
    public static void task1C(int n) {
        int i=1;
        while(i<=n){
            System.out.println(i);
            i++;
        }
    }
    // Task 1D: Print numbers from 1 to n using recursion
    public static void task1D_recursive(int i, int n) {
        if(i>n){
            return;
        }
        System.out.println(i);
        task1D_recursive(i+1,n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //task1A();
        // task1B_recursive(10);
        int n=sc.nextInt();
//      task1C(n);
        task1D_recursive(1,n);
        sc.close();
    }
}