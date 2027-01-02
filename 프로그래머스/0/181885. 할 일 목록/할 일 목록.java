class Solution {
    public String[] solution(String[] todo_list, boolean[] finished) {
        int ct = 0;
        for(int i = 0; i < todo_list.length; i++){
            if(!finished[i]){
                ct++;
            }
        }
        String[] answer = new String[ct];
        ct = 0;
        for(int i = 0; i < todo_list.length; i++){
            if(!finished[i]){
                answer[ct++]= todo_list[i];
            }
        }
        return answer;
    }
}