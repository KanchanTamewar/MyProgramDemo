package program;

public class Nestedif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int per= 90;
		if(per<40) {
			System.out.println("Fail");
		} else if(per>41 && per<=59) {
			System.out.println("You are passes with second class");
		} else if(per>60 && per<=89) {
			System.out.println("You are passed with first class");
		} else {
			System.out.println("A+");
		}
	}

}
