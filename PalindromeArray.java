/*W2: Palindrome Array

Difficulty: Easy

Cho một mảng số nguyên nums. Trả về true nếu mảng là palindrome (đọc xuôi và đọc ngược cho cùng một dãy), ngược lại trả về false.

Example 1:

Input:  nums = [1,2,3,2,1]
Output: true

Example 2:

Input:  nums = [1,2,3,4]
Output: false

Example 3:

Input:  nums = [7]
Output: true

Example 4:

Input:  nums = []
Output: true

Constraints:

0 <= nums.length <= 10^5
-10^9 <= nums[i] <= 10^9

Yêu cầu:

Không tạo mảng mới và không sửa nums.
Time Complexity: O(n)
Space Complexity: O(1) */
public class PalindromeArray {
    public static boolean isPalindrome(int[] nums){
        int left = 0;
        int right = nums.length-1;
        while (left < right){
            if (nums[left] == nums[right]){
                left++;
                right--;
                continue;
            }else{
                return false;
            }
        }
        return true;
    }
}
