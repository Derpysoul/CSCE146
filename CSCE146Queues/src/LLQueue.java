/*
 * Written by Tommy Nguyen
 */
public class LLQueue<T> implements QueueI<T> {
	private class ListNode
	{
		T data;
		ListNode link;
		public ListNode(T aData, ListNode aLink)
		{
			data = aData;
			link = aLink;
		}
	}
	private ListNode head;//first element
	private ListNode tail;//last element
	public LLQueue()
	{
		head = tail = null;
	}
	public void enqueue(T aData)
	{
		ListNode newNode = new ListNode(aData,null);
		if(head == null)//when empty
		{
			head = tail = newNode;
			return;
		}
		tail.link=newNode;
		tail = tail.link;
	}
	public T dequeue()
	{
		if(head == null)
			return null;
		T ret = head.data;
		head = head.link;//moves head to next node
		return ret;
	}
	public T peek()
	{
		if(head ==null)
			return null;
		return head.data;
	}
	public void print()
	{
		for(ListNode temp = head; temp!=null;temp=temp.link)
			//starts at head     
			System.out.println(temp.data);
	}
}
