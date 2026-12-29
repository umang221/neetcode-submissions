class Solution {
    public String longestCommonPrefix(String[] strs) {

        if (strs.length == 0) return "";

        String minstr = strs[0];

        // Find shortest string
        for (int i = 1; i < strs.length; i++) {
            if (strs[i].length() < minstr.length()) {
                minstr = strs[i];
            }
        }

        StringBuilder ans = new StringBuilder();

        // Compare each character of shortest string
        for (int i = 0; i < minstr.length(); i++) {

            char ch = minstr.charAt(i);

            for (int j = 0; j < strs.length; j++) {

                if (strs[j].charAt(i) != ch) {
                    return ans.toString();
                }
            }

            ans.append(ch);
        }

        return ans.toString();
    }
}