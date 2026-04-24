package ru.vsu.gorshkov;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Тесты для класса benchmark_result.
 * Проверяют корректность конструктора и геттеров.
 */
public class benchmark_result_test {

    /**
     * Проверяет, что конструктор и геттеры возвращают то же, что было передано.
     */
    @Test
    public void test_constructor_and_getters() {
        benchmark_result result = new benchmark_result("add", 1000, 5_000_000L);
        assertEquals("add", result.get_method_name());
        assertEquals(1000, result.get_operations_count());
        assertEquals(5_000_000L, result.get_time_nanoseconds());
    }

    /**
     * Проверяет правильность перевода наносекунд в миллисекунды.
     */
    @Test
    public void test_milliseconds_conversion() {
        benchmark_result result = new benchmark_result("get", 100, 5_000_000L);
        assertEquals(5.0, result.get_time_milliseconds(), 0.0001);
    }

    /**
     * Проверяет, что нулевое время корректно конвертируется в ноль миллисекунд.
     */
    @Test
    public void test_zero_time() {
        benchmark_result result = new benchmark_result("delete", 0, 0L);
        assertEquals(0.0, result.get_time_milliseconds(), 0.0001);
    }
}
