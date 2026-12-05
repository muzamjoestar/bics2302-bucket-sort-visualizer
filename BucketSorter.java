package com.mycompany.bucketsortvisualizer;

import java.util.List;

public class BucketSorter {

    /**
     * Sorts every individual bucket using Insertion Sort and records
     * step-by-step snapshots of comparisons, shifts, and placements.
     *
     * @param currentArray The main array state (passed from Scatter phase)
     * @param buckets      The 2D list of buckets populated by Scatter phase
     * @param steps        The shared list of Step snapshots for visualization
     */
    public static void sortAllBuckets(double[] currentArray, List<List<Double>> buckets, List<Step> steps) {
        for (int b = 0; b < buckets.size(); b++) {
            List<Double> bucket = buckets.get(b);

            // Empty or single-element buckets are already sorted
            if (bucket.size() <= 1) {
                steps.add(new Step(
                    "SORT_BUCKET",
                    String.format("Bucket %d has %d element(s) — already sorted.", b, bucket.size()),
                    currentArray,
                    buckets,
                    -1,
                    b
                ));
                continue;
            }

            // Announce start of sorting for this bucket
            steps.add(new Step(
                "SORT_BUCKET",
                String.format("Starting Insertion Sort inside Bucket %d...", b),
                currentArray,
                buckets,
                -1,
                b
            ));

            // Step-by-step Insertion Sort within Bucket b
            for (int i = 1; i < bucket.size(); i++) {
                double key = bucket.get(i);
                int j = i - 1;

                // Snapshot 1: Pick the key element to insert
                steps.add(new Step(
                    "SORT_BUCKET",
                    String.format("Bucket %d: Selected key %.2f at index %d to insert into sorted portion.", b, key, i),
                    currentArray,
                    buckets,
                    -1,
                    b
                ));

                // Compare and shift larger elements to the right
                while (j >= 0 && bucket.get(j) > key) {
                    double comparedVal = bucket.get(j);
                    bucket.set(j + 1, comparedVal);

                    // Snapshot 2: Record comparison and right-shift
                    steps.add(new Step(
                        "SORT_BUCKET",
                        String.format("Bucket %d: %.2f > %.2f — shifted %.2f right to index %d.", b, comparedVal, key, comparedVal, j + 1),
                        currentArray,
                        buckets,
                        -1,
                        b
                    ));
                    j--;
                }

                // Place the key in its sorted position
                bucket.set(j + 1, key);

                // Snapshot 3: Record final placement of the key
                steps.add(new Step(
                    "SORT_BUCKET",
                    String.format("Bucket %d: Placed key %.2f at index %d.", b, key, j + 1),
                    currentArray,
                    buckets,
                    -1,
                    b
                ));
            }

            // Confirm this bucket is completely sorted before moving to the next
            steps.add(new Step(
                "SORT_BUCKET",
                String.format("Bucket %d is now completely sorted: %s", b, bucket.toString()),
                currentArray,
                buckets,
                -1,
                b
            ));
        }

        // Final verification snapshot before Zhafran's Gather Phase starts
        steps.add(new Step(
            "SORT_BUCKET_COMPLETE",
            "All individual buckets are sorted and ready for the Gather Phase.",
            currentArray,
            buckets,
            -1,
            -1
        ));
    }
}