import java.util.*;
class Data{
    int value;
    int index;
    int count;

    public Data(int value, int index){
        this.value = value;
        this.index = index;
        this.count = 0;
    }
}
class Sort_probs{
    public static void sortByFreq(int[] arr){
        if (arr == null || arr.length < 2) return;

        HashMap<Integer, Data> hm = new HashMap<>();

        for (int i = 0; i < arr.length; i++){
            if (!hm.containsKey(arr[i])){
                hm.put(arr[i], new Data(arr[i], i));
            }
            hm.get(arr[i]).count++;
        }

        List<Data> values = new ArrayList<>(hm.values());

        values.sort((a,b) -> {
            if (a.count != b.count) return Integer.compare(b.count, a.count);
            else return Integer.compare(a.index, b.index);
        });

        int k = 0;
        for (Data data : values){
            for(int j = 0; j < data.count; j++){
                arr[k] = data.value;
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,1,1,1,4,4,4,3,3,6,8,9,8,0,2};

        System.out.println("Original array: " + Arrays.toString(arr));

        sortByFreq(arr);

        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}