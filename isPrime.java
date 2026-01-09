class Main{
    public static void main(String[] args){

        int n = 43;
        boolean output = isPrime(n);

        System.out.println(output);
    }

    // Function to check prime Number
    static boolean isPrime(int n){

        if(n <= 1){
            return false;
        }
        for(int i = 2; i <= n/2; i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }
}