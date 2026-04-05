package org.example.easy;

/*
9. Число-палиндром
Если задано целое число x, верните значение, true если x это число палиндром и false в противном случае.

Пример 1:

Входные данные: x = 121
 Выходные данные: true
 Пояснение: 121 читается как 121 слева направо и справа налево.
Пример 2:

Входные данные: x = -121
 Выходные данные: false
 Пояснение: Слева направо читается -121. Справа налево получается 121-. Следовательно, это не палиндром.
Пример 3:

Входные данные: x = 10
 Выходные данные: false
 Пояснение: 01 читается справа налево. Следовательно, это не палиндром.
 */

public class Problem9 {
    public static void main(String[] args) {
        System.out.println(isPalindrome(1234567899));
    }

    private static boolean isPalindrome(int i) {
        if (i < 0) {
            return false;
        }

        StringBuilder builder = new StringBuilder(String.valueOf(i));
        String reversed = builder.reverse().toString();
        Long value = Long.parseLong(reversed);
        if (i == value) {
            return true;
        }
        return false;
    }
}
