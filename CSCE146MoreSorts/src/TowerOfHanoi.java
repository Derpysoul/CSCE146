
public class TowerOfHanoi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		recurToH(5,"A","B","C");
	}
	static int count = 0;
	public static void recurToH(int diskNum, String fromRod,
								String toRod, String otherRod) {
		if(diskNum ==1)//the last disk
		{
			System.out.println((++count) + "Move disk 1 from rod" +fromRod+ "to rod" + toRod);
			
			return;
		}
		recurToH(diskNum-1,fromRod,otherRod,toRod);
		System.out.println((++count)+ " Move disk" + diskNum+ " from rod" +fromRod+
							"to the "+ toRod);
		recurToH(diskNum-1,otherRod,toRod,fromRod);
	}

}
