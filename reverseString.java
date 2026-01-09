// Reverse String

class Main {
    public static void main(String[] args){

        String output = reverseString("company");

        System.out.println(output);
    }

    // Function for Reverse String
    static String reverseString(String s){
        String reversed = "";
        for (int i = s.length() -1; i >= 0; i--){
            reversed += s.charAt(i);
        }
        return reversed;
    }
}