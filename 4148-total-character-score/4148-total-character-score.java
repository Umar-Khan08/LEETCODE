class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int tot=0;
        for(int i=0;i<chars.length();i++){
            char ch=chars.charAt(i);
            int cnt=0;
            for(int j=0;j<word.length();j++){
                char c=word.charAt(j);
                if(c==ch){ cnt++;
                if(cnt<=limits[i]) tot+=1;
            }
            }
        }
        return tot;
    }
}