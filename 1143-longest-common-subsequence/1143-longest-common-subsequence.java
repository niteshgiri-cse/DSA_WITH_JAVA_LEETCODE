class Solution {
    public int lcs(int i,int j,StringBuilder a, StringBuilder b){
        if(i< 0 || j<0) return 0;
        if(a.charAt(i)==b.charAt(j)){
            return 1+lcs(i-1,j-1,a,b);
        }
        return Math.max(lcs(i-1,j,a,b),lcs(i,j-1,a,b));
    }
    public int longestCommonSubsequence(String text1, String text2) {
        StringBuilder a=new StringBuilder(text1);
        StringBuilder b=new StringBuilder(text2);
        int n=a.length();
        int m=b.length();
        return lcs(n-1,m-1,a,b);


    }
}