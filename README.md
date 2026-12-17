I should have probably commented these within the java files, but here is my explanation/understanding of this problem. 

The basis of this problem is that you have files or some storage of data and you need to sort it into disks. There is no obvious algorithm for optimizing the disks to ensure the least amount of remaining space. Of course, there is a brute force approach, trying every combination of files into the disks to see which solution will leave the least amount of free space. However, this of course is unreasonable for large data sets. 

1st solution: WorstFit.
This method first adds all the files to a list. It then runs through the entire list using a for each loop. Within the loop is a priority queue of disks. Of course, there is no disks initially. Thus, there are two scenarios. First, poll from the priority queue. If the disk polled is not null and is able to add the next file in the list, then simply add it. Otherwise, create a new disk with the file as the initially starting file within it. This method of WorstFit will process the files/data in the order it was added.

2nd solution: WorstFitDecreasing
This method is essentially the same as WorstFit but instead of processing the files in order of when they were added, all the files are added and then sorted into descending order. By doing so, we ensure that the largest files get sorted first and that we don't waste disks on smaller files at the beginning. While this solution is better than WorstFit, it only works if you know all of your files upfront.
