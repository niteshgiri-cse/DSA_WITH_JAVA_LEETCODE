class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(String ele: tokens){

            if(ele.equals("+")||ele.equals("-")||ele.equals("*")||ele.equals("/")){
                int b=st.pop();
                int a=st.pop();
                int val=0;
                if(ele.equals("+")){
                    val=a+b;
                }else if(ele.equals("-")){
                    val=a-b;
                }else if(ele.equals("*")){
                    val=a*b;
                }else{
                    val=a/b;
                }
                st.push(val);
            }
            
            else{
                st.push(Integer.parseInt(ele));
            }
        }
        return st.peek();
    }
}