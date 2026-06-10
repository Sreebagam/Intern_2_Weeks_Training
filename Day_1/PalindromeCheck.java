package Day_1;

public class PalindromeCheck {

    public boolean isPalindrome(String str){

        String original = str;
        String reversed = "";

         for(int i = original.length()-1; i>=0; i--)
            {
                reversed = reversed + original.charAt(i);
            }

        if(original.equals(reversed))
            {
                return true;
            }
        else
            {
                return false;
            }
       
    }

    public static void main(String[] args) {

       PalindromeCheck pc = new PalindromeCheck();
       System.out.println("The given input is palindrome? : " + pc.isPalindrome("hello"));
       
    }

       
}
