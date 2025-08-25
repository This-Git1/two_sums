package com.rs;

public class Main {

    public static void main(String[] args) {

        int[] array = {1,2,5,6,7,8};
        find(array, 11);

    }


    public static void find(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        boolean found = false;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                System.out.printf("Результат: %d + %d = %d%n", arr[left], arr[right], target);
                found = true;

                // пропускаем одинаковые числа слева и справа
                int leftValue = arr[left];
                int rightValue = arr[right];
                while (left < right && arr[left] == leftValue) left++;
                while (left < right && arr[right] == rightValue) right--;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        if (!found) {
            System.out.println("Нет подходящих значений (");
        }
    }
}
