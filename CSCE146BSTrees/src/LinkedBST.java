/*
 * Written by Tommy Nguyen
 */
public class LinkedBST <T extends Comparable<T>>//compareTo - returns an int
{
	private class Node{
		T data;
		Node leftChild;
		Node rightChild;
		public Node(T aData) {
			data= aData;
			leftChild=rightChild=null;
		}
	}
	private Node root;//the "head" of the tree
	public LinkedBST()
	{
		root = null;
	}
	public void add(T aData)
	{
		if(root == null)
			root = new Node(aData);
		else
			add(root,aData);//calls recursive helper method
	}
	private Node add(Node aNode, T aData)//recursive helper method
	{
		if(aNode == null)//leaf
			aNode = new Node(aData);
		else if(aData.compareTo(aNode.data)<0)//Go left
			aNode.leftChild = add(aNode.leftChild, aData);
		else if(aData.compareTo(aNode.data)> 0)//Go right
			aNode.rightChild = add(aNode.rightChild,aData);
		return aNode;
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
			return search(aNode.rightChild,aData);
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
	public void printPostorder() {
		printPostorder(root);
	}
	private void printPostorder(Node aNode) {
		if(aNode == null)
			return;
		printPostorder(aNode.leftChild);//LEFT
		printPostorder(aNode.rightChild);//Right
		System.out.println(aNode.data);//PROCESS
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
		return aNode;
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

