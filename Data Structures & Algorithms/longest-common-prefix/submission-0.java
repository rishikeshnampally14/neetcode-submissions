class Solution {
    public String longestCommonPrefix(String[] str) {
        if (str.length==0){
            return "";
        }
        StringBuilder ans = new StringBuilder();
        String ref = str[0];
        int s= str.length;
        for (int i=0; i<ref.length(); i++){
            for (int j=1; j<s; j++){
                if (i >= str[j].length() || ref.charAt(i) != str[j].charAt(i)) {
                    return ans.toString();
                }
            }
            ans.append(ref.charAt(i));
        }
        return ans.toString();  
    }
}