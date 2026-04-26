package org.example.easy;

import java.math.BigInteger;

/*
67. Добавить двоичные данные
Даны две двоичные строки a и b, верните их сумму в виде двоичной строки .

Пример 1:
Входные данные: a = "11", b = "1"
 Выходные данные: "100"

Пример 2:
Входные данные: a = "1010", b = "1011"
 Выходные данные: "10101"

 */
public class Lesson67 {
    //TODO НЕ ПОНЯЛ
    public String addBinary(String a, String b) {
        StringBuilder result = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry != 0) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';

            result.append(sum % 2);
            carry = sum / 2;
        }

        return result.reverse().toString();
    }
}
