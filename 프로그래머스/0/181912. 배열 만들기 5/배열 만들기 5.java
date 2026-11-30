import java.util.*;
class Solution {
    public int[] solution(String[] intStrs, int k, int s, int l) {
        List<Integer> arr = new ArrayList<>();
        for(String str : intStrs){
            int cur= Integer.parseInt(str.substring(s, s+l));
            if(cur > k){
                arr.add(cur);    
            }
        }
        int[] answer = new int[arr.size()];
        int ct=0;
        for(int i : arr){
            answer[ct++]= i;
        }
        return answer;
    }
}