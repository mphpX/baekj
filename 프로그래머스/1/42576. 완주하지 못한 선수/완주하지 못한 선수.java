import java.util.*;
class Solution {
    public String solution(String[] participant, String[] completion) {
        Map<String, Integer> mp = new HashMap<>();
        for(int i = 0; i< participant.length; i++){
            mp.put(participant[i], mp.getOrDefault(participant[i], 0) + 1);
        }
        for(int i = 0; i< completion.length; i++){
            mp.put(completion[i], mp.getOrDefault(completion[i], 0) + 1);
        }
        for(String s: mp.keySet()){
            if(mp.get(s) % 2 == 1){
                return s;
            }
        }
        return "";
    }
}