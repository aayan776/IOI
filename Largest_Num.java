import java.util.Arrays;
public class Largest_Num{
    public static boolean compare(int n1, int n2){
        String s1 = String.valueOf(n1);
        String s2 = String.valueOf(n2);
        return (s1 + s2).compareTo(s2 + s1) > 0;
    }
    public static String largest(int[] nums){
        int n = nums.length;

        for (int i = 0; i < n; i++){
            int max_index = i;
            for (int j = i + 1; j < n; j++){
                if (compare(nums[j], nums[max_index])){
                    max_index = j;
                }
            }
            int temp = nums[i];
            nums[i] = nums[max_index];
            nums[max_index] = temp;
        }
        if (nums[0] == 0){
            return "0";
        }
        StringBuilder result = new StringBuilder();
        for (int num : nums){
            result.append(num);
        }
        return result.toString();
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 34, 65, 7};

        System.out.println("Given array = " + Arrays.toString(arr));

        System.out.println("Largest number = " + largest(arr));
    }
}