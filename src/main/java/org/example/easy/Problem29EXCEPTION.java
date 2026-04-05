package org.example.easy;

/*
29. Разделите два целых числа
Даны два целых числа dividend и divisor. Разделите эти два числа без использования умножения, деления и оператора взятия остатка от деления.

При делении целых чисел дробная часть должна быть усечена до нуля. Например,
 дробная часть 8.345будет усечена до 8, а -2.7335дробная часть — до -2.

Верните частное после деления dividend на divisor.

Примечание: Предположим, что мы имеем дело со средой, которая может хранить только целые числа в диапазоне 32-битных знаковых целых чисел:
В этой задаче, если частное строго больше, то вернуть, а если частное строго меньше, то вернуть.[−231, 231 − 1] 231 - 1231 - 1 -231-231

Пример 1:
Входные данные: делимое = 10, делитель = 3.
Выходные данные: 3.
Объяснение: 10/3 = 3,33333, которое округляется до 3.

Пример 2:
Входные данные: делимое = 7, делитель = -3.
Выходные данные: -2
Пояснение: 7/-3 = -2,33333, что в усеченном виде дает -2.


https://leetcode.com/problems/divide-two-integers/
ТЕСТЫ НЕ ПРОШЛИ
 */
public class Problem29EXCEPTION {
    public static void main(String[] args) {
        System.out.println(divide(2147483647, -1));
    }

    public static int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        int result = 0;
        boolean isNegative = (dividend < 0) ^ (divisor < 0);

        long longDividend = Math.abs((long) dividend);
        long longDivisor = Math.abs((long) divisor);

        while(longDividend >= longDivisor) {
            longDividend = longDividend - longDivisor;
            result++;
        }

        return isNegative ? -result : result;
    }
}
