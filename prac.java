
public class prac {

    static boolean dec(int[] arr, int inx) {
        if(inx == arr.length - 1) return true; 
        if(arr[inx] > arr[arr.length-1]) return false;
        return dec(arr, inx+1);         
    }

    public static void main(String[] args) {
        int arr[] = {100,20,30,40};
        int inx = 0;//git
        System.out.print(dec(arr, inx));
    }
}
