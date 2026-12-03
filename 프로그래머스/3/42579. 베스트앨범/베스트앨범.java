import java.util.*;
class Solution {
    public int[] solution(String[] genres, int[] plays) {
        Map<String, Queue<int[]>> map = new HashMap<>();
        Map<String, Integer> plus = new HashMap<>();
        for(int i = 0; i < genres.length; i++){
            if(!map.containsKey(genres[i])){
                map.put(genres[i], new PriorityQueue<>(
                    (a, b) -> {
                        if(a[1]!= b[1]){
                            return Integer.compare(b[1], a[1]);
                        }
                        return Integer.compare(a[0], b[0]);}));
            }
            map.get(genres[i]).offer(new int[] {i, plays[i]});
            plus.put(genres[i], plus.getOrDefault(genres[i], 0) + plays[i]);
        }
        String[] genre = new String[map.keySet().size()];
        int ct = 0;
        for(String str: map.keySet()){
            genre[ct++]= str;
        }
        List<int[]> arr= new ArrayList<>();
        for(int i = 0; i < map.keySet().size(); i++){
            arr.add(new int[]{i, plus.get(genre[i])});
        }
        arr.sort((a, b) -> {
            return Integer.compare(b[1], a[1]);
        });
        Map<Integer, Integer> records= new HashMap<>();
        ct = 0;
        for(int i = 0; i < map.keySet().size(); i++){
            String g = genre[arr.get(i)[0]];
            int x= Math.min(2, map.get(g).size());
            for(int j = 0; j < x; j++){
                int[] mapValue = map.get(g).poll();
                records.put(mapValue[0], ct++);
            }
        }
        int[] answer = new int[ct];
        for(int x: records.keySet()){
            answer[records.get(x)] = x;
        }
        return answer;
    }
}