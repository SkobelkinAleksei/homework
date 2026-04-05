package org.example.easy;

/*
35. Поиск. Вставка позиции.
Имея отсортированный массив различных целых чисел и целевое значение, верните индекс, если целевое значение найдено.
 В противном случае верните индекс, по которому оно находилось бы, если бы было вставлено в порядке возрастания.

Вам необходимо написать алгоритм с  O(log n)заданной временной сложностью.

Пример 1:
Входные данные: nums = [1,3,5,6], target = 5
 Выходные данные: 2

Пример 2:
Входные данные: nums = [1,3,5,6], target = 2
 Выходные данные: 1

Пример 3:
Входные данные: nums = [1,3,5,6], target = 7
 Выходные данные: 4

 */
public class Problem35 {

    public static void main(String[] args) {
        int[] nums = {1,3,5,6};
        System.out.println(searchInsert(nums, 2));
    }

    public static int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while(left <= right) {
            int mid = left + (right - left) / 2;

            if(nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
}
