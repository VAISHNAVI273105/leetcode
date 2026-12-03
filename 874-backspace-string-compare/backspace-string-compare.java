class Solution {
    public boolean backspaceCompare(String s, String t) {

        StringBuilder sb = new StringBuilder();
        StringBuilder tb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) != '#') {
                sb.append(s.charAt(i));
            }
            else if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
        }

        for (int j = 0; j < t.length(); j++) {

            if (t.charAt(j) != '#') {
                tb.append(t.charAt(j));
            }
            else if (tb.length() > 0) {
                tb.deleteCharAt(tb.length() - 1);
            }
        }

        return sb.toString().equals(tb.toString());
    }
}