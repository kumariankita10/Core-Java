package questionpdf;

public class CountNumberOfWords {

	public static void main(String[] args) {
		String str="My Name is Ankita Singh";
		char[] arr=str.toCharArray();
		int count=1;
		for(int i=0;i<=str.length()-1;i++) {
			if((arr[i]==' ') && (arr[i+1]!=' ')) {
				count++;
			}
		}
		System.out.println(count);
        
		    }

	}


