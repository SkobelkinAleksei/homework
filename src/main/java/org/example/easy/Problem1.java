package org.example.easy;

//1. Две суммы

//Дан массив целых чисел nums и целое число target. Верните индексы этих двух чисел, сумма которых равна target.
//        Можно предположить, что для каждого входного значения существует ровно одно решение, и нельзя использовать один и тот же элемент дважды.
//Вы можете вернуть ответ в любом порядке.

//        Пример 1:
//Входные данные: nums = [2,7,11,15], target = 9
//Выходные данные: [0,1]
//Пояснение: Поскольку nums[0] + nums[1] == 9, мы возвращаем [0, 1].

//Пример 2:
//Входные данные: nums = [3,2,4], target = 6
//Выходные данные: [1,2]

//Пример 3:
//Входные данные: nums = [3,3], target = 6
//Выходные данные: [0,1]

import java.util.Arrays;

import static java.util.Arrays.*;

public class Problem1 implements Cloneable {
    public static void main(String[] args) {
        int[] nums = {2, 5, 4, 7, 11, 15};
        int target = 1;

        System.out.println(Arrays.toString(twoSum(nums, target)));

    }

    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    int[] result = new int[]{i, j};
                    return result;
                }
            }
        }
        return null;
    }
}
