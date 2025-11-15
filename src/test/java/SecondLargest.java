public class SecondLargest {

    public static Integer getSecondLargest(int[] arr) {
        Integer largest = null;
        Integer secondLargest = null;

        for (int num : arr) {
            if (largest == null || num > largest) {
                secondLargest = largest;
                largest = num;
            } else if ((secondLargest == null || num > secondLargest) && num != largest) {
                secondLargest = num;
            }
        }

        return secondLargest; // returns null if no second distinct value exists
    }

    public static void main(String[] args) {
        int[] arr = {5, 1, 9, 3, 9};
        System.out.println(getSecondLargest(arr)); // Output: 5
    }
}
