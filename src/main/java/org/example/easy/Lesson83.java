package org.example.easy;

import org.example.easy.utils.ListNode;

/*
83. Удалите дубликаты из отсортированного списка.
Имея head отсортированный связанный список, удалите все дубликаты таким образом,
чтобы каждый элемент встречался только один раз. Верните также отсортированный связанный список.

Пример 1:
Вход: head = [1,1,2]
 Выход: [1,2]

Пример 2:
Входные данные: head = [1,1,2,3,3]
 Выходные данные: [1,2,3]

 */
public class Lesson83 {
    public static ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;
        while (current != null && current.next != null) {
            if(current.val == current.next.val) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }
}
