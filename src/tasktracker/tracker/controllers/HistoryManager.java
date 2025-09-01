package tracker.controllers;

import tracker.model.Task;
import java.util.List;

/**
 * Интерфейс для управления историей просмотров задач.
 */
public interface HistoryManager {
    /** Добавить задачу в историю (последний просмотр должен быть в конце). */
    void add(Task task);

    /** Удалить задачу из истории по id (используется при удалении задач/эпиков/подзадач). */
    void remove(int id);

    /** Получить историю просмотров в порядке обращений. */
    List<Task> getHistory();
}
