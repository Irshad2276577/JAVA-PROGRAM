package TWO_POINTER;

public class Palindrome {
    public static boolean isPalindrome(String str) {
        int i=0,j=str.length()-1;
        while(i<j){
            char right=str.toLowerCase().charAt(i);
            char left=str.toLowerCase().charAt(j);
            if(right!=left){
                return false;
            }
            i++;j--;
        }
        return true;
    }
    static void main(String[] args) {
        String str = "Rara";
        boolean result=Palindrome.isPalindrome(str);
        System.out.println(result);
    }
}
