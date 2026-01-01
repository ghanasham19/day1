class demo{
	public static void main(String[]args){
		int []arr={2,1,5};
		int k=806;
		int n=arr[0];
		for(int i=1;i<arr.length;i++){
			n=n*10+arr[i];
		}	
		n+=k;
	System.out.println(n);

		String s="";
		s+=n;
		int index=0;
		int [] arr2=new int[s.length()];
		
		while(n>0){
			int p=1;
			int rem=n/10;
			p*=10;
				while(rem>=10){
					rem=rem/10;
					p*=10;
					
				}
				
			arr2[index]=rem;
			index++;
			n=n-rem*p;
			if(n<10){
			arr2[index]=n;
			break;
			}
		}
		
		for(int i=0;i<arr2.length;i++){
			System.out.print(arr2[i]+" ");
		}			
		

		
	}
}