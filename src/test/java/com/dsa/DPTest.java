package com.dsa;

import com.dsa.dp.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DPTest {

    @Test void climbingStairs() {
        ClimbingStairs cs = new ClimbingStairs();
        assertEquals(1, cs.climbStairs(1));
        assertEquals(2, cs.climbStairs(2));
        assertEquals(3, cs.climbStairs(3));
        assertEquals(8, cs.climbStairs(5));
    }

    @Test void coinChange() {
        CoinChange cc = new CoinChange();
        assertEquals(3, cc.coinChange(new int[]{1,2,5}, 11));
        assertEquals(-1, cc.coinChange(new int[]{2}, 3));
        assertEquals(0, cc.coinChange(new int[]{1}, 0));
    }

    @Test void lcs() {
        LongestCommonSubsequence lcs = new LongestCommonSubsequence();
        assertEquals(3, lcs.lcs("abcde", "ace"));
        assertEquals(3, lcs.lcs("abc", "abc"));
        assertEquals(0, lcs.lcs("abc", "def"));
    }

    @Test void houseRobber() {
        HouseRobber hr = new HouseRobber();
        assertEquals(4, hr.rob(new int[]{1,2,3,1}));
        assertEquals(12, hr.rob(new int[]{2,7,9,3,1}));
    }

    @Test void knapsack() {
        KnapsackProblem kp = new KnapsackProblem();
        assertEquals(220, kp.knapsack1D(new int[]{1,3,4,5}, new int[]{1,4,5,7}, 7));
    }
}

// Updated: 2023-08-18

// Updated: 2023-08-24

// Updated: 2023-10-25

// Updated: 2023-11-01

// Updated: 2023-11-05

// Updated: 2023-12-19

// Updated: 2024-01-29

// Updated: 2024-04-06

// Updated: 2024-04-23

// Updated: 2024-05-24

// Updated: 2024-07-09

// Updated: 2024-08-01

// Updated: 2024-09-30

// Updated: 2024-10-11

// Updated: 2024-11-25

// Updated: 2024-11-29

// Updated: 2024-12-11

// Updated: 2025-02-21

// Updated: 2025-03-18

// Updated: 2025-04-06

// Updated: 2025-04-10

// Updated: 2025-05-26

// Updated: 2025-06-22

// Updated: 2025-07-05

// Updated: 2025-07-08

// Updated: 2025-08-12

// Updated: 2025-09-03

// Updated: 2025-12-26
