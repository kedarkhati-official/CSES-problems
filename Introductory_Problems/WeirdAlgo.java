import java.util.*;

public class WeirdAlgo {
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        long n = Long.parseLong(sc.nextLine()); // prevent overflow
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if(n == 1) {
            System.out.println(1);
            return ; 
        }
        do{
            if(i == 30){ // prevent heap overflow
                System.out.print(sb.toString());
                i = 0;
                sb.setLength(0);
            }
            sb.append(n + " ");
            i++;
            if(n % 2 == 0){
                n /= 2;
            }else{
                n = n*3 + 1;
            }
        }while(n != 1);
        sb.append(1 + " ");
        System.out.println(sb.toString());
    }
}
