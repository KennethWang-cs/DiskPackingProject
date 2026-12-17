import java.util.*;

public class Disk implements Comparable<Disk>{
	private List<Integer> files;
	private final int CAPACITY = 1000000;
	private int spaceLeft;
	
	
	public Disk() {
		this.files = new ArrayList<>();
		this.spaceLeft = CAPACITY;
	}
	
	public boolean addFile(int fileSize) {
		if(fileSize <= spaceLeft)
		{
			files.add(fileSize);
			spaceLeft -= fileSize;
			return true;
		}
		return false;  //So I can use the and compare in WorstFit
	}
	@Override
	public int compareTo(Disk o) {
		// TODO Auto-generated method stub
		return Integer.compare(o.getSpaceLeft(), this.spaceLeft);
	}
	
	public int getSpaceLeft() {
		return spaceLeft;
	}
	
	public String toString() {
		String temp = "";
		for(int i = 0;i<files.size();i++)
		{
			temp+= files.get(i) + " ";
		}
		return temp;
	}
	
}
