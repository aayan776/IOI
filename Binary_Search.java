import java.util.Scanner;
class Binary_Search{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        System.out.println("ENter target to search for: ");
        int key = sc.nextInt();

        int low = 0;
        int high = n - 1;
        int mid;
        int index = -1;

        while (low <= high){
            mid = (low + high) / 2;
            if (arr[mid] == key){
                index = mid;
                break;            
            }else if (arr[mid] < key){
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }
        if (index != -1){
            System.out.println("Element found at index: " + index);
        }else{
            System.out.println("ELement not found");
        }
    }
}