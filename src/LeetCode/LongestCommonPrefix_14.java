package LeetCode;

public class LongestCommonPrefix_14 {
    static String longestCommonPrefix(String[] str) {
        if (str==null || str.length==0){
            return null;
        }
        String longestCommonPrefix="";
        for (int i=0; i<str[0].length();i++){
            String common=str[0].substring(0,i+1);
            for (int j = 1; j <str.length ; j++) {
                if (!str[j].startsWith(common))
                    return longestCommonPrefix;
            }
            longestCommonPrefix=common;
        }
        return longestCommonPrefix;
    }

    public static void main(String[] args) {
        String[] strs={"internt","interview","introvert"};
        System.out.println("Longest Common Prefix: "+longestCommonPrefix(strs));
    }
}
