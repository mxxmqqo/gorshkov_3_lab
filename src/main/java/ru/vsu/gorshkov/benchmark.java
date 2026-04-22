package ru.vsu.gorshkov;

import java.util.List;
import java.util.Random;

/**
 * Замеряет время работы основных методов List.
 * Каждый метод вызывается заданное число раз, а время фиксируется через System.nanoTime.
 * Класс работает с любой реализацией List, поэтому подходит и для ArrayList, и для LinkedList.
 */
public class benchmark {

    private final int operations_count;
    private final Random random;

    /**
     * Создаёт benchmark с указанным числом повторов для каждого метода.
     * Random инициализируется фиксированным зерном, чтобы замеры были повторяемыми.
     *
     * @param operations_count сколько раз вызывать каждый метод
     */
    public benchmark(int operations_count) {
        this.operations_count = operations_count;
        this.random = new Random(42);
    }

    /**
     * Возвращает количество операций, заданное при создании.
     *
     * @return количество операций
     */
    public int get_operations_count() {
        return operations_count;
    }

    /**
     * Замеряет время добавления элементов в конец списка через add.
     * Список перед замером не заполняется, чтобы видеть чистое время добавления.
     *
     * @param list список, с которым работаем
     * @return результат замера для метода add
     */
    public benchmark_result run_add(List<Integer> list) {
        list.clear();
        long start = System.nanoTime();
        for (int i = 0; i < operations_count; i++) {
            list.add(i);
        }
        long end = System.nanoTime();
        return new benchmark_result("add", operations_count, end - start);
    }

    /**
     * Замеряет время чтения элементов по случайному индексу через get.
     * Перед замером список заполняется, чтобы было откуда читать.
     * Здесь хорошо видна разница между ArrayList и LinkedList.
     *
     * @param list список, с которым работаем
     * @return результат замера для метода get
     */
    public benchmark_result run_get(List<Integer> list) {
        fill_list(list);
        long start = System.nanoTime();
        for (int i = 0; i < operations_count; i++) {
            list.get(random.nextInt(operations_count));
        }
        long end = System.nanoTime();
        return new benchmark_result("get", operations_count, end - start);
    }

    /**
     * Замеряет время удаления элементов из начала списка через remove(0).
     * Перед замером список заполняется, чтобы было что удалять.
     * ArrayList сдвигает все элементы влево, LinkedList просто отцепляет голову.
     *
     * @param list список, с которым работаем
     * @return результат замера для метода delete
     */
    public benchmark_result run_delete(List<Integer> list) {
        fill_list(list);
        long start = System.nanoTime();
        for (int i = 0; i < operations_count; i++) {
            list.remove(0);
        }
        long end = System.nanoTime();
        return new benchmark_result("delete", operations_count, end - start);
    }

    /**
     * Замеряет время замены элемента по случайному индексу через set.
     * Перед замером список заполняется. Размер списка не меняется.
     * Для ArrayList доступ по индексу занимает O(1), для LinkedList O(n).
     *
     * @param list список, с которым работаем
     * @return результат замера для метода set
     */
    public benchmark_result run_set(List<Integer> list) {
        fill_list(list);
        long start = System.nanoTime();
        for (int i = 0; i < operations_count; i++) {
            list.set(random.nextInt(operations_count), i);
        }
        long end = System.nanoTime();
        return new benchmark_result("set", operations_count, end - start);
    }

    /**
     * Замеряет время поиска элементов через contains.
     * Перед замером список заполняется. Для обеих коллекций поиск линейный по длине.
     *
     * @param list список, с которым работаем
     * @return результат замера для метода contains
     */
    public benchmark_result run_contains(List<Integer> list) {
        fill_list(list);
        long start = System.nanoTime();
        for (int i = 0; i < operations_count; i++) {
            list.contains(random.nextInt(operations_count));
        }
        long end = System.nanoTime();
        return new benchmark_result("contains", operations_count, end - start);
    }

    /**
     * Заполняет список числами от 0 до operations_count минус один.
     * Перед заполнением список очищается, чтобы замеры не зависели от прошлого состояния.
     *
     * @param list список для заполнения
     */
    private void fill_list(List<Integer> list) {
        list.clear();
        for (int i = 0; i < operations_count; i++) {
            list.add(i);
        }
    }
}
