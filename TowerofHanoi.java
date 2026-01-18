import java.util.*;

public class TowerofHanoi {

    // recursive method to solve Tower of Hanoi puzzle
    public static void toh(int n, int t1, int t2, int t3) {
        // base case: if no disks left, return
        if (n == 0) {
            return;
        }

        // move n1 disks from t1 to t3 using t2 as auxiliary
        toh(n - 1, t1, t3, t2);

        // move the nth disk from t1 to t2
        System.out.println("Move disk " + n + " from tower " + t1 + " to tower " + t2);

        // move the n1 disks from t3 to t2 using t1 as auxiliary
        toh(n - 1, t3, t2, t1); 
    }

    // main method 
    public static void main(String[] args) {
        // create scanner object to read input
        Scanner scn = new Scanner(System.in);

        // ask the user to input the number of disks
        System.out.print("Enter the number of disks: ");
        int n = scn.nextInt();

        //ask the user to input the numbers of the towers
        System.out.print("enter the number for the first tower: ");
        int t1 = scn.nextInt();

        System.out.print("enter the number for the second tower: ");
        int t2 = scn.nextInt();
    
        System.out.print("enter the number for the third tower: ");
        int t3 = scn.nextInt();

        // call the toh method to solve the puzzle
        toh(n, t1, t2, t3);

        scn.close();
    }
}