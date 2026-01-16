package mergeSort;

import java.util.ArrayList;
import java.util.List;

public class ListGenerator {
    public List<Integer> listGenerator(int length){
        List<Integer> numbers = new ArrayList<>();
        for(int i=0;i<length;i++){
            numbers.add((int)(Math.random()*100000));
        }
        return numbers;
    }
}
