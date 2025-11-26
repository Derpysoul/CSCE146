/*
 * Written by Tommy Nguyen
 */

import java.util.*;
public class AdjMatrixGraph {
	private double[][] adjMatrix;
	public static final int DEF_VERT_COUNT = 10;
	private LinkedList<Integer> markedList;
	private Queue<Integer> vQ;
	
	public AdjMatrixGraph()
	{
		init(DEF_VERT_COUNT);
	}
	public AdjMatrixGraph(int size)
	{
		init(size);
	}
	private void init(int size)
	{
		if(size <= 0)
			adjMatrix = new double[DEF_VERT_COUNT][DEF_VERT_COUNT];
		else 
			adjMatrix = new double[size][size];
		for(int i=0;i<adjMatrix.length;i++)
			for(int j=0;j<adjMatrix[i].length;j++)
				adjMatrix[i][j] = 0.0;
		markedList = new LinkedList<Integer>();
		vQ = new LinkedList<Integer>();
	}
	public void addEdge(int fromVert, int toVert, double weight)
	{
		if(!isValid(fromVert) || !isValid(toVert))
			return;
		adjMatrix[fromVert][toVert] = weight;
	}
	private boolean isValid(int index) {
		return index >= 0 && index < adjMatrix.length;
	}
	public void print()
	{
		for(int i=0;i<adjMatrix.length;i++)
		{
			for(int j=0;j<adjMatrix.length;j++)
			{
				System.out.print(adjMatrix[i][j]+" | ");
			}
			System.out.println();
		}
	}
	public void printDFS()
	{
		markedList.clear();//empty the list
		printDFS(0);
	}
	private void printDFS(int index) 
	{
		System.out.println(index);
		markedList.add(index);
		for(int i=0;i<adjMatrix.length;i++)
			if(adjMatrix[index][i] != 0.0 && !markedList.contains(i))//checks if path exist, then checks if the next vertice has been visited
				printDFS(i);
	}
	public void printBFS()
	{
		markedList.clear();
		vQ.clear();
		markedList.add(0);
		System.out.println(0);
		while(!vQ.isEmpty())
		{
			int currI = vQ.remove();
			markedList.add(currI);
			for(int i=0;i<adjMatrix.length;i++)
			{
				if(!markedList.contains(i) &&
							!vQ.contains(i) &&
							adjMatrix[currI][i] != 0.0)
				{
					System.out.println(i);
					vQ.add(i);
				}
			}
		}
	}
}
