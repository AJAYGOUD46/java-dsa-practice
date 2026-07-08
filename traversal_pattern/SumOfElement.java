package traversal_pattern;

public class SumOfElement {

    public static void main(String[] args) {
         
         int[] arr = {20,32,10,50};
        int sum =0;
        System.out.println("array elements are: ");

        for(int i = 0; i<arr.length; i++){

         System.out.println("index " + i + " : " + arr[i] );

         sum += arr[i];
      }
        System.out.println("sum of array: "+sum);

        
    }
    
}
