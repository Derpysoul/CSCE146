/*
 * Written by Tommy Nguyen
 */
public class AVLTree <T extends Comparable<T>>//compareTo - returns an int
{
	private class Node{
		T data;
		Node leftChild;
		Node rightChild;
		int height;
		public Node(T aData) {
			data= aData;
			leftChild=rightChild=null;
		}
	}
	private Node root;//the "head" of the tree
	public AVLTree()
	{
		root = null;
	}
	private void fixHeight(Node aN) {
		//TODO come back here
		aN.height = 1+Math.max(getHeight(aN.leftChild), getHeight(aN.rightChild));
	}
	private int getHeight(Node aN) {
		if(aN==null)
			return -1;
		else
			return aN.height;
	}
	private int getBalance(Node aN) {
		if(aN == null)
			return 0;
		else 
			return getHeight(aN.rightChild) - getHeight(aN.leftChild);
	}
	/*
	 * 					y								x
	 * 				   / \							   / \
	 * 				  x   b							  a   y
	 * 				 / \							 	 / \
	 *  			a   z								z   b
	 */ 
	private Node rotateRight(Node y) 
	{
		Node x = y.leftChild;
		Node z = x.rightChild;
		x.rightChild = y;
		y.leftChild = z;
		fixHeight(y);
		fixHeight(x);
		return x;
	}
	private Node rotateLeft(Node y) {
		Node x = y.rightChild;
		Node z = x.leftChild;
		x.leftChild = y;
		y.rightChild = z;
		fixHeight(y);
		fixHeight(x);
		return x;
	}
	private Node rebalance(Node aNode)
	{
		fixHeight(aNode);
		int balance = getBalance(aNode);
		if(balance > 1)//R
		{
			if(getHeight(aNode.rightChild.rightChild)>
						getHeight(aNode.rightChild.leftChild))
			{
				//RR
				aNode = rotateLeft(aNode);
			}
			else
			{
				//RL
				aNode.rightChild = rotateRight(aNode.rightChild);
				aNode = rotateLeft(aNode);
			}
		}
		else if(balance < -1)
		{
			if(getHeight(aNode.leftChild.leftChild)>
					getHeight(aNode.leftChild.rightChild))
			{
				//LL
				aNode = rotateRight(aNode);
			}
			else
			{
				//LR
				aNode.leftChild = rotateLeft(aNode.leftChild);
				aNode = rotateRight(aNode);
			}
		}
		return aNode;
	}
	public void add(T aData)
	{
		if(root == null)
			root = new Node(aData);
		else
			root = add(root,aData);//calls recursive helper method
	}
	private Node add(Node aNode, T aData)//recursive helper method
	{
		if(aNode == null)//leaf
			aNode = new Node(aData);
		else if(aData.compareTo(aNode.data)<0)//Go left
			aNode.leftChild = add(aNode.leftChild, aData);
		else if(aData.compareTo(aNode.data)> 0)//Go right
			aNode.rightChild = add(aNode.rightChild,aData);
		return rebalance(aNode);
	}
	public boolean search(T aData) {
		return search(root,aData);
	}
	private boolean search(Node aNode, T aData) //aData is the data we are searching for
	{
		if(aNode == null)
			return false;
		else if(aData.compareTo(aNode.data)<0)//GO LEFT
			return search(aNode.leftChild,aData);
		else if(aData.compareTo(aNode.data)>0)//GO RIGHT
			return search(aNode.leftChild,aData);
		else
			return true;
	}
	public void printPreorder() {
		printPreorder(root);
	}
	private void printPreorder(Node aNode) {
		if(aNode == null)
			return;
		System.out.println(aNode.data);//PROCESS
		printPreorder(aNode.leftChild);//LEFT
		printPreorder(aNode.rightChild);//Right
	}
	public void printInorder() {//it is sorted
		printInorder(root);
	}
	private void printInorder(Node aNode) {
		if(aNode == null)
			return;
		printInorder(aNode.leftChild);//LEFT
		System.out.println(aNode.data);//PROCESS
		printInorder(aNode.rightChild);//Right
	}
	public void remove(T aData)
	{
		root = remove(root, aData);
	}
	private Node remove(Node aNode,T aData)
	{
		//Search
		if(aNode == null)//we didn't find it
			return null;
		else if(aData.compareTo(aNode.data)<0)//GO LEFT
			aNode.leftChild = remove(aNode.leftChild,aData);
		else if(aData.compareTo(aNode.data)>0)//GO RIGHT
			aNode.rightChild = remove(aNode.rightChild,aData);
		else //WE FOUND IT
		{
			//Case 0 and 1/2 of 1
			if(aNode.rightChild==null)
				return aNode.leftChild;
			else if(aNode.leftChild == null)//the other half of Case 1
				return aNode.rightChild;
			//If we reached here then we have 2 children
			Node temp = findMinTree(aNode.rightChild);
			aNode.data = temp.data;
			//Removes the duplicate
			aNode.rightChild = remove(aNode.rightChild,temp.data);
		}
		return rebalance(aNode);
	}
	private Node findMinTree(Node aNode)
	{
		if(aNode ==null)
			return null;
		else if(aNode.leftChild == null)
			return aNode;
		else return findMinTree(aNode.leftChild);
	}
}

