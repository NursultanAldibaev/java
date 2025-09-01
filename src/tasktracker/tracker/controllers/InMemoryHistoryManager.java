package tracker.controllers;

import tracker.model.Task;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Хранение истории просмотров без ограничения размера.
 * Реализация: двусвязный список + HashMap<id, Node> для O(1) вставки/удаления.
 */
public class InMemoryHistoryManager implements HistoryManager {

    /** Узел двусвязного списка. */
    private static class Node {
        Task task;
        Node prev;
        Node next;

        Node(Task task) {
            this.task = task;
        }
    }

    /** Быстрый доступ к узлу по id задачи. */
    private final Map<Integer, Node> nodesById = new HashMap<>();
    /** Голова/хвост двусвязного списка. */
    private Node head;
    private Node tail;

    @Override
    public void add(Task task) {
        if (task == null) return;

        // если задача уже была в истории — удаляем старый узел
        Node existing = nodesById.remove(task.getId());
        if (existing != null) {
            removeNode(existing);
        }

        // добавляем новый узел в конец
        linkLast(task);
    }

    @Override
    public void remove(int id) {
        Node node = nodesById.remove(id);
        if (node != null) {
            removeNode(node);
        }
    }

    @Override
    public List<Task> getHistory() {
        List<Task> result = new ArrayList<>();
        Node cur = head;
        while (cur != null) {
            result.add(cur.task);
            cur = cur.next;
        }
        return result;
    }

    /* ================= Внутренние операции списка ================= */

    /** Добавить задачу в конец списка и зарегистрировать узел в карте. */
    private void linkLast(Task task) {
        Node node = new Node(task);
        if (tail == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
        nodesById.put(task.getId(), node);
    }

    /** Удалить узел из двусвязного списка. */
    private void removeNode(Node node) {
        Node prev = node.prev;
        Node next = node.next;

        if (prev != null) {
            prev.next = next;
        } else {
            head = next;
        }

        if (next != null) {
            next.prev = prev;
        } else {
            tail = prev;
        }

        // на всякий случай разорвём ссылки
        node.prev = null;
        node.next = null;
    }
}
