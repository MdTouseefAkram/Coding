import java.util.Scanner;

//! Count of New Maximum Elements (Prefix Maximum Count)
public class RecordBreakingElem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter");
        int n = sc.nextInt();

        int[] arr = new int[n];
        //input
        for(int i = 0; i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        
        int count = 1;
        int maxi = arr[0]; // ✅ correct place
        
        for(int i = 0; i<arr.length;i++){
            if(maxi<arr[i]){
                count++;
                maxi = arr[i];
            }
        }
        System.out.println(count);
        sc.close();
    }
}

// arr[0] = 0   // before input
/*
👉 That means:

maxi = 0
! Because now your logic compares with wrong initial value

Example:

Input:

n = 5
arr = [5, 3, 10, 2, 15]
✅ Correct case:
maxi = 5
count = 1

→ 10 > 5 → count = 2
→ 15 > 10 → count = 3

! Count of Record-Breaking Elements (Another name of this problem)
*/