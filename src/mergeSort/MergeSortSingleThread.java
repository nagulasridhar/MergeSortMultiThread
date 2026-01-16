package mergeSort;

import java.util.ArrayList;
import java.util.List;

public class MergeSortSingleThread {

    public List<Integer> mergeSort(List<Integer> arrayToSort){
        if(arrayToSort.size()<=1){
            return arrayToSort;
        }
        int mid = arrayToSort.size()/2;
        List<Integer> leftArray = new ArrayList<>();
        for(int i=0;i<mid;i++){
            leftArray.add(arrayToSort.get(i));
        }
        List<Integer> rightArray = new ArrayList<>();
        for(int j=mid;j<arrayToSort.size();j++){
            rightArray.add(arrayToSort.get(j));
        }
        List<Integer> leftSorted = mergeSort(leftArray);
        List<Integer> rightSorted = mergeSort(rightArray);
        return merge(leftSorted,rightSorted);
    }
    public List<Integer> merge(List<Integer> firstList,List<Integer> secondList){
        List<Integer> sortedArray = new ArrayList<>();
        int i=0, j=0;
        while(i < firstList.size() && j < secondList.size()){
            if(firstList.get(i) < secondList.get(j)){
                sortedArray.add(firstList.get(i));
                i++;
            }else{
                sortedArray.add(secondList.get(j));
                j++;
            }
        }
        while (i < firstList.size()){
            sortedArray.add(firstList.get(i));
            i++;
        }
        while (j < secondList.size()){
            sortedArray.add(secondList.get(j));
            j++;
        }
        return sortedArray;
    }
}
