import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class IncreasingArray{
    public static void main(String[] args) throws IOException{
        try(BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in))){

            int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        long ans = 0, max = 0;
        for(int i=0;i<n;i++){
            int arr = Integer.parseInt(st.nextToken());
            if(arr > max) max = arr;
            ans += max-arr;
        }
        System.out.println(ans);
        
        }
    }
}