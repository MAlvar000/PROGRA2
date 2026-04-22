public class insertion{
    public static void Insertion(int[]arr){
        int n = arr.length;
        for(int i = 1; i<n;i++){
            int carta = arr[i];
            int j =  i-1;

            while(j>=0 && arr[j>carta]){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1]=carta; 
        }

    }
}