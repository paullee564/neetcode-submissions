class Solution {
    public int countSubstrings(String s) {
        int count = 0;

        StringBuilder sb = new StringBuilder();

        for(char c: s.toCharArray()){
            sb.append(c + "$");
        }

        String word = sb.toString();


        for(int i = 0; i < word.length(); i++){
            int l = i; 
            int r = i;

            while(l >= 0 && r < word.length() && word.charAt(l) == word.charAt(r)){
                
                if(word.charAt(l) == '$'){
                    l--;
                    r++;
                    continue;
                }
                l--;
                r++;
                count++;
            }
        }
        return count;
        
    }
}
