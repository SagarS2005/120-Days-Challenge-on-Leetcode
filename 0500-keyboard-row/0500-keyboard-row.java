class Solution {
    public String[] findWords(String[] words) {
        ArrayList<String> ans = new ArrayList<>();

        String first = "qwertyuiop";
        String second ="asdfghjkl";
        String third="zxcvbnm";

        for(String i : words){
            if(isInRow(i, first) || isInRow(i, second) || isInRow(i, third)){
                ans.add(i);
            }
        }
        return ans.toArray(new String[0]);
    }

    private boolean isInRow(String str, String row){
        for(char c : str.toCharArray()){
            if(row.indexOf(Character.toLowerCase(c)) == -1){
                return false;
            }
        }
        return true;
    }
}