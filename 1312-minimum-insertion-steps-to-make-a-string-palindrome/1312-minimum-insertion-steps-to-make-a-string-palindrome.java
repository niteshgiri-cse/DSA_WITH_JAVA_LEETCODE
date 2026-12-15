class Solution {
    public int helper(StringBuilder a, int aidx,StringBuilder b,int bidx,int[][]dp){
        if(aidx<0 || bidx<0) return 0;
        if(dp[aidx][bidx]!=-1) return dp[aidx][bidx];
        if(a.charAt(aidx)==b.charAt(bidx)){
            return dp[aidx][bidx]=1+helper(a,aidx-1,b,bidx-1,dp);
        }
        return dp[aidx][bidx]=Math.max(helper(a,aidx-1,b,bidx,dp),helper(a,aidx,b,bidx-1,dp));
        
    }

    public int minInsertions(String s) {
        StringBuilder a=new StringBuilder(s);
        StringBuilder b=new StringBuilder(s).reverse();
        int n=s.length();
        int[][]dp=new int[n+1][n+1];
        for(int [] d : dp){
            Arrays.fill(d,-1);
        }
        int output=helper(a,n-1,b,n-1,dp);
        return n-output;
    }
}