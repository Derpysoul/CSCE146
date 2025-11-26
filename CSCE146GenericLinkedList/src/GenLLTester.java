
public class GenLLTester {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GenLL<String> strLL = new GenLL<String>();
		//GenLL<int> iLL = new GenLL<int>(); //nope
		GenLL<Integer> iLL = new GenLL<Integer>();
		GenLL<Double> dLL = new GenLL<Double>();
		
		for(int i=0;i<5;i++) {
			strLL.add("i " +i);
			iLL.add(i);
			dLL.add((double)i);
		}
		strLL.print();
		iLL.print();
		dLL.print();
		
		GenLL<String>[] hashTable = new GenLL[5];
		for(int i=0;i<hashTable.length;i++)
			hashTable[i] = new GenLL<String>();
		
		hashTable[0].add("asf");
	}
}
