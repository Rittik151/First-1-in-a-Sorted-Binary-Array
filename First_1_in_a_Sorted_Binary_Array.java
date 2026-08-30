import java.util.*;

class First_1_in_a_Sorted_Binary_Array {
    public int firstIndex(int arr[]) {
        // code here
        int n = arr.length;
        for(int i = 0;i<n;i++){
            if(arr[i]==1)return i;
        }
        return -1;
    }
}