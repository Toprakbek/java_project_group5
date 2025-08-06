public class OddOrEven {
    public static void main(String[] args) {
        identify(5);
        identify(6);

    }


    public static void identify(int num){
        if(num%2==0){
            System.out.println(num+" is an even number");
        }else {
            System.out.println(num+" is an odd number");
        }
    }
}
