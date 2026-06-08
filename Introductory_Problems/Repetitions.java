import java.util.*;

class Repetitions{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		char[] c = sc.nextLine().toCharArray();
		int n = c.length;
		char prev = '0';
		int cnt = 0;
		int ans = 0;
		for(int i=0;i<n;i++){
			if(prev != c[i]){
				prev = c[i];
				cnt = 1;
			}
			else{
				cnt++;
			}
			ans = Math.max(cnt,ans);
		}
		System.out.println(ans);
	}
}
