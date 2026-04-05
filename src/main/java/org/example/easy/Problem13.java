package org.example.easy;

/*
13. Римский в целое число
Римские цифры обозначаются семью различными символами: I, V, X, L, C, D и M.
Symbol       Value
I             1
V             5
X             10
L             50
C             100
D             500
M             1000
Например, число 2 записывается как II в римской транслитерации, просто путем сложения двух единиц.
12 Число записывается как  XII, что просто означает X + II. Число 27 записывается как XXVII, что означает XX + V + II.
Римские цифры обычно записываются от наибольшей к наименьшей слева направо. Однако цифра четыре записывается не так IIII.
Вместо этого число четыре записывается как IV. Поскольку единица стоит перед пятеркой, мы вычитаем ее, получая четыре.
Тот же принцип применим к числу девять, которое записывается как IX. Существует шесть случаев, когда используется вычитание:

I может быть размещен перед V(5) и X(10), чтобы получить 4 и 9.
X может быть размещен перед L(50) и C(100), чтобы получить 40 и 90.
C может быть размещен перед D(500) и M(1000), чтобы получить 400 и 900.
Дана римская цифра, преобразуйте её в целое число.

Пример 1:
Входные данные: s = "III"
 Выходные данные: 3
 Пояснение: III = 3.

Пример 2:
Входные данные: s = "LVIII"
 Выходные данные: 58
 Пояснение: L = 50, V = 5, III = 3.

Пример 3:
Входные данные: s = "MCMXCIV"
 Выходные данные: 1994
 Пояснение: M = 1000, CM = 900, XC = 90 и IV = 4.
 */

import java.util.HashMap;

public class Problem13 {
    public static void main(String[] args) {
        System.out.println(romanToInt("III"));
    }

    /*
    Symbol       Value
I             1
V             5
X             10
L             50
C             100
D             500
M             1000
     */
    public static int romanToInt(String s) {
        HashMap<String, Integer> map = new HashMap<String, Integer>();
        map.put("I", 1);
        map.put("V", 5);
        map.put("X", 10);
        map.put("L", 50);
        map.put("C", 100);
        map.put("D", 500);
        map.put("M", 1000);

        s.toCharArray();
        String[] split = s.split("");
        int result = 0;
        boolean flag = false;
        for(int i = 0; i < split.length; i++) {
            if(flag) {
                flag = false;
                continue;
            }

            if(i == split.length - 1) {
                result += map.get(split[i]);
            } else if(split[i].equals("I") && split[i+1].equals("V")) {
                result += 4;
                flag = true;
            } else if(split[i].equals("I") && split[i+1].equals("X")) {
                result += 9;
                flag = true;
            } else if (split[i].equals("X") && split[i+1].equals("L")) {
                result += 40;
                flag = true;
            } else if (split[i].equals("X") && split[i+1].equals("C")) {
                result += 90;
                flag = true;
            } else if (split[i].equals("C") && split[i+1].equals("D")) {
                result += 400;
                flag = true;
            } else if (split[i].equals("C") && split[i+1].equals("M")) {
                result += 900;
                flag = true;
            } else {
                result += map.get(split[i]);
            }
        }
        return result;
    }
}
