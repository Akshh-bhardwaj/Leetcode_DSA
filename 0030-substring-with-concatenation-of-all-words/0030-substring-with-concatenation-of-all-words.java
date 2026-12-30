class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer>result =new ArrayList<>();
        if(words.length ==0){
            return result;
        }
        int wordLen =words[0].length();
        int totalWords = words.length;

        //store req word fre
        Map<String, Integer >wordCount = new HashMap<>();
        for (String word :words){
            wordCount.put(word,wordCount.getOrDefault(word,0)+1);    
        }
        //possible offset 
        for(int i =0;i<wordLen;i++){
            int left= i;
            int count =0;
            Map<String,Integer> seen = new HashMap<>();
            for(int right =i;
            right+wordLen<=s.length();
            right +=wordLen){
               //extract incoming word 
               String word =s.substring(right,right + wordLen) ;
               if(wordCount.containsKey(word)){
                seen.put(word,seen.getOrDefault(word,0) +1);
                count++;
                //shrink window if word appears too many times
                while(seen.get(word) > wordCount.get(word)){
                    String leftWord= 
                    s.substring(left,left+wordLen);
                 
                    seen.put(leftWord,seen.get(leftWord)-1);
                    left+=wordLen;
                    count--;
                }
                if(count==totalWords){
                    result.add(left);
                }
               }
               else{
                seen.clear();
                count =0;
                left=right+wordLen;
               }
            }
        }
        return result;
    }
}