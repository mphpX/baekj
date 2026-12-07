import java.util.*;
class Solution {
    public String[] solution(String myString) {
        List<String> arr= new ArrayList<>();
        List<Integer> xidx= new ArrayList<>();
        for(int i = 0; i < myString.length(); i++){
            if(myString.charAt(i)== 'x'){
                xidx.add(i);
            }
        }
        int st = 0;
        for(int idx: xidx){
            if(st== idx){
                st++;
            }else{
                arr.add(myString.substring(st, idx));
                st=idx+1;
            }
        }
        if(xidx.get(xidx.size() -1)!= myString.length()-1){
            arr.add(myString.substring(xidx.get(xidx.size() -1)+1));
        }
        arr.sort((a, b) -> {
            return a.compareTo(b);
        });
        String[] answer = new String[arr.size()];
        int ct = 0;
        for(String str: arr){
            answer[ct++]= str;
        }
        return answer;
    }
}