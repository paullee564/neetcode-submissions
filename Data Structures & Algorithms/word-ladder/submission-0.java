class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> seen = new HashSet<>();
        Queue<String> que = new ArrayDeque<>();

        int length = 1;
        que.offer(beginWord);
        seen.add(beginWord);

        while(!que.isEmpty()){
            int size = que.size();

            for(int i = 0; i < size; i++){
                String cur = que.poll();
                if(cur.equals(endWord)){
                    return length;
                }
                seen.add(cur);
                for(String word: wordList){
                    if(seen.contains(word)){
                        continue;
                    }
                    if(hasOneDiffChar(word, cur)){
                        que.offer(word);
                    }
                }
                
            }
            length++;
        }
        return 0;
        
    }

    public boolean hasOneDiffChar(String word1, String word2){
        int count = 0;
        for(int i = 0; i < word1.length(); i++){
            char a = word1.charAt(i);
            char b = word2.charAt(i);

            if(a != b){
                count++;
            }
        }
        if(count == 1){
            return true;
        }
        return false;
    }

}
