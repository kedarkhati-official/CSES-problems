import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
// add all even number first then all odds
class Permutations{
    static List<Integer> ans = null;
    public static void main(String[] args) throws IOException{
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        )){
            int n = Integer.parseInt(br.readLine());
            StringBuilder sb = new StringBuilder();
            if(n == 1){
                System.out.println(1);
                return ;
            } 
            if(n < 4){
                System.out.println("NO SOLUTION");
            }else{
                int i = 0,el = 2;
                while(el <= n){ //even
                    sb.append(el+" ");
                    i++;
                    el += 2;
                    if(i == 30){
                        i = 0;
                        System.out.println(sb.toString());
                        sb.setLength(0);
                    }
                }
                el = 1; i =0;
                while(el <= n){ //even
                    sb.append(el+" ");
                    i++;
                    el += 2;
                    if(i == 30){
                        System.out.println(sb.toString());
                        i = 0;
                        sb.setLength(0);
                    }
                }
                System.out.println(sb.toString());
            }
        }
    }
}