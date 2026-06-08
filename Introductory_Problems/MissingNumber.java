import java.util.Arrays;
import java.util.Scanner;

class MissingNumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        int[] arr = new int[n-1];
        for(int i=0;i<n-1;i++){
            arr[i] = sc.nextInt();
        }
        sc.nextLine();
        //System.out.println(Arrays.toString(arr));
        int xor = 0;
        int all = 0;
        for(int i : arr ) xor ^= i;
        // 1 2 4 5
        for(int i=1;i<=n;i++) all ^= i;
        // 1 2 3 4 5
        // both xor will cancel duplicates as xor is 0
        System.out.println(all ^ xor); // single element
    }
}