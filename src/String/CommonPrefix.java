package String;

public class CommonPrefix {
    //another approach
    static String common(String [] str){
        for (int i = 0; i < str[0].length(); i++) {
            char ch=str[0].charAt(i);
            for (int j = 1; j <str.length ; j++) {
                if (i>=str[j].length() || str[j].charAt(i) !=ch){
                    return str[0].substring(0,i);
                }
            }
        }
        return str[0];
    }
    static String commonPrefix(String[]str){
        String prefix=str[0];
        for (int i=0; i<str.length;i++){
            while (!str[i].startsWith(prefix)){
                prefix=prefix.substring(0,prefix.length()-1);
                if (prefix.isEmpty()){
                    return "";
                }
            }
        }
        return "Common Prefix is: "+prefix;
    }

    public static void main(String[] args) {
        String [] str={"flower","flowerrable","floght"};
        System.out.println(commonPrefix(str));
        System.out.println(common(str));
    }
}
