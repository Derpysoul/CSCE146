/*
 * Written by Tommy Nguyen
 */
public class MinHeap <T extends Comparable<T>> {
	private T[] heap;
	private int size;//also the first null reference in breath order (left to right) or lastIndex
	public static final int DEF_SIZE= 128;//64,32,256,512,1024
	public MinHeap()
	{
		init(DEF_SIZE);
	}
	public MinHeap(int size)
	{
		init(size);
	}
	private void init(int size)
	{
		if(size <= 1)
			heap = (T[])(new Comparable[DEF_SIZE]);
		else
			heap = (T[])(new Comparable[size]);
		this.size = 0;
	}
	public void add(T aData)
	{
		//size is use to place the new data in the heap
		if(size >= heap.length)
			return;
		heap[size] = aData;//Add at the leaf
		this.bubbleUp();
		size++;
	}
	private void bubbleUp()
	{
		int currIndex = this.size;
		while(currIndex >0 && 
				heap[parentIndex(currIndex)].compareTo(heap[currIndex])>0)
		{
			//SWAP
			T temp = heap[parentIndex(currIndex)];
			heap[parentIndex(currIndex)] = heap[currIndex];
			heap[currIndex] = temp;
			currIndex = parentIndex(currIndex);
		}
	}
	private int parentIndex(int index) {
		return(index-1)/2;
	}
	private int l(int index) {
		return (index*2 +1);
	}
	private int r(int index) {
		return (index * 2 +2);
	}
	public T remove()
	{
		if(size <= 0)//empty tree
			return null;
		T ret = heap[0];//Temp store the root
		heap[0] = heap[size-1]; //last element value is store at the root
		heap[size-1] = null;//remove the last element
		size--;
		this.bubbleDown();
		return ret;
	}
	private void bubbleDown() {
		int currIndex = 0;
		while(l(currIndex) < size)//Yes a left child exists if true
		{
			int small = l(currIndex);//Assume the left is larger
			if(r(currIndex) <size &&
					heap[l(currIndex)].compareTo(heap[r(currIndex)])>0)//checks if right is actually larger than left
				small = r(currIndex);
			if(heap[currIndex].compareTo(heap[small])>0)
			{
				//SWAP
				T temp = heap[currIndex];
				heap[currIndex] = heap[small];
				heap[small] = temp;
			}
			else 
				break;
			currIndex = small;
		}
	}
	public void print() {
		for(int i = 0; heap[i]!=null && i<heap.length;i++) {
			if(i != 0) {
			System.out.print(heap[i] + " Parent: ");
			System.out.println(heap[(i-1)/2]);
			}
			else
				System.out.println(heap[i]);				
		}
	}
}
