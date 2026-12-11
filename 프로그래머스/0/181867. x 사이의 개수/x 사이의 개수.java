import java.util.*;
class Solution {
    public int[] solution(String myString) {
        List<Integer> arr= new ArrayList<>();
        int ct = 0;
        for(int i = 0 ; i< myString.length(); i++){
            if(myString.charAt(i)== 'x'){
                arr.add(ct);
                ct= 0;
            }else{
                ct++;
            }
        }
        if(myString.charAt(myString.length()-1) != 'x'){
            arr.add(ct);
        }else{
            arr.add(0);
        }
        int[] answer= new int[arr.size()];
        for(int i = 0; i < answer.length; i++){
            answer[i]= arr.get(i);
        }
        
        return answer;
    }
}