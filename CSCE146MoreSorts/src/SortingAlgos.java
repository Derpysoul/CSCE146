/*
 * 
 */
public class SortingAlgos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] abc = {1,6,5,3,9,4};
		quickSort(abc,0,abc.length-1);
		
		for(int i=0;i<abc.length;i++) {
			System.out.println(abc[i]);
		}
	}
	public static void mergeSort(int[] a) {
		int size = a.length;
		if(size < 2)
			return;
		int mid = size/2;
		int leftSize = mid;
		int rightSize = size - mid;
		int[] left = new int[leftSize];
		int[] right = new int[rightSize];
		for(int i= 0; i<mid;i++) {
			left[i] = a[i];
		}
		for(int i = mid;i<size;i++)
			right[i-mid] = a[i];
		mergeSort(left);
		mergeSort(right);
		merge(left,right,a);
	}
	public static void merge(int[] left, int[] right, int [] a) {
		int leftSize = left.length;
		int rightSize = right.length;
		int i=0;//LEFT
		int j=0;//RIGHT
		int k=0;//A - The merge array
		while(i<leftSize && j<rightSize) {
			if(left[i] <= right[j]) {
				a[k] = left[i];
				i++;
				k++;
			}
			else {
				a[k] = right[j];
				j++;
				k++;
			}
		}
		//Left overs
		while(i<leftSize) {
			a[k] = left[i];
			i++;
			k++;
		}
		while(j<rightSize) {
			a[k] = right[j];
			j++;
			k++;
		}
	}
	public static void quickSort(int[] a, int start, int end) {
		if(start >= end)
			return;
		int pivotIndex = partition(a,start,end);
		quickSort(a,start,pivotIndex-1);
		quickSort(a,pivotIndex+1,end);
		
		
	}
	public static int partition(int[] a, int start, int end) {
		int pivot = a[end];
		int i = start;
		for(int j=start;j<=end;j++) {
			if(a[j] < pivot) {
				//SWAP
				int temp = a[i];
				a[i] = a[j];
				a[j] = temp;
				i++;
			}
		}
		int temp = a[i];
		a[i] = a[end];
		a[end] = temp;
		return i;//i keeps track of where the partition should be
	}
}
