import java.util.Scanner;

class another{
	
	public static void main(String[] args){
		
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int largest = num;
		
		while(num>0){
			
			int temp = num%10;
			
			if(temp<largest){
				
				largest = temp;
				
			}
			
			num = num/10;
			
		}
		
		System.out.println(largest);
		
	}
	
}