/*W3: Remove Element

Difficulty: Easy

Cho mảng số nguyên nums và một số nguyên val. Xóa tất cả phần tử có giá trị bằng val khỏi nums in-place. Thứ tự các phần tử còn lại có thể thay đổi hoặc không, tùy bạn.

Trả về k, là số phần tử của nums khác val. Sau khi hàm chạy, k phần tử đầu tiên của nums phải là các phần tử khác val. Nội dung từ vị trí k trở đi không được xét.

Example 1:

Input:  nums = [3,2,2,3], val = 3
Output: k = 2, nums = [2,2,_,_]

Example 2:

Input:  nums = [0,1,2,2,3,0,4,2], val = 2
Output: k = 5, nums = [0,1,3,0,4,_,_,_]

Example 3:

Input:  nums = [], val = 1
Output: k = 0, nums = []

Constraints:

0 <= nums.length <= 100
0 <= nums[i] <= 50
0 <= val <= 100

Yêu cầu:

Không tạo mảng mới.
Time Complexity: O(n)
Space Complexity: O(1)

Signature:

java
public static int removeElement(int[] nums, int val) */
public class RemoveElement {
    public static int removeElement(int[] nums, int val){
        int left = 0;
        int right = nums.length;
        while (left < right){
            if (nums[left] == val){
                nums[left] = nums[right-1];
                right--;
            }else left++;
        }
        return right;
    }
    public static int removeElementversion2(int[] nums, int val){
        int read = 0;
        int write = 0;
        while (read <nums.length){
            if (nums[read] != val){
                nums[write] = nums[read];
                write++;
                read++;
            }else{
                read++;
            }
        }
        return write;
    }
    public static void main(String[] args) {
        
        
    }
}
