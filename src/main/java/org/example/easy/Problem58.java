package org.example.easy;

/*
58. Длина последнего слова
Дана строка s, состоящая из слов и пробелов. Верните длину последнего слова в этой строке.

Слово — это максимум подстрока состоит только из символов, не являющихся пробелами.

Пример 1:
Входные данные: s = "Hello World"
 Выходные данные: 5
 Пояснение: Последнее слово — "World" длиной 5.

Пример 2:
Входные данные: s = "fly me to the moon"
 Выходные данные: 4
 Пояснение: Последнее слово — "moon" длиной 4.

Пример 3:
Входные данные: s = "luffy is still joyboy"
 Выходные данные: 6
 Пояснение: Последнее слово — "joyboy" длиной 6.

 */
public class Problem58 {

    public static void main(String[] args) {
        System.out.println(lengthOfLastWord("Hello World     "));
    }

    public static int lengthOfLastWord(String s) {
//        String[] split = s.split(" ");
//        return split[split.length - 1].length();

        int end = s.length() - 1;
        int result = 0;

        while(end >= 0 && s.charAt(end) == ' ') end--;
        while(end >= 0 && s.charAt(end) != ' ') {
            end--;
            result++;
        }
        return result;
    }
}
