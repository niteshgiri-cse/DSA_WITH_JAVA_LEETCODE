class Solution {
    int[][]dp;
    public int helper(StringBuilder a,int aidx, StringBuilder b, int bidx){
        if(aidx<0 || bidx<0 ) return 0;
        if(dp[aidx][bidx]!=-1) return dp[aidx][bidx];
        if(a.charAt(aidx)==b.charAt(bidx)){
            return dp[aidx][bidx]=1+helper(a,aidx-1,b,bidx-1);
        }
        return dp[aidx][bidx]=Math.max(helper(a,aidx-1,b,bidx),helper(a,aidx,b,bidx-1));
    }
    public int longestPalindromeSubseq(String s) {
        StringBuilder a=new StringBuilder(s);
        StringBuilder b=new StringBuilder(s).reverse();
        int n=s.length()-1;
        dp=new int[n+1][n+1];
        for(int[] d: dp){
            Arrays.fill(d,-1);
        }
    
         return helper(a,n,b,n);





    }
}