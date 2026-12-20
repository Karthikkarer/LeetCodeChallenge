class Solution {
    public int climbStairs(int n) {
        int prev1=1;
        int prev2=1;
        int current=1;
        for (int i =2;i<=n;i++)
        {
            current=prev1+prev2;
            prev1=prev2;
            prev2=current;
        }
        return current;
        
    }
}