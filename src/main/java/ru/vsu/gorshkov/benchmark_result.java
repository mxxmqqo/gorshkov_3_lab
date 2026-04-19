package ru.vsu.gorshkov;

/**
 * Хранит результат замера времени для одного метода коллекции.
 * Содержит название метода, количество вызовов и затраченное время.
 */
public class benchmark_result {

    private final String method_name;
    private final int operations_count;
    private final long time_nanoseconds;

    /**
     * Создаёт результат замера.
     *
     * @param method_name название проверяемого метода
     * @param operations_count сколько раз метод был вызван
     * @param time_nanoseconds общее время выполнения в наносекундах
     */
    public benchmark_result(String method_name, int operations_count, long time_nanoseconds) {
        this.method_name = method_name;
        this.operations_count = operations_count;
        this.time_nanoseconds = time_nanoseconds;
    }

    /**
     * Возвращает название метода, для которого делался замер.
     *
     * @return название метода
     */
    public String get_method_name() {
        return method_name;
    }

    /**
     * Возвращает количество выполненных операций.
     *
     * @return сколько раз вызывался метод
     */
    public int get_operations_count() {
        return operations_count;
    }

    /**
     * Возвращает время выполнения в наносекундах.
     *
     * @return время в наносекундах
     */
    public long get_time_nanoseconds() {
        return time_nanoseconds;
    }

    /**
     * Возвращает время выполнения в миллисекундах для удобного вывода.
     *
     * @return время в миллисекундах
     */
    public double get_time_milliseconds() {
        return time_nanoseconds / 1_000_000.0;
    }
}
