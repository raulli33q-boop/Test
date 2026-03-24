package com.example.sorts;

/**
 * 冒泡排序算法实现
 * 
 * 算法原理：
 * 1. 比较相邻的元素，如果第一个比第二个大，就交换它们
 * 2. 对每一对相邻元素做同样的工作，从开始第一对到结尾的最后一对
 * 3. 这步做完后，最后的元素会是最大的数
 * 4. 针对所有的元素重复以上的步骤，除了最后一个
 * 5. 持续每次对越来越少的元素重复上面的步骤，直到没有任何一对数字需要比较
 * 
 * 时间复杂度：O(n²)
 * 空间复杂度：O(1)
 * 稳定性：稳定排序
 */
public class BubbleSort {
    
    /**
     * 冒泡排序 - 升序
     * @param array 待排序数组
     * @return 排序后的数组
     */
    public int[] sort(int[] array) {
        if (array == null || array.length <= 1) {
            return array;
        }
        
        int n = array.length;
        boolean swapped;
        
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            
            // 最后 i 个元素已经有序，不需要再比较
            for (int j = 0; j < n - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    // 交换相邻元素
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            
            // 如果这一轮没有发生交换，说明已经有序，可以提前结束
            if (!swapped) {
                break;
            }
        }
        
        return array;
    }
    
    /**
     * 冒泡排序 - 降序
     * @param array 待排序数组
     * @return 排序后的数组
     */
    public int[] sortDescending(int[] array) {
        if (array == null || array.length <= 1) {
            return array;
        }
        
        int n = array.length;
        boolean swapped;
        
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            
            for (int j = 0; j < n - 1 - i; j++) {
                if (array[j] < array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            
            if (!swapped) {
                break;
            }
        }
        
        return array;
    }
}
