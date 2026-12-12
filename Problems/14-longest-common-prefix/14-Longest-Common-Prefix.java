class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        StringBuilder result = new StringBuilder();

        Arrays.sort(strs);
        
        //first string extract
        char[] first =strs[0].toCharArray();

        //last string extract
        char[] last = strs[strs.length-1].toCharArray();

        for(int i=0;i<first.length;i++){

            if(first[i] !=last[i]){

                break;

            }
             result.append(first[i]);
          
        }
          return result.toString();
    }
}