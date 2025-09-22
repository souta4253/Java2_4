
public class Exp4_2 {

	public static void main(String[] args) {
		int[] num1 = {12,45,3,67,22,90,15};
		
		int max = num1[0];
		
		for(int i = 0;i <= 6;i++) {
			if(max < num1[i]) {
				max = num1[i];
			}
		}
		System.out.println(max);
	}

}
