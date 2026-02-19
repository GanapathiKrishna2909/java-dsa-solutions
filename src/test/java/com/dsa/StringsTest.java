package com.dsa;

import com.dsa.strings.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringsTest {

    @Test void longestSubstring() {
        LongestSubstring ls = new LongestSubstring();
        assertEquals(3, ls.lengthOfLongestSubstring("abcabcbb"));
        assertEquals(1, ls.lengthOfLongestSubstring("bbbbb"));
        assertEquals(3, ls.lengthOfLongestSubstring("pwwkew"));
        assertEquals(0, ls.lengthOfLongestSubstring(""));
    }

    @Test void validParentheses() {
        ValidParentheses vp = new ValidParentheses();
        assertTrue(vp.isValid("()"));
        assertTrue(vp.isValid("()[]{}"));
        assertFalse(vp.isValid("(]"));
        assertFalse(vp.isValid("([)]"));
        assertTrue(vp.isValid("{[]}"));
    }

    @Test void groupAnagrams() {
        GroupAnagrams ga = new GroupAnagrams();
        var result = ga.groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"});
        assertEquals(3, result.size());
    }

    @Test void palindromicSubstring() {
        PalindromicSubstring ps = new PalindromicSubstring();
        String r1 = ps.longestPalindrome("babad");
        assertTrue(r1.equals("bab") || r1.equals("aba"));
        assertEquals("bb", ps.longestPalindrome("cbbd"));
        assertEquals(3, ps.countSubstrings("abc"));
        assertEquals(6, ps.countSubstrings("aaa"));
    }
}

// Updated: 2023-08-04

// Updated: 2023-08-17

// Updated: 2023-12-15

// Updated: 2024-01-23

// Updated: 2024-01-28

// Updated: 2024-02-26

// Updated: 2024-03-01

// Updated: 2024-05-01

// Updated: 2024-05-01

// Updated: 2024-05-22

// Updated: 2024-07-04

// Updated: 2024-07-11

// Updated: 2024-07-26

// Updated: 2024-07-30

// Updated: 2024-08-31

// Updated: 2024-09-10

// Updated: 2024-10-01

// Updated: 2024-10-18

// Updated: 2024-10-18

// Updated: 2024-11-12

// Updated: 2024-11-19

// Updated: 2024-12-30

// Updated: 2025-01-03

// Updated: 2025-01-13

// Updated: 2025-01-17

// Updated: 2025-03-12

// Updated: 2025-04-24

// Updated: 2025-07-22

// Updated: 2025-08-21

// Updated: 2025-10-29

// Updated: 2025-11-13

// Updated: 2025-12-09

// Updated: 2025-12-25

// Updated: 2026-01-22

// Updated: 2026-02-07

// Updated: 2026-02-13

// Updated: 2026-02-18

// Updated: 2026-02-19
