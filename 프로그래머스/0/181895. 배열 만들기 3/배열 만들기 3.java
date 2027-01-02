import java.util.*;
class Solution {
    public int[] solution(int[] arr, int[][] intervals) {
        List<Integer> ans_list = new ArrayList<>();
        
        for(int i = 0; i < intervals.length; i++){
            int st = intervals[i][0];
            int ed = intervals[i][1];
            for(int j = st; j <= ed; j++){
                ans_list.add(arr[j]);
            }
        }
        int[] answer= new int[ans_list.size()];
        for(int i = 0; i < ans_list.size(); i++){
            answer[i]= ans_list.get(i);
        }
        
        return answer;
    }
}