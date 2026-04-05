package org.example.easy;

import java.math.BigInteger;
import java.util.Arrays;

/*
66. Плюс один
Вам дано большое целое число, представленное в виде целочисленного массива digits,
 где каждая цифра digits[i]— это цифра этого числа. Цифры упорядочены от старшей к младшей слева направо.
  Большое целое число не содержит никаких старших цифр.ith0
Увеличьте большое целое число на единицу и верните полученный массив цифр.

Пример 1:
Входные данные: цифры = [1,2,3]
 Выходные данные: [1,2,4]
 Пояснение: Массив представляет целое число 123.
Увеличив на единицу, получаем 123 + 1 = 124.
Таким образом, результат должен быть [1,2,4].

Пример 2:
Входные данные: цифры = [4,3,2,1]
 Выходные данные: [4,3,2,2]
 Пояснение: Массив представляет целое число 4321.
Увеличив на единицу, получаем 4321 + 1 = 4322.
Таким образом, результат должен быть [4,3,2,2].

Пример 3:
Входные данные: цифры = [9]
 Выходные данные: [1,0]
 Пояснение: Массив представляет целое число 9.
Увеличив на единицу, получим 9 + 1 = 10.
Таким образом, результат должен быть [1,0].
 */
public class Problem66 {
    public static void main(String[] args) {
        int[] digits = {1,2,3};
        System.out.println(Arrays.toString(plusOne(digits)));
    }

    public static int[] plusOne(int[] digits) {
        StringBuilder builder = new StringBuilder();
        for (int digit : digits) {
            builder.append(digit);
        }
        BigInteger number = new BigInteger(builder.toString());
        number = number.add(BigInteger.ONE);

        String s = number.toString();
        int[] result = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            result[i] = Character.getNumericValue(s.charAt(i));
        }

        return result;
    }
}
