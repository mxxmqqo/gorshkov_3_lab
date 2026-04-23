package ru.vsu.gorshkov;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Запускает замеры на ArrayList и LinkedList и выводит таблицу с результатами.
 */
public class main {

    private static final int OPERATIONS_COUNT = 1333;

    /**
     * Запускает замеры для двух коллекций и печатает итоговые таблицы.
     *
     * @param args аргументы командной строки, не используются
     */
    public static void main(String[] args) {
        benchmark bench = new benchmark(OPERATIONS_COUNT);

        System.out.println("Сравнение производительности ArrayList и LinkedList");
        System.out.println("Каждый метод вызывается " + OPERATIONS_COUNT + " раз.");
        System.out.println();

        benchmark_result[] array_results = run_all(bench, new ArrayList<>());
        benchmark_result[] linked_results = run_all(bench, new LinkedList<>());

        print_table("ArrayList", array_results);
        System.out.println();
        print_table("LinkedList", linked_results);
    }

    /**
     * Прогоняет все замеры на одной коллекции и возвращает массив результатов.
     * Для каждого метода используется свой свежий список того же типа,
     * чтобы предыдущие замеры не влияли на следующие.
     *
     * @param bench объект, выполняющий замеры
     * @param sample список нужного типа, по которому создаются новые экземпляры
     * @return массив результатов по всем пяти методам
     */
    private static benchmark_result[] run_all(benchmark bench, List<Integer> sample) {
        return new benchmark_result[]{
                bench.run_add(create_same_kind(sample)),
                bench.run_get(create_same_kind(sample)),
                bench.run_delete(create_same_kind(sample)),
                bench.run_set(create_same_kind(sample)),
                bench.run_contains(create_same_kind(sample))
        };
    }

    /**
     * Создаёт новый пустой список того же типа, что и переданный образец.
     * Используется, чтобы для каждого метода был чистый список без побочных эффектов.
     *
     * @param sample образец списка
     * @return новый пустой список такого же типа
     */
    private static List<Integer> create_same_kind(List<Integer> sample) {
        if (sample instanceof LinkedList) {
            return new LinkedList<>();
        }
        return new ArrayList<>();
    }

    /**
     * Выводит таблицу с результатами замеров для одной коллекции.
     *
     * @param collection_name название коллекции для заголовка
     * @param results массив результатов замеров
     */
    private static void print_table(String collection_name, benchmark_result[] results) {
        System.out.println("Результаты для " + collection_name);
        System.out.printf("%-10s | %-15s | %-15s%n", "Метод", "Кол-во вызовов", "Время (мс)");
        for (benchmark_result result : results) {
            System.out.printf("%-10s | %-15d | %-15.4f%n",
                    result.get_method_name(),
                    result.get_operations_count(),
                    result.get_time_milliseconds());
        }
    }
}
