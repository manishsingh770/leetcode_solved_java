class Solution {
    public String toGoatLatin(String sentence) {
        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();
        StringBuilder a = new StringBuilder();

        for(int i = 0;i<words.length;i++){
            String word = words[i];
            char ch = word.charAt(0);

            if("aeiouAEIOU".indexOf(ch)==-1){
                word = word.substring(1) + ch;
            }
            a.append("a");

            result.append(word).append("ma").append(a);
        
           if(i<words.length-1){
            result.append(" ");
           }
        }
        return result.toString();
    }
}