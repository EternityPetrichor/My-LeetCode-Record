package Hot100.DP;

import java.util.Arrays;

public class T55 {
    public static void main(String[] args) {
        System.out.println(canJump(new int[]{2,3,1,1,4}));
        System.out.println(canJump(new int[]{3,2,1,0,4}));
        System.out.println(canJump1(new int[]{2,3,1,1,4}));
        System.out.println(canJump1(new int[]{3,2,1,0,4}));
        System.out.println(canJump1(new int[]{0}));
    }

    /*
    * 贪心
    * */
    public static boolean canJump(int[] nums) {
        int fasterEnd = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (i > fasterEnd)
                return false;
            fasterEnd = Math.max(fasterEnd, i + nums[i]);
            if (fasterEnd >= nums.length-1)
                return true;
        }

        return true;
    }

    /*
     * 动态规划
     * */
    public static boolean canJump1(int[] nums) {
        boolean[] dp = new boolean[nums.length];
        Arrays.fill(dp, false);
        dp[0] = true;
        for (int i = 1; i < dp.length; i++) {
            for (int j = 0; j < i; j++) {
                if ((nums[j] + j >= i) && dp[j]){
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[nums.length - 1];
    }
}
