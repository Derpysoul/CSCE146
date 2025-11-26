
public class HeapTester {

	public static void main(String[] args) {
		MaxHeap m;
		
		MinHeap<Integer> iMin = new MinHeap<Integer>();
		//Heap Sort
//		int[] a= {8,7,6,4,3,21,66,33,2};
//		for(int i=0;i<a.length;i++)
//			iMin.add(a[i]);
//		int[] sorted = new int[a.length];
//		for(int i = 0;i<a.length;i++) {
//			sorted[i] = iMin.remove();
//			System.out.println(sorted[i]);
//		}
		
		//question 6
//		iMin.add(5);
//		iMin.add(2);
//		iMin.add(3);
//		iMin.add(1);
//		iMin.add(7);
//		iMin.add(8);
//		iMin.add(9);
//		
//		iMin.remove();
//		iMin.remove();
//		iMin.remove();
//
//		iMin.add(4);
//		iMin.add(12);
//		iMin.add(16);
//		
//		iMin.remove();
//		iMin.remove();
		
		iMin.add(10);
		iMin.add(5);
		iMin.add(3);
		iMin.add(12);
		iMin.add(7);
		iMin.add(16);
		iMin.add(9);
		
		iMin.remove();
		iMin.remove();
		iMin.remove();

		iMin.add(6);
		iMin.add(1);
		iMin.add(8);
		
		iMin.remove();
		iMin.remove();
		
		iMin.print();
		
	}
}
