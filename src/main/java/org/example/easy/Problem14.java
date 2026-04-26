package org.example.easy;

/*
14. Самый длинный общий префикс
Напишите функцию для поиска самой длинной общей префиксной строки среди массива строк.
Если общего префикса нет, вернуть пустую строку "".

Пример 1:

Входные данные: strs = ["flower","flow","flight"]
Выходные данные: "fl"
Пример 2:

Входные данные: strs = ["dog","racecar","car"]
Выходные данные: ""
Пояснение: У входных строк нет общего префикса.
 */
public class Problem14 {
    public static void main(String[] args) {
        String[] strs = new String[]{"flower","flow","flight"};
        System.out.println(longestCommonPrefix(strs));
    }

    public static String longestCommonPrefix(String[] stars) {
        if(stars.length == 0) return "";

        String prefix = stars[0];
        for (String str : stars) {
            while(str.indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if(prefix.isEmpty()) return "";
            }
        }
        return prefix;
    }
}
