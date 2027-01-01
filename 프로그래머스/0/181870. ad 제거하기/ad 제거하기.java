class Solution {
    public String[] solution(String[] strArr) {
        int ct = 0;
        for(int i = 0; i < strArr.length; i++){
            if(!strArr[i].contains("ad")){
                ct++;
            }
        }
        String[] answer = new String[ct];
        ct = 0;
        for(int i = 0; i< strArr.length; i++){
            if(!strArr[i].contains("ad")){
                answer[ct++]= strArr[i];
            }
        }
        return answer;
    }
}