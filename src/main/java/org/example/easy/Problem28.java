package org.example.easy;

/*
28. Найдите индекс первого вхождения в строке.
Даны две строки needle и haystack. Верните индекс первого вхождения строки needle в haystack, или,
 -1 если needle строка не является частью haystack.

Пример 1:

Входные данные: haystack = "sadbutsad", needle = "sad"
 Выходные данные: 0
 Пояснение: "sad" встречается по индексам 0 и 6.
Первое вхождение находится по индексу 0, поэтому мы возвращаем 0.
Пример 2:

Входные данные: haystack = "leetcode", needle = "leeto"
 Выходные данные: -1
 Пояснение: "leeto" не встречается в "leetcode", поэтому возвращаем -1.
 */
public class Problem28 {
    public static void main(String[] args) {
        System.out.println(strStr1("привет", "вет"));
        System.out.println(strStr2("привет", "вет"));
    }

    public static int strStr1(String haystack, String needle) {
        return haystack.indexOf(needle);
    }

    public static int strStr2(String haystack, String needle) {
        int h = haystack.length();
        int n = needle.length();

        for (int i = 0; i <= h - n; i++) {
            int j;
            for (j = 0; j < n; j++) {
                if (haystack.charAt(i + j) != needle.charAt(j)) {
                    break;
                }
            }

            if (j == n) {
                return i;
            }
        }
        return -1;
    }
}
