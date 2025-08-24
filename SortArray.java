import java.util.*;
class SortArray { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int length = sc.nextInt();
        int[] arr = new int[length];
        int counter = 0;
        // input array values
        while (counter < arr.length) {
            System.out.print("Enter value for index " + counter + ": ");
            arr[counter] = sc.nextInt();
            counter++;
        }
        //sort array 
        for (int i = 0; i < arr.length - 2 ; i++) {
            for (int k = 0;k < arr.length - i - 2; k++) {
                if(arr[k] > arr[k+1]){
                    int temp = arr[k];
                    arr[k] = arr[k+1];
                    arr[k+1] = temp;
                }
            }
        }
        // print array values
        for (int j = 0; j < arr.length; j++) {
            System.out.println(arr[j]);
        }
        sc.close();
        int min = arr[0];
        int max = arr[arr.length-1];
        System.out.println("minimun : " + min );
        System.out.println("maximum : " + max );
    }
}