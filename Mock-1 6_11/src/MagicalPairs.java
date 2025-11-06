public class MagicalPairs {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int k = 200;

        getUniquePairs(arr, k);
    }

    private static void getUniquePairs(int[] arr, int k) {
        int left = 0;
        int right = left + 1;
        boolean flag = true;

        while(left < arr.length - 1) {
            if(right == arr.length) {
                left++;
                right = left + 1;
                continue;
            }

            if(arr[left] + arr[right] < k) {
                flag = false;
                System.out.println("(" + left + " ," + right + ")");
                right++;
            } else {
                left++;
                right = left + 1;
            }
        }

        if(flag) {
            System.out.println("No valid pairs");
        }
    }
}
