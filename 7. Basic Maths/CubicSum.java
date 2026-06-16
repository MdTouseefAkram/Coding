import java.util.Scanner;

//! Sum of Cubes of First N Natural Numbers
public class CubicSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int sum = 0;

         for(int i = 1; i<=n; i++){ // i = 0 also work but useles becoz 0*0*0 always 0 , nothing add to sum variable so recommended to start i from 1.
            sum += i*i*i;
         }

         System.out.println("Sum of cubes = "+ sum);
    }
}

/*
! ❌ If you write i < n
for (int i = 1; i < n; i++)

! 👉 This is NOT correct for sum from 1 to n
🔴 Why?
Because the loop will run:
i = 1 to n-1
It will skip n³

🧠 Example
If n = 3

Your loop (i < n)
1³ + 2³ = 1 + 8 = 9 ❌
Correct loop (i <= n)
1³ + 2³ + 3³ = 1 + 8 + 27 = 36 ✅
! ✅ Correct Version
for (int i = 1; i <= n; i++)
*/
