class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st=new Stack<>();
        for(String ele: operations){
            if(ele.equals("+")){
                int a=st.pop();
                int b=st.peek();
                st.push(a);
                st.push(a+b);
            }else if(ele.equals("D")){
                int a=st.peek();
                st.push(a*2);
            }else if(ele.equals("C")){
                st.pop();
            }else{
                st.push(Integer.parseInt(ele));
            }
        }
        int sum=0;
        while(!st.isEmpty()){
            sum+=st.pop();
        }
        return sum;
    }
}