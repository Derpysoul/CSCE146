
public interface QueueI <T>{
	public void enqueue(T aData);//adds to end
	public T dequeue();//removes head
	public T peek();//observes the first element but does not remove
	public void print();
}
