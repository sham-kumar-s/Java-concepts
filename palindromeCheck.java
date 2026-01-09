// Palindrome Check

class Main {
    public static void main(String[] args){

        String str = "madam";
        boolean result = isPalindrome(str);

        System.out.println(result);
    }

    // Function for Palindrome Check
    static boolean isPalindrome(String s){
        int i = 0;
        int j = s.length() - 1;

        while(i < j){
            if (s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}