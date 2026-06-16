import java.util.Scanner;

public class ValidString{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String");
        String s = sc.nextLine();
        int countStar = 0;
        int countHash = 0;

        char[] ch = s.toCharArray();

        for(int i = 0; i<ch.length;i++){
            if(ch[i]== '*')
               countStar++; 
             else if (ch[i]=='#'){
                countHash++;
            }
        }
        System.out.println(countStar-countHash);
    }
}
//-ve show need star and +ve show need hash and 0 show valid string.

/*
! Test Case 1

Input:

*#*#

Output:

0

Explanation:
Stars = 2, Hash = 2 → Balanced

! Test Case 2

Input:

**##

Output:

0

Explanation:
Stars = 2, Hash = 2 → Balanced

| Input   | Output | Meaning |
| ------- | ------ | ------- |
| *#*#    | 0      | Valid   |
| ***#    | 2      | Extra * |
| ####    | -4     | Extra # |
| (empty) | 0      | Valid   |

*/