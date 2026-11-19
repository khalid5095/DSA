package String;

public class DuplicateRemove {
    static void removeDuplicate(String str){
        StringBuilder result= new StringBuilder();
        for (int i=0;i<str.length(); i++){
            boolean duplicate=false;
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(i)==str.charAt(j)){
                    duplicate=true;
                    break;
                }
            }
           if (!duplicate){
               result.append(str.charAt(i));
           }
        }
        System.out.println(result);
    }

    public static void main(String[] args) {
        String str="aaabccdde";
        removeDuplicate(str);
    }
}
