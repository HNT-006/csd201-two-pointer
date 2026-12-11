public class TwoSumII {
    public static int[] twoSum(int[] nums, int target){
        int left = 0;
        int right = nums.length-1;
        int[] res = new int[2];
        while (left <right){
            int sum = nums[left] + nums[right];
            if (sum == target){
                res[0] = left;
                res[1] = right;
                return res;
            }else if (sum > target){
                right--;
                continue;
            }else if (sum < target){
                left++;
                continue;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        int[] nums = {2,6,7,9};
        int[] nums1 = {-1, 0};
        int[] nums2 = {2, 7, 11, 15};
        int[] nums3 = {2,3,4};

        int[] res = twoSum(nums1, 5) ;
        for (int i: res){
            System.out.println(i);
        }
    }
}
