import java.util.Scanner;

class SumOfNum{
	
	public static void main(String[] args){
		
		Scanner sc = new Scanner(System.in);
		System.out.println("input the number");
		int num= sc.nextInt();
		int sum=0;
		int[] cum;		
		int i =0;
		int j =0;
		int temp = num;
		
		 
		 while(temp>0){
			 
			 sum = temp%10;
			 temp=temp/10;
			 j++;
		 }
		 cum = new int[j];
		 
		 while(num>0){
			 
			 sum = num%10;
			 cum[i]=sum;
			 num=num/10;
			 i++;
			 
		 }
		 
		 int largest = cum[0];
		 while(i<cum.length){
				if(cum[i]>largest){
				largest=cum[i];
				}
				i++;
				
		 }
		 System.out.println(largest);
			
			 
		
	}
	
}