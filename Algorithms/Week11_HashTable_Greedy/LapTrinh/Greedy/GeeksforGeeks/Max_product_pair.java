package Week11_HashTable_Greedy.LapTrinh.Greedy.GeeksforGeeks;

public class Max_product_pair {
    public static int maxProduct(int[] arr){
        int max1 = 0;
        int max2 = 0;

        for(int num : arr){
            if(num > max1){
                max2 = max1;
                max1 = num;
            }else if(num > max2){
                max2 = num;
            }
        }
        return max1*max2;
    }
    public static void main(String[] args) {
        int[] arr = new int[]{1,100,42,4,23};
        System.out.println(maxProduct(arr));
    }
}
