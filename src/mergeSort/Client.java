package mergeSort;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ListGenerator lg = new ListGenerator();
        List<Integer> numbers = lg.listGenerator(1_000_000);

        // Cloning  lists so both algorithms get SAME data
        List<Integer> singleThreadInput = new ArrayList<>(numbers);
        List<Integer> multiThreadInput  = new ArrayList<>(numbers);

        //ExecutorService executorService = Executors.newCachedThreadPool(); will create lot of Thread and cause performace issues
        ExecutorService executorService =
                Executors.newFixedThreadPool(
                        Runtime.getRuntime().availableProcessors()
                );

        long startMulti = System.nanoTime();
        MergeSorterMultiThread mergeSorter = new MergeSorterMultiThread(multiThreadInput,executorService);
        Future<List<Integer>> futuresortedList = executorService.submit(mergeSorter);
        List<Integer> multiThreadResult = futuresortedList.get();
        long endMulti = System.nanoTime();


        long startSingle = System.nanoTime();
        MergeSortSingleThread nomalMerge = new MergeSortSingleThread();
        List<Integer> singleThreadSort = nomalMerge.mergeSort(singleThreadInput);
        long endSingle = System.nanoTime();

        // -------- RESULTS --------
        System.out.println("Multi-thread time  : "
                + (endMulti - startMulti) / 1_000_000 + " ms");

        System.out.println("Single-thread time: "
                + (endSingle - startSingle) / 1_000_000 + " ms");
        System.out.println("Both Results equal ? "
                + multiThreadResult.equals(singleThreadSort));

    }

}
