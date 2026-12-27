class Solution {
    public boolean isPalindrome(String s) {
        String str = s.toLowerCase();
        char[] arr = str.toCharArray();
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            if (!Character.isLetterOrDigit(arr[left])) {
                left++;
            }
            else if (!Character.isLetterOrDigit(arr[right])) {
                right--;
            }
            else {
                if (arr[left] != arr[right]) {
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
    }
}