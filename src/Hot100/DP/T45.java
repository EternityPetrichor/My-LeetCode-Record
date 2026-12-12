package Hot100.DP;

import java.util.Arrays;

public class T45 {
    public static void main(String[] args) {
        System.out.println(jump(new int[]{2,3,1,1,4}));
        System.out.println(jump(new int[]{2,3,0,1,4}));
        System.out.println(jump(new int[]{1,1,2,1,1}));
        System.out.println(jump(new int[]{2,1}));

        System.out.println(jump1(new int[]{2,3,1,1,4}));
        System.out.println(jump1(new int[]{2,3,0,1,4}));
        System.out.println(jump1(new int[]{1,1,2,1,1}));
        System.out.println(jump1(new int[]{2,1}));
    }

    /*
    * 贪心
    * */
    public static int jump(int[] nums) {
        int fasterEnd = nums[0];
        int stepCount = 0;
        int currentEnd = nums[0];
        for (int i = 1; i < nums.length; i++) {
            fasterEnd = Math.max(fasterEnd, i+nums[i]);
            if (currentEnd == i || i+1==nums.length){
                stepCount ++;
                currentEnd = fasterEnd;
            }
        }
        return stepCount;
    }

    /*
     * 动态规划
     * */
    public static int jump1(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (j + nums[j] >= i){
                    dp[i] = Math.min(dp[i], dp[j] + 1);
                }
            }
        }

        return dp[nums.length - 1];
    }

}
