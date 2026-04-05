package DailyProblems;

public class Robot_Return_657 {
	public static void main(String[] args) {
		String str="UU";
		boolean b = judgeCircle(str);
		System.out.println(b);

	}
	public static boolean judgeCircle(String moves) {
		int x=0,y=0;
		for(char c:moves.toCharArray()){
			if(c=='U'){
				y++;
			}
			if(c=='D'){
				y--;
			}
			if(c=='R'){
				x++;
			}
			if(c=='L'){
				x--;
			}
		}
		return x==0 && y==0;
	}
}
