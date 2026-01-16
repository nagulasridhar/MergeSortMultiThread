package mergeSort;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MergeSorterMultiThread implements Callable<List<Integer>> {
    private List<Integer> arrayToSort;
    private ExecutorService executorService;

    public MergeSorterMultiThread(List<Integer> arrayToSort,ExecutorService executorService
    ) {
        this.arrayToSort = arrayToSort;
        this.executorService = executorService;
    }

    @Override
    public List<Integer> call() throws Exception {
        if(arrayToSort.size()<=1){
            return arrayToSort;
        }
        //diving array to two parts to sort
        int mid = arrayToSort.size()/2;
        List<Integer> leftArray = new ArrayList<>();
        List<Integer> rightArray = new ArrayList<>();
        for(int i=0;i<mid;i++){
            leftArray.add(arrayToSort.get(i));
        }
        for(int i=mid;i<arrayToSort.size();i++){
            rightArray.add(arrayToSort.get(i));
        }
        //Sort left array and right array in two different threads
        MergeSorterMultiThread leftmergSort = new MergeSorterMultiThread(leftArray,executorService); //task 1
        MergeSorterMultiThread rightMergeSort = new MergeSorterMultiThread(rightArray,executorService); //task 2

        //ExecutorService executorService = Executors.newCachedThreadPool();

        Future<List<Integer>> futureleftSortedArray = executorService.submit(leftmergSort);
        Future<List<Integer>> futureRightSortedArray = executorService.submit(rightMergeSort);

        List<Integer> leftSortedArray = futureleftSortedArray.get(); //blockers
        List<Integer> rightSortedArray = futureRightSortedArray.get();

        List<Integer> sortedArray = new ArrayList<>();
        int i=0,j=0;
        while(i < leftSortedArray.size() && j < rightSortedArray.size()){
            if(leftSortedArray.get(i) < rightSortedArray.get(j)){
                sortedArray.add(leftSortedArray.get(i));
                i++;
            }else{
                sortedArray.add(rightSortedArray.get(j));
                j++;
            }
        }
        while (i < leftSortedArray.size()){
            sortedArray.add(leftSortedArray.get(i));
            i++;
        }
        while (j < rightSortedArray.size()){
            sortedArray.add(rightSortedArray.get(j));
            j++;
        }

        return sortedArray;
    }
}
