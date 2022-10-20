import java.util.Scanner;

public class DrawInvHalfPine {
	public static void main(String[] args) {
		int p = 1;
		int start = 0;

		Scanner scnr = new Scanner(System.in);
		int pineTrunkWidth = 0;
		int pineBranchWidth = 0;
		String symbol;

		System.out.print("Enter the symbol: ");
		symbol = scnr.next();

		System.out.print("Enter the pine trunk width: ");
		pineTrunkWidth = scnr.nextInt();

		boolean works = true;

		while (works){
			System.out.print("Enter the pine branch width: ");
			pineBranchWidth = scnr.nextInt();
			if(pineBranchWidth > pineTrunkWidth){
				works =false;
			}
		}

	
	   System.out.println();

	   for (int i  =0; i < pineBranchWidth - pineTrunkWidth +1; i++){
		   System.out.println(symbol.repeat(pineTrunkWidth));
	   }
	   for(int j = 0; j < 2; j++){
		   if(j == 1){
			   p = 1;
			   start = pineBranchWidth - 1;
			   if ( pineBranchWidth %2 ==1){
				   start =  pineBranchWidth - 2;
			   }
		   }else{
			   p = pineTrunkWidth;
			   start = pineBranchWidth;
		   }
		   for(int i = start; i >= p; i--){
			   System.out.println(symbol.repeat(i));
		   }
	   }


		// draw middle layer
	

		// draw top layer
	

	}
}
