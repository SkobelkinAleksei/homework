package org.example.easy.ii;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.*;

// Решаю задачи ИИ
public class FuncInter {
    public static void main(String[] args) {
        /*
        Твоя цель: Написать лямбда-выражение для интерфейса Predicate<String>,
        которое проверяет, что строка начинается с буквы "A" и её длина больше 5 символов.
        */
        Predicate<String> checkString = (s) -> (s.startsWith("A")) && (s.length() > 5);
        System.out.println(checkString.test("AppleStore")); // true
        System.out.println(checkString.test("Art"));    // false

        //-----------------------------------------------------------------------------------

        /*
        Твоя цель: Написать Function<String, Integer>, которое принимает строку,
        представляющую число (например, "123"), и возвращает это число, умноженное на 2.
        */

        Function<String, Integer> doubleIt = d -> Integer.parseInt(d) * 2;
        System.out.println(doubleIt.apply("50")); // 100

        /*
        Представь, что нам нужен интерфейс для объединения трех строк в одну.
        Твоя цель:
        Создать свой функциональный интерфейс TripleStringJoiner.
        Написать реализацию через лямбду, которая склеивает три строки через пробел.
         */

        TripleStringJoiner stringJoiner = (a, b, c) -> a + " " + b + " " + c;
        System.out.println(stringJoiner.joiner("sadf", "asdf", "asdf"));

        /*
        Условие: Тебе нужно реализовать Consumer<String>, который просто выводит строку в консоль, но в верхнем регистре.
        Написать это двумя способами:
        Обычной лямбдой.
        (Для продвинутых) Подумай, можно ли здесь использовать Method Reference
         */
        Consumer<String> upperPrinter1 = s -> System.out.println(s.toUpperCase());
        upperPrinter1.accept("привет1"); // Должно вывести: ПРИВЕТ1

        Function<String, String> toUpper = String::toUpperCase;
        Consumer<String> printer = System.out::println;
        Consumer<String> result = s -> printer.accept(toUpper.apply(s));
        result.accept("привет2"); // Должно вывести: ПРИВЕТ2

        /*
        Supplier ничего не принимает, но всегда что-то возвращает.
        Его часто используют для генерации случайных данных или создания объектов.
        Твоя цель: Напиши Supplier<Integer>, который при каждом вызове возвращает случайное число от 0 до 10.
         */
        Random random = new Random();
        Supplier<Integer> randomGen = () -> random.nextInt(11);
        System.out.println(randomGen.get());

        /*
        Функциональные интерфейсы можно «склеивать». У Consumer есть метод andThen, который позволяет выполнить одно действие за другим.
        Твоя цель:
        Создай Consumer<String> first, который печатает: "Начало обработки: " + строка.
        Создай Consumer<String> second, который печатает: "Конец обработки: " + строка.
        Соедини их в один Consumer с помощью andThen
         */

        Consumer<String> first = s -> System.out.println("Начало обработки: " + s);
        Consumer<String> second = s -> System.out.println("Конец обработки: " + s);

        Consumer<String> combined = first.andThen(second);
        combined.accept("Задача");

        /*
        У тебя есть список имен
        Твоя цель:
        Используя только один цикл for (или метод forEach), сделай следующее:
        Оставь только те имена, которые длиннее 4 символов (используй Predicate).
        Преобразуй их в верхний регистр (используй Function).
        Выведи результат в консоль.
         */

        List<String> names = List.of("Ivan", "Anna", "Boris", "Alexandra");
        Predicate<String> isLong = s -> s.length() > 4; // твой код
        Function<String, String> upper = String::toUpperCase; // твой код

        for (String name : names) {
            if(isLong.test(name)) {
                System.out.println(upper.apply(name));
            }
        }

        /*
        Есть список цен
        Твоя цель:
        Напиши логику, которая увеличивает каждую цену на 10%.
        Измени исходный список (или создай новый с результатами) и выведи его.
        Используй для этого наиболее подходящий стандартный функциональный интерфейс.
        Примечание: Если решишь менять существующий список, вспомни метод List.replaceAll().
         */

        List<Integer> prices = List.of(100, 200, 300, 400);
        ArrayList<Integer> list = new ArrayList<>();
        UnaryOperator<Integer> unaryOperator = i -> (int) (i * 1.1);
        for (Integer integer : prices) {
            list.add(unaryOperator.apply(integer));

        }
        System.out.println(list);

        /*
        Теперь давай поработаем с логикой «если — то».
        Условие:
        У тебя есть список строк. Тебе нужно:
        Выбрать подходящий интерфейс, который принимает строку и ничего не возвращает.
        Внутри этого интерфейса должна быть логика: если длина строки четная — печатаем "Even: " + строка, если нечетная — "Odd: " + строка.
         */

        List<String> stringList = List.of("Java", "Kotlin", "Python", "Go");
        Consumer<String> consumer = s -> {
            if(s.length() % 2 == 0) {
                System.out.println("Even: " + s);
            } else {
                System.out.println("Odd: " + s);
            }
        };
        for (String s : stringList) {
            consumer.accept(s);
        }

        /*
        Попробуем объединить проверку и создание данных.
        Условие:
        У тебя есть «черный список» имен
        И есть способ получения имен (имитация ввода)
        Твоя цель:
        Напиши логику, которая берет имя из nameSource.
        Проверяет, НЕТ ли этого имени в blackList.
        Если имени в списке нет — выводит "Access Granted: " + name.
        Если имя в списке есть — выводит "Access Denied!".
        Для проверки (пункт 2) используй наиболее подходящий интерфейс.
         */

        List<String> blackList = List.of("Admin", "Root", "User");
        Supplier<String> nameSource = () -> "Admin";
        String name = nameSource.get();
        Predicate<String> isBlocked = s -> blackList.contains(s);

        if (isBlocked.test(name)) {
            System.out.println("Access Denied!");
        } else {
            System.out.println("Access Granted: " + name);
        }
    }
}
