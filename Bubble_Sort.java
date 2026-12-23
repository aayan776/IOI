import java.util.Scanner;
class Bubble_Sort{
    public static int[] bubble(int[] arr, int n){
        for (int i = 0; i < n; i++){
            boolean swap = false;
            for (int j = 0; j < n - i - 1; j++){
                if (arr[j] > arr[j + 1]){
                    swap_val(arr, j, j + 1);
                    swap = true;
                }
            }
            if (swap == false){
                break;
            }
        }
        return arr;
    }
    public static void swap_val(int[] arr, int idx1, int idx2){
        int temp = arr[idx1];
        arr[idx1] = arr[idx2];
        arr[idx2] = temp;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements of array: ");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int[] sorted = bubble(arr, n);
        System.out.println("Sorted Array: ");
        for (int i : sorted){
            System.out.print(i + " ");
        }
    }
}