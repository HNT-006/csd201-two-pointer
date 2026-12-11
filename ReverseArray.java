/*Input:  [1, 2, 3, 4, 5]
Output: [5, 4, 3, 2, 1]

Input:  [1, 2, 3, 4]
Output: [4, 3, 2, 1] 
Đề: Cho int[] nums. Đảo ngược mảng in-place (không tạo mảng mới).\
Constraints:

0 <= nums.length <= 10^5
-10^9 <= nums[i] <= 10^9

Yêu cầu:

Không tạo mảng mới (sửa trực tiếp trên nums).
Time Complexity: O(n)
Space Complexity: O(1)
*/
public class ReverseArray{
    public static void reverse(int[] nums){
        if (nums.length == 0 ){
            return ;
        }

        int right = nums.length-1;
        int left = 0;
        
        while (left < right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
            
        }
    }
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5};
        reverse(nums);
        for (int i: nums){
            System.out.print(i +" ");
        }
    }
}