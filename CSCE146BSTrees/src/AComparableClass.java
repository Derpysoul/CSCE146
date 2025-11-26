
public class AComparableClass implements Comparable<ProgramInt>//Comparable<AComparableClass>
{
	private double value;

	@Override
	public int compareTo(ProgramInt o) {
		if(o == null)
			return 1;
		else if(this.value > o.getValue())
			return 1;
		else if(this.value < o.getValue())
			return -1;
		else
			return 0;
		//return (int)(this.value - o.getValue());
	}
	public double getValue()
	{
		return this.value;
	}
	
}
