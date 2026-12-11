public class ContainerWithMostWater {
    public static int maxArea(int[] height){
        int left = 0;
        int right = height.length -1;
        int Vmax = 0;

        while(left <right){
            int min = Math.min(height[left], height[right]);
            int distant = right-left;
            int Vcurrent =  min*distant;
            Vmax = Math.max(Vmax, Vcurrent);
            System.out.println("Vmax hien tai la: " + Vmax);
            if (min == height[left]){
                left++;
            }else{
                right--;
            }
        }

        return Vmax;
    }
}
