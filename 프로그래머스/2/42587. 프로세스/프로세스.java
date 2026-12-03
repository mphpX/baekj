import java.util.*;
class Solution {
    public int solution(int[] priorities, int location) {
        int ct = 1;
        int[] prior = new int[10];
        List<Integer> list = new ArrayList<>();
        Queue<Integer> deque= new ArrayDeque<>();
        for(int i = 0; i < priorities.length; i++){
            prior[priorities[i]]++;
            deque.add(i);
        }
        while(deque.size() > 0){
            int cur= deque.poll();
            int mx = 0;
            for(int i = 9; i>=0; i--){
                if(prior[i] > 0){
                    mx= i;
                    break;
                }
            }
            if(mx> priorities[cur]){
                deque.add(cur);
            }else{
                prior[priorities[cur]]--;
                if(location== cur){
                    return ct;
                }
                ct++;
            }
        }
        
        return ct;
    }
}