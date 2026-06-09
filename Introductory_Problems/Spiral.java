import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Spiral{
    public static void main(String[] args) throws IOException{
        try(BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)   
        )){
            long t = Long.parseLong(br.readLine());
            StringTokenizer st = null;
            while(t > 0){
                t--;
                st = new StringTokenizer(br.readLine());
                long r = Long.parseLong(st.nextToken());
                long c = Long.parseLong(st.nextToken());
                long l = Math.max(r,c);
                long other = r + c - l;
                long start = (l-1)*(l-1)+1;
                long end = l * l;
                long ans = 0;
                //  start + other - 1 or end - (other-1);
                if(l == c){
                    if(l % 2 == 0) ans = start + other - 1;
                    else ans = end - (other-1);
                }else{
                    if(l % 2 == 0) ans = end - (other-1);
                    else ans = start + other - 1;
                }
                System.out.println(ans);
            }
        }
    }
}