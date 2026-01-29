import java.util.Scanner;

class findeveninnum{
	
	public static void main(String[] args){
		
		Scanner sc = new Scanner(System.in);
		
		int num = sc.nextInt();
		int j=0;
		int temp = num;
		int i =0;
		int[] arr;
		int sum,bum;
		while(temp>0){
			
			sum=temp%10;
			temp=temp/10;
			j++;
			
		}
		
		arr = new int[j];
		
		while(num>0){
			
			sum=num%10;
			arr[i]=sum;
			num=num/10;
			i++;
			
		}
		i=0;
		while(i<arr.length){
			if(arr[i]%2==0){
				System.out.print(arr[i]);
			}
			i++;
			
		}
		
		
		
	}
}