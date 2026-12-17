class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        for(int x:asteroids){
            if(x>=0){
                st.push(x);
            }
            else{
                boolean alive=true;
            
            while(alive && !st.isEmpty() && st.peek() > 0) {

              if(st.peek() < Math.abs(x)) {
                   st.pop();
                }
               else if(st.peek() == Math.abs(x)) {
                  st.pop();
                  alive=false;
                }
              else {
                  alive=false;
            }
            }
            if(alive) st.push(x);
            }
        }
       int[] ans = new int[st.size()];

for(int i = 0; i < st.size(); i++) {
    ans[i] = st.get(i);
}
    return ans;
    }
}