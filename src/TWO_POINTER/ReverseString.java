package TWO_POINTER;

public class ReverseString {
    public static void reverseString(char[] s) {
        int i=0,j=s.length-1;
        while(i<j){
            char temp=s[i];
            s[i]=s[j];
            s[j]=temp;
            i=i+1;
            j=j-1;
        }
        System.out.println(s);
}
    static void main() {
        char[] s = {'s','e','l','l','o'};
        ReverseString.reverseString(s);
    }
}
