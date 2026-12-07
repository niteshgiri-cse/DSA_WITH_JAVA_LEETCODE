class Solution {
    public boolean isValid(String ans){
        Stack<Character> st=new Stack<>();
        for(int i=0;i<ans.length();i++){
            char ch=ans. charAt(i);
            if(ch=='('){
                st.push(ch);
            } else{
                if(st.isEmpty()) return false;
                else st.pop();
            }
        }
        return st.isEmpty();
    }
    public void helper(int n,String ans,List<String> ls){
        if(ans.length()==n*2){
            if(isValid(ans)){
                ls.add(ans);
            }
            return;
        }
        helper(n,ans+"(",ls);
        helper(n,ans+")",ls);

    }
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
        helper(n,"",ans);
        return ans;
    }
}