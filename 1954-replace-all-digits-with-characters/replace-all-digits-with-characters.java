class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                sb.append((char)(s.charAt(i-1) + (s.charAt(i)-'0')));
            }
            else {
                sb.append(ch);
            }
        }
        String s1=new String(sb);
        return s1;
    }
}