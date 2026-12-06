import java.util.*;
class Solution {
    public int solution(String binomial) {
        int answer = 0;
        int[] gap = new int[2];
        int idx = 0;
        for(int i = 0; i < binomial.length(); i++){
            if(binomial.charAt(i)== ' ' && idx <2){
                gap[idx++]= i;
            }
        }
        int[] ab= new int[2];
        ab[0]= Integer.parseInt(binomial.substring(0, gap[0]));
        ab[1]= Integer.parseInt(binomial.substring(gap[1]+1));
        char op = binomial.charAt(gap[0]+1);
        if(op == '+'){
            return ab[0]+ ab[1];
        }else if(op == '-'){
            return ab[0]- ab[1];
        }else if(op == '*'){
            return ab[0]* ab[1];
        }
        return answer;
    }
}