package com.mycompany.heapcomplete;

public class HeapComplete {

    public static void maxHeapify(int[] arr, int i, int size) {
        int l = 2 * i;
        int r = 2 * i + 1;
        int large;

        if (l <= size && arr[l] > arr[i]) {
            large = l;
        } else {
            large = i;
        }

        if (r <= size && arr[r] > arr[large]) {
            large = r;
        }

        if (large != i) {
            int temp = arr[i];
            arr[i] = arr[large];
            arr[large] = temp;
            maxHeapify(arr, large, size);
        }
    }

    public static void minHeapify(int[] arr, int i, int size) {
        int l = 2 * i;
        int r = 2 * i + 1;
        int small;

        if (l <= size && arr[l] < arr[i]) {
            small = l;
        } else {
            small = i;
        }

        if (r <= size && arr[r] < arr[small]) {
            small = r;
        }

        if (small != i) {
            int temp = arr[i];
            arr[i] = arr[small];
            arr[small] = temp;
            minHeapify(arr, small, size);
        }
    }

    public static void buildMaxHeap(int[] arr) {
        int size = arr.length - 1;
        for (int i = size / 2; i >= 1; i--) {
            maxHeapify(arr, i, size);
        }
    }

    public static void buildMinHeap(int[] arr) {
        int size = arr.length - 1;
        for (int i = size / 2; i >= 1; i--) {
            minHeapify(arr, i, size);
        }
    }

    public static void heapSort(int[] arr) {
        buildMaxHeap(arr);
        int size = arr.length - 1;

        for (int i = size; i >= 2; i--) {
            int temp = arr[1];
            arr[1] = arr[i];
            arr[i] = temp;

            size--;
            maxHeapify(arr, 1, size);
        }
    }

    public static void printArray(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {0, 47, 19, 83, 12, 65, 34};
        buildMaxHeap(arr);
        System.out.print("Max-Heap: ");
        printArray(arr);

        int[] arr2 = {0, 91, 28, 54, 13, 76, 39};
        buildMinHeap(arr2);
        System.out.print("Min-Heap: ");
        printArray(arr2);

        int[] arr3 = {0, 63, 14, 98, 27, 51, 82};
        heapSort(arr3);
        System.out.print("Heap Sort (Sorted): ");
        printArray(arr3);
    }
}