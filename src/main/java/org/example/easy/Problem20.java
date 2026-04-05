package org.example.easy;

import java.util.*;

/*
20. Допустимые скобки
Дана строка, s содержащая только символы '(', ')', '{', '}', '['и ']'. Определите, является ли входная строка допустимой.

Входная строка считается допустимой, если:
Открытые скобки должны быть закрыты скобками того же типа.
Открытые скобки необходимо закрыть в правильном порядке.
Каждой закрывающей скобке соответствует открывающая скобка того же типа.

Пример 1:
Входные данные: s = "()"
Вывод: true

Пример 2:
Входные данные: s = "()[]{}"
Вывод: true

Пример 3:
Входные данные: s = "(]"
Вывод: false

Пример 4:
Входные данные: s = "([])"
Вывод: true

Пример 5:
Входные данные: s = "([)]"
Вывод: false
 */
public class Problem20 {
    public static void main(String[] args) {
        System.out.println(isValid("()[]{}"));
    }

    public static boolean isValid(String s) {
        Map<Character, Character> map = Map.of(
                 ')','(',
                 ']','[',
                 '}', '{'
    );
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty() || stack.pop() != map.get(c)) return false;
            }
        }

        return stack.isEmpty();
    }

}
