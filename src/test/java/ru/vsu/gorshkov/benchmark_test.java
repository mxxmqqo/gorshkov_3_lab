package ru.vsu.gorshkov;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Тесты для класса benchmark.
 * Проверяют, что методы возвращают корректные имена и числа операций,
 * а также что списки после замеров находятся в ожидаемом состоянии.
 */
public class benchmark_test {

    private static final int TEST_COUNT = 100;
    private benchmark bench;

    /**
     * Создаёт benchmark с тестовым числом операций перед каждым тестом.
     */
    @Before
    public void set_up() {
        bench = new benchmark(TEST_COUNT);
    }

    /**
     * Проверяет, что get_operations_count возвращает то же значение, что было задано.
     */
    @Test
    public void test_get_operations_count() {
        assertEquals(TEST_COUNT, bench.get_operations_count());
    }

    /**
     * Проверяет, что run_add возвращает имя метода add и правильное число операций.
     */
    @Test
    public void test_run_add_returns_correct_metadata() {
        benchmark_result result = bench.run_add(new ArrayList<>());
        assertEquals("add", result.get_method_name());
        assertEquals(TEST_COUNT, result.get_operations_count());
    }

    /**
     * Проверяет, что run_add действительно добавляет нужное число элементов.
     */
    @Test
    public void test_run_add_fills_list() {
        List<Integer> list = new ArrayList<>();
        bench.run_add(list);
        assertEquals(TEST_COUNT, list.size());
    }

    /**
     * Проверяет работу run_get на LinkedList и корректность имени метода.
     */
    @Test
    public void test_run_get_on_linked_list() {
        benchmark_result result = bench.run_get(new LinkedList<>());
        assertEquals("get", result.get_method_name());
        assertEquals(TEST_COUNT, result.get_operations_count());
    }

    /**
     * Проверяет, что после run_delete список оказывается пустым.
     */
    @Test
    public void test_run_delete_empties_list() {
        List<Integer> list = new ArrayList<>();
        benchmark_result result = bench.run_delete(list);
        assertEquals("delete", result.get_method_name());
        assertEquals(0, list.size());
    }

    /**
     * Проверяет, что после run_set размер списка не меняется.
     */
    @Test
    public void test_run_set_keeps_size() {
        List<Integer> list = new ArrayList<>();
        benchmark_result result = bench.run_set(list);
        assertEquals("set", result.get_method_name());
        assertEquals(TEST_COUNT, list.size());
    }

    /**
     * Проверяет, что после run_contains размер списка не меняется.
     */
    @Test
    public void test_run_contains_keeps_size() {
        List<Integer> list = new LinkedList<>();
        benchmark_result result = bench.run_contains(list);
        assertEquals("contains", result.get_method_name());
        assertEquals(TEST_COUNT, list.size());
    }

    /**
     * Проверяет, что замеренное время неотрицательное для всех методов.
     */
    @Test
    public void test_time_is_not_negative() {
        assertTrue(bench.run_add(new ArrayList<>()).get_time_nanoseconds() >= 0);
        assertTrue(bench.run_get(new ArrayList<>()).get_time_nanoseconds() >= 0);
        assertTrue(bench.run_delete(new ArrayList<>()).get_time_nanoseconds() >= 0);
        assertTrue(bench.run_set(new ArrayList<>()).get_time_nanoseconds() >= 0);
        assertTrue(bench.run_contains(new ArrayList<>()).get_time_nanoseconds() >= 0);
    }
}
