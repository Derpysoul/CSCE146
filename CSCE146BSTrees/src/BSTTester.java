
public class BSTTester {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedBST<Integer> iBST = new LinkedBST<Integer>();
		LinkedBST<String>strBST = new LinkedBST<String>();
		doubleBST dBST = new doubleBST();
		//LinkedBST<AComparableClass> accBST;
//		dBST.add(8);
//		dBST.add(2);
//		dBST.add(12);
//		dBST.add(1);
//		dBST.add(4);
//		dBST.add(10);
//		dBST.add(16);
//		System.out.println(dBST.findSum());
	
		iBST.add(8);
		iBST.add(2);
		iBST.add(1);
		iBST.add(4);
		iBST.add(12);
		iBST.add(10);
		iBST.add(16);
		iBST.printPostorder();
	}

}
