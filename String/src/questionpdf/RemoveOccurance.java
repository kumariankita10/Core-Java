package questionpdf;
//Write a java program remove all occurrences of a given character from String
public class RemoveOccurance {

	public static void main(String[] args) {
		String str="banana";
		char[]arr=str.toCharArray();
		String result="";
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]=='a')continue;
			result+=arr[i];
		}
			
			System.out.println(result);
		}
	
}


