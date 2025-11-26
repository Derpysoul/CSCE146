/*
 * Written by Tommy Nguyen
 */
public class GenLL <T>
{
	private class ListNode
	{
		T data;
		ListNode link;
		public ListNode(T aData, ListNode aLink) {
			data = aData;
			link = aLink;
		}
	}
	private ListNode head;//first element
	private ListNode current;//"current" node of interest
	private ListNode previous;//one node behind current
	private int size;
	public GenLL()
	{
		head = current = previous = null;
	}
	public void add(T aData)//add to end of the list
	{
		ListNode newNode = new ListNode(aData,null);
		if(head == null)//empty list
		{
			head = current = newNode;
			size = 1;
			return;
		}
		//Not empty list, so we need to find the end
		ListNode temp = head;
		while(temp.link!=null)
			temp = temp.link;
		temp.link = newNode;
		size++;
	}
	public void print()
	{
		for(ListNode temp = head; temp!=null;temp=temp.link)
			System.out.println(temp.data);
	}
	public void addAfterCurrent(T aData)
	{
		if(current == null)
			return;
		ListNode newNode = new ListNode(aData,current.link);
		current.link = newNode;
		size++;
		
	}
	public T getCurrent()
	{
		if(current == null)
			return null;
		return current.data;
	}
	public void setCurrent(T aData)
	{
		if(aData == null || current == null)
			return;
		current.data = aData;
	}
	public void gotoNext()
	{
		if(current == null)
			return;
		previous = current;
		current = current.link;
		
	}
	public void reset()
	{
		current = head;
		previous = null;
	}
	public boolean hasMore()
	{
		return current != null;
	}
	public void removeCurrent()
	{
		if(current == head)
		{
			head = head.link;
			current = head;
		}
		else
		{
			previous.link = current.link;
			current = current.link;
		}
		size--;
	}
	public T getAt(int index)
	{
		if( index <0 || index >= this.size)
			return null;
		ListNode temp = head;
		for(int i=0;i<index;i++)//sequitaily access
			temp = temp.link;
		return temp.data;
	}
	public void setAt(int index, T val) {
		if(index <0|| index > this.size || val==null)
			return;
		ListNode temp = head;
		for(int i=0;i<index;i++) {
			temp = temp.link;
		}
		temp.data = val;
	}
	public int getSize()
	{
		return this.size;
	}
}
