import java.util.*;
import java.io.*;

public class WorstFitDecreasing {
    public static void main(String[] args) {
        WorstFitDecreasing temp = new WorstFitDecreasing("input20.txt");
}
    
    private List<Integer> fileSizes;
    private String fileName;
    
    public WorstFitDecreasing(String fileName) {
    	this.fileName = fileName;
    	this.fileSizes = new ArrayList<>();
    	
    	try {
			Scanner fileReader = new Scanner(new File(fileName));
			while(fileReader.hasNextInt()) {
				fileSizes.add(fileReader.nextInt());
			}
			fileReader.close();
			Collections.sort(fileSizes, Comparator.reverseOrder());
			getWorstFitDecreasing();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
    private void getWorstFitDecreasing() {
    	PriorityQueue<Disk> pq = new PriorityQueue<>();
    	for (int fileSize : fileSizes) {
            Disk bestFit = pq.peek();
            if (bestFit != null && bestFit.addFile(fileSize)) {
                pq.remove(bestFit);
                pq.add(bestFit);
            } 
            else {
                Disk newDisk = new Disk();
                newDisk.addFile(fileSize);
                pq.add(newDisk);
            }
        }
    	
    	double totalSize = 0;
    	for(int x = 0;x<fileSizes.size(); x++)
    	{
    		totalSize += fileSizes.get(x);
    	}
    	totalSize /= 1000000;
    	
    	 System.out.println("Total size = " + totalSize + " GB");
    	 System.out.println("Disks req'd = " + pq.size());
    	 if (fileSizes.size() < 100) {
             PriorityQueue<Disk> temp = new PriorityQueue<>(pq);
             while(!(temp.isEmpty())) {
            	 Disk tempDisk = temp.poll();
            	 System.out.println(tempDisk.getSpaceLeft() + "  " + tempDisk.toString());
             }
         }
    }
}
