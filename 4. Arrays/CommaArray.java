import java.util.ArrayList;
import java.util.Scanner;

public class CommaArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine(); // because size of array in not known so use string
        //"1,2,3"
        if(input.startsWith("[") && input.endsWith("]")){
            input= input.substring(1,input.length()-1);
        } 
        //[1,2,3] for above line handle this scene. for barackets. for input array.
        /*[1,2,3] i/p
        1 2 3  o/p*/

        String[] ch = input.split(","); //!input stores in ch[].
        //'1' '2' '3' , ow ready for array.  

        ArrayList<Integer> arr = new ArrayList<>();

        // for(String token:ch){
        //     //token = "1"
        //     int num = Integer.parseInt(token);
        //     arr.add(num);
        // }
        for(int i = 0; i<ch.length;i++){ //! input present in ch[] , we convert into int and push in arr array.
            int num = Integer.parseInt(ch[i]); //convert into int from ch.
            arr.add(num); //add integer array into arr array.
        }
        // for(int a:arr){
        //     System.out.print(a+" ");
        // }

        //!print arr
        for(int i = 0 ;i<arr.size();i++){
            System.out.print(arr.get(i)+" ");
        }
        sc.close();
    }
}
//This program takes numbers separated by commas from the user and converts them into an ArrayList of integers
