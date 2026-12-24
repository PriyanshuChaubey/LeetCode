class Solution {
    public String removeOccurrences(String s, String part) {
        // int idx = s.indexOf(part);
        // while(s.indexOf(part) != -1){
        //     s = s.substring(0, idx) + s.substring(idx + part.length());
        //     idx = s.indexOf(part);
        // }
        // return s;

        // StringBuilder sb = new StringBuilder(s);
        // while(sb.indexOf(part) != -1){
        //     int idx = sb.indexOf(part);
        //     sb.delete(idx, idx+part.length());
        // }
        // return sb.toString();

        StringBuilder sb=new StringBuilder(s);
        int n=s.length();
        while(sb.indexOf(part)!=-1){
            int index=sb.indexOf(part);
            sb.delete(index,index+part.length());
        }
        return sb.toString();
    }
}