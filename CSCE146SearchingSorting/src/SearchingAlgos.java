
public class SearchingAlgos {
	public static void main(String[] args) {
		int[] array = {2,3,4,5,6,7};
		System.out.println(linSearch(array,4));
		System.out.println(binSearch(array,4,0,array.length-1));

	}
	public static boolean linSearch(int[] a, int target) {
		for(int i =0;i<a.length;i++)
			if(a[i] == target)
				return true;
		return false;
	}
	public static boolean binSearch(int[] a, int target, int start, int end) {
		if(start > end)// halting condition
			return false;
		int mid = (start+end)/2;
		if(a[mid] == target)
			return true;
		else if(a[mid] < target)//lower half of the array
			return binSearch(a,target,start,mid-1);//recur call
		else//upper half of the array
			return binSearch(a,target,mid+1,end);//recur call
	}
}
