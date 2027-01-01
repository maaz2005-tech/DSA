class Solution {
    class Info implements Comparable<Info>{
        char ch;
        int count;
        public Info(char ch,int c){
            this.ch=ch;
            this.count=c;
        }
        @Override
        public int compareTo(Info i){
            return i.count-this.count;
        }
    }
    public String frequencySort(String s) {
        Map<Character,Info> map=new HashMap<>();
        PriorityQueue<Info> pq=new PriorityQueue<>();
        for(char ch:s.toCharArray()){
            map.putIfAbsent(ch,new Info(ch,0));
            Info i=map.get(ch);
            pq.remove(i);
            i.count++;
            pq.add(i);
        }
        StringBuilder sb=new StringBuilder();
        while(!pq.isEmpty()){
            Info i=pq.remove();
            sb.append(String.valueOf(i.ch).repeat(i.count));
        }
        return sb.toString();
    }
}