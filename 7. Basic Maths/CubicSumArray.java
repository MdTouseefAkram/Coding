import java.util.Scanner;

public class CubicSumArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        //Input
        System.out.println("Enter elements:");
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int sum = 0;

        for(int i = 0; i<n; i++){
            sum += arr[i] * arr[i] * arr[i];
        }
        System.out.println("Sum of cubes = " + sum); //👉 Example: [1,2,3] → 1³ + 2³ + 3³
    }
}

/*
! 🔴 Why i = 0 is used here?
Because arrays in Java are 0-based indexed:
❓ Can you use i = 1?

! ❌ If you write:
! for (int i = 1; i < n; i++)

👉 Then:
! You skip first element (arr[0]) ❌
Sum becomes wrong
*/

