/*W5: Remove Duplicates from Sorted Array

Difficulty: Easy

Cho mảng số nguyên nums đã sắp xếp không giảm. Xóa các phần tử trùng in-place sao cho mỗi giá trị chỉ xuất hiện đúng một lần. Thứ tự tương đối của các phần tử được giữ nguyên.

Trả về k, là số phần tử khác nhau của nums. Sau khi hàm chạy, k phần tử đầu tiên của nums phải là các giá trị khác nhau theo thứ tự ban đầu. Nội dung từ vị trí k trở đi không được xét.

Example 1:

Input:  nums = [1,1,2]
Output: k = 2, nums = [1,2,_]

Example 2:

Input:  nums = [0,0,1,1,1,2,2,3,3,4]
Output: k = 5, nums = [0,1,2,3,4,_,_,_,_,_]

Example 3:

Input:  nums = []
Output: k = 0, nums = []

Constraints:

0 <= nums.length <= 3 * 10^4
-100 <= nums[i] <= 100
nums được sắp xếp không giảm

Yêu cầu:

Không tạo mảng mới.
Time Complexity: O(n)
Space Complexity: O(1)

Signature:

java
public static int removeDuplicates(int[] nums) */
public class RemoveDuplicates {
    public static int removeDuplicates(int[] nums){
        int write = 0;
        int read = 1;
        int count = 1;
        if (nums==null || nums.length ==0){
            return 0;
        }else if (nums.length==1){
            return count;
        }

        while (read < nums.length){
            if (nums[read] == nums[read-1]){
                read++;
            }else{
                write++;
                nums[write] = nums[read];
                count++;
                read++;
            }
        }
        return  count;
    }
}
