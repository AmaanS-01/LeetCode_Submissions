class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Stack<Integer> st=new Stack<>();
        for(int i=sandwiches.length-1;i>=0;i--){
            st.push(sandwiches[i]);
        }
        Queue<Integer> queue=new ArrayDeque<>();
        for(int s:students){
            queue.offer(s);
        }
        int count=0;
        while(count<queue.size()){
            int s=queue.poll();
            if(s==st.peek()){
                st.pop();
                count=0;
            }
            else{
                count++;
                queue.offer(s);
            }
        }
        return queue.size();
    }
       
    }
