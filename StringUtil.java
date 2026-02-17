package week05;

public class StringUtil {
    
    public static String reverse(String s){
        StringBuilder sb = new StringBuilder(s);
        for(int i = s.length() - 1; i >= 0; i--){
            char c = s.charAt(i);
            sb.append(c);
        }
        return sb.toString();
    }

    public static String Explode(String s){
        String word = "";
        String middle = "";
        
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            middle = middle + c;
            word = word + middle;
        }
        return word;
    }
    public static String sort(String s){
        char[] c = s.toCharArray();
        java.util.Arrays.sort(c);
        return new String(c);
    }
    public static String same(String s1, String s2){
        if(s1.length() != s2.length()){
            return "false";
        }
        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();
        java.util.Arrays.sort(c1);
        java.util.Arrays.sort(c2);
        for(int i = 0; i < c1.length; i++){
            if(c1[i] != c2[i]){
                return "false";
            }
        }
        return "true";
    }
    public static String mixed(String s){
        StringBuilder sb = new StringBuilder(s);
        String[] words = s.split(" ");
        for(int i = 0; i < words.length; i++){
            char[] c = words[i].toCharArray();
            char temp = c[0];
            c[0] = c[c.length - 1];
            c[c.length - 1] = temp;
            sb.append(c);
            sb.append(" ");
        }
        return sb.toString();
    }

    public static void main(String[] args){
        String s1 = "bagye asdf";
        String s2 = "gyaeb";
        System.out.println(reverse(s1));
        System.out.println(Explode(s1));
        System.out.println(sort(s1));
        System.out.println(same(s1, s2));
        System.out.println(mixed(s1));
    }
}
