import java.util.Arrays;

public class Experiment {

    private Sorter sorter = new Sorter();
    private Searcher searcher = new Searcher();

    public long measureSortTime(int[] arr, String type) {
        int[] temp = Arrays.copyOf(arr, arr.length);

        long startTime = System.nanoTime();

        if (type.equals("basic")) {
            sorter.basicSort(temp);
        } else {
            sorter.advancedSort(temp);
        }

        long endTime = System.nanoTime();

        return endTime - startTime;
    }

    public long measureSearchTime(int[] arr, int target) {
        int[] temp = Arrays.copyOf(arr, arr.length);

        sorter.advancedSort(temp);

        long startTime = System.nanoTime();

        searcher.search(temp, target);

        long endTime = System.nanoTime();

        return endTime - startTime;
    }

    public void runAllExperiments() {

        int[] sizes = {10, 100, 5000};

        for (int size : sizes) {

            System.out.println("Array size: " + size);

            int[] randomArr = sorter.generateRandomArray(size);

            int[] sortedArr = Arrays.copyOf(randomArr, randomArr.length);
            Arrays.sort(sortedArr);

            long basicRandom = measureSortTime(randomArr, "basic");
            long advancedRandom = measureSortTime(randomArr, "advanced");
            long searchRandom = measureSearchTime(randomArr, randomArr[0]);

            System.out.println("Random array:");
            System.out.println("Bubble sort: " + basicRandom + " ns");
            System.out.println("Quick sort: " + advancedRandom + " ns");
            System.out.println("Binary search: " + searchRandom + " ns");

            long basicSorted = measureSortTime(sortedArr, "basic");
            long advancedSorted = measureSortTime(sortedArr, "advanced");
            long searchSorted = measureSearchTime(sortedArr, sortedArr[0]);

            System.out.println("\nSorted array:");
            System.out.println("Bubble sort: " + basicSorted + " ns");
            System.out.println("Quick sort: " + advancedSorted + " ns");
            System.out.println("Binary search: " + searchSorted + " ns");

            System.out.println("\n--------------------------\n");
        }
    }
}