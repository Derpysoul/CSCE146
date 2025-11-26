import java.util.*;
public class QueueTester {
	public static void main(String[] args) {
		QueueTester tester = new QueueTester();
		
		QueueI<Integer> qI = new ArrayQueue<Integer>();
		//QueueI<Integer> qI = new LLQueue<Integer>();
		for(int i=0; i<10;i++)
			qI.enqueue(i);;
		for(int i=0;i<10;i++)
			System.out.println(qI.dequeue());
		
		Queue<Integer> qI2;//java's queue interface
		//interfaces can't be construct
		//Java's linkedlist is doubled linked list
		qI2 = new LinkedList<Integer>();
	}
}
