package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * Преобразует текстовое значение приоритета из внешнего запроса в {@link TaskPriority}.
 *
 * <p>Разбор не зависит от регистра и локали ОС (используется {@link Locale#ROOT}).
 * Некорректное значение не подменяется значением по умолчанию: вместо этого выбрасывается
 * {@link InvalidTaskPriorityException} с сохранением исходной причины.
 */
@Component
public class TaskPriorityParser {

    /**
     * Разбирает строку приоритета.
     *
     * @param rawValue значение параметра запроса; {@code null} означает «приоритет не задан»
     * @return найденный приоритет или {@code null}, если параметр не передан
     * @throws InvalidTaskPriorityException если значение не соответствует ни одному приоритету
     */
    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null;
        }
        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException cause) {
            throw new InvalidTaskPriorityException(rawValue, cause);
        }
    }
}
