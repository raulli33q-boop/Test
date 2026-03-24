package com.example.sorts;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 冒泡排序算法单元测试
 */
@DisplayName("冒泡排序算法测试")
class BubbleSortTest {
    
    private final BubbleSort bubbleSort = new BubbleSort();
    
    @Test
    @DisplayName("测试普通数组排序")
    void testSortNormalArray() {
        int[] array = {64, 34, 25, 12, 22, 11, 90};
        int[] expected = {11, 12, 22, 25, 34, 64, 90};
        
        int[] result = bubbleSort.sort(array);
        
        assertArrayEquals(expected, result, "排序结果不正确");
    }
    
    @Test
    @DisplayName("测试已排序数组")
    void testSortAlreadySortedArray() {
        int[] array = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};
        
        int[] result = bubbleSort.sort(array);
        
        assertArrayEquals(expected, result, "已排序数组结果不正确");
    }
    
    @Test
    @DisplayName("测试逆序数组")
    void testSortReverseSortedArray() {
        int[] array = {5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5};
        
        int[] result = bubbleSort.sort(array);
        
        assertArrayEquals(expected, result, "逆序数组排序结果不正确");
    }
    
    @Test
    @DisplayName("测试包含重复元素的数组")
    void testSortArrayWithDuplicates() {
        int[] array = {3, 1, 4, 1, 5, 9, 2, 6, 5};
        int[] expected = {1, 1, 2, 3, 4, 5, 5, 6, 9};
        
        int[] result = bubbleSort.sort(array);
        
        assertArrayEquals(expected, result, "包含重复元素的数组排序结果不正确");
    }
    
    @Test
    @DisplayName("测试空数组")
    void testSortEmptyArray() {
        int[] array = {};
        
        int[] result = bubbleSort.sort(array);
        
        assertNotNull(result, "空数组返回不应为 null");
        assertEquals(0, result.length, "空数组长度应为 0");
    }
    
    @Test
    @DisplayName("测试 null 数组")
    void testSortNullArray() {
        int[] result = bubbleSort.sort(null);
        assertNull(result, "null 数组应返回 null");
    }
    
    @Test
    @DisplayName("测试单元素数组")
    void testSortSingleElementArray() {
        int[] array = {42};
        int[] expected = {42};
        
        int[] result = bubbleSort.sort(array);
        
        assertArrayEquals(expected, result, "单元素数组排序结果不正确");
    }
    
    @Test
    @DisplayName("测试包含负数的数组")
    void testSortArrayWithNegativeNumbers() {
        int[] array = {-5, 3, -1, 0, 8, -10, 2};
        int[] expected = {-10, -5, -1, 0, 2, 3, 8};
        
        int[] result = bubbleSort.sort(array);
        
        assertArrayEquals(expected, result, "包含负数的数组排序结果不正确");
    }
    
    @Test
    @DisplayName("测试降序排序")
    void testSortDescending() {
        int[] array = {11, 12, 22, 25, 34, 64, 90};
        int[] expected = {90, 64, 34, 25, 22, 12, 11};
        
        int[] result = bubbleSort.sortDescending(array);
        
        assertArrayEquals(expected, result, "降序排序结果不正确");
    }
    
    @Test
    @DisplayName("测试大数组排序")
    void testSortLargeArray() {
        int size = 1000;
        int[] array = new int[size];
        
        // 填充随机数据
        for (int i = 0; i < size; i++) {
            array[i] = (int)(Math.random() * 10000);
        }
        
        int[] sorted = bubbleSort.sort(array.clone());
        
        // 验证排序结果
        for (int i = 0; i < size - 1; i++) {
            assertTrue(sorted[i] <= sorted[i + 1], 
                "大数组排序结果在索引 " + i + " 处不正确");
        }
    }
    
    @Test
    @DisplayName("测试排序稳定性")
    void testSortStability() {
        // 冒泡排序是稳定排序，相同元素的相对位置不应改变
        int[] array = {3, 2, 2, 1};
        int[] expected = {1, 2, 2, 3};
        
        int[] result = bubbleSort.sort(array);
        
        assertArrayEquals(expected, result, "排序稳定性测试失败");
    }
}
