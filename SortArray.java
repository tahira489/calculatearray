public class SortArray {
    public static void main(String[] args) {
        int[] numbers = { 7, 3, 10, 1, 5 };

        System.out.println("Original array:");
        for (int value : numbers) {
            System.out.print(value + " ");
        }
        System.out.println();

        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = 0; j < numbers.length - 1 - i; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }

        System.out.println("\nSorted array in ascending order:");
        for (int value : numbers) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
