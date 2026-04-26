package org.example.easy;

import org.example.easy.utils.ListNode;

/*
21. Объединение двух отсортированных списков
Вам даны заголовки двух отсортированных связанных списков list1и list2.
Объедините два списка в один отсортированный список. Список должен быть создан путем объединения узлов первых двух списков.
Возвращает начало объединенного связанного списка.

Пример 1:
Входные данные: список1 = [1,2,4], список2 = [1,3,4]
 Выходные данные: [1,1,2,3,4,4]

Пример 2:
Входные данные: list1 = [], list2 = []
 Выходные данные: []

Пример 3:
Вход: список1 = [], список2 = [0]
Выход: [0]
 */
public class Problem21 {

    public static void main(String[] args) {
        ListNode list1 = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode list2 = new ListNode(1, new ListNode(3, new ListNode(4)));
        ListNode result = mergeTwoLists(list1, list2);
        printList(result);
    }

    private static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                curr.next = list1;
                list1 = list1.next;
            } else {
                curr.next = list2;
                list2 = list2.next;
            }
            curr = curr.next;
        }
        curr.next = (list1 != null) ? list1 : list2;

        return dummy.next;
    }
}
