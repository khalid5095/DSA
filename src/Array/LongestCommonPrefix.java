package Array;

public class LongestCommonPrefix {
    public static String longestCommonPrefix(String [] str){
        String prefix=str[0];
        for (int i=1;i<str.length;i++){
            while (!str[i].startsWith(prefix)) {
                prefix=prefix.substring(0,prefix.length()-1);
                if (prefix.isEmpty())
                    return "";
            }
        }
        return prefix;
    }

    public static void main(String[] args) {
        String [] str={"internet","interview","intermidiate"};
        System.out.println("Longest Common Prefix: "+longestCommonPrefix(str));
    }
}
