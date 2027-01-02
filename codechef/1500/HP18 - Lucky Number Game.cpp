import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while(t-- > 0) {
            int n = scanner.nextInt();
            int a = scanner.nextInt(), b = scanner.nextInt();

            int[] nums = new int[n];

            for(int i = 0; i < n; nums[i++] = scanner.nextInt());

            int bobOnly = 0;
            int aliceOnly = 0;
            int common = 0;

            for(int num : nums) {

                if(num % a == 0 && num % b == 0) {
                    common++;
                }
                else if(num % a == 0) {
                    bobOnly++;
                }
                else if(num % b == 0) {
                    aliceOnly++;
                }
            }

            if(bobOnly > aliceOnly ||
               (bobOnly == aliceOnly && common > 0)) {

                System.out.println("BOB");

            } else {

                System.out.println("ALICE");
            }
        }
    }
}