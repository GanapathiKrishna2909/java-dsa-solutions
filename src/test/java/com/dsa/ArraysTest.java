package com.dsa;

import com.dsa.arrays.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class ArraysTest {

    @Test void twoSumHashMap() {
        TwoSum ts = new TwoSum();
        assertArrayEquals(new int[]{0,1}, ts.twoSum(new int[]{2,7,11,15}, 9));
        assertArrayEquals(new int[]{1,2}, ts.twoSum(new int[]{3,2,4}, 6));
    }

    @Test void maxSubarrayKadane() {
        MaxSubarraySum ms = new MaxSubarraySum();
        assertEquals(6, ms.maxSubarray(new int[]{-2,1,-3,4,-1,2,1,-5,4}));
        assertEquals(1, ms.maxSubarray(new int[]{1}));
        assertEquals(23, ms.maxSubarray(new int[]{5,4,-1,7,8}));
    }

    @Test void mergeIntervals() {
        MergeIntervals mi = new MergeIntervals();
        int[][] result = mi.merge(new int[][]{{1,3},{2,6},{8,10},{15,18}});
        assertEquals(3, result.length);
        assertArrayEquals(new int[]{1,6}, result[0]);
    }

    @Test void productExceptSelf() {
        ProductExceptSelf p = new ProductExceptSelf();
        assertArrayEquals(new int[]{24,12,8,6}, p.productExceptSelf(new int[]{1,2,3,4}));
        assertArrayEquals(new int[]{0,0,9,0,0}, p.productExceptSelf(new int[]{-1,1,0,-3,3}));
    }

    @Test void threeSum() {
        ThreeSum ts = new ThreeSum();
        var result = ts.threeSum(new int[]{-1,0,1,2,-1,-4});
        assertEquals(2, result.size());
    }
}

// Updated: 2023-07-18

// Updated: 2023-12-19

// Updated: 2024-01-19

// Updated: 2024-02-10

// Updated: 2024-03-01

// Updated: 2024-03-12

// Updated: 2024-05-25

// Updated: 2024-06-29

// Updated: 2024-07-10

// Updated: 2024-07-29

// Updated: 2024-10-17

// Updated: 2024-11-01

// Updated: 2024-11-22

// Updated: 2024-12-14

// Updated: 2025-01-10

// Updated: 2025-02-10

// Updated: 2025-02-14

// Updated: 2025-03-26

// Updated: 2025-09-18

// Updated: 2025-09-19

// Updated: 2025-12-19

// Updated: 2026-01-03

// Updated: 2026-02-08
