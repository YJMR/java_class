public class logical_bitwise {
    public static void main(String args[]){
        /*logical operators
        and (&&) ,or(||),not(!) */
        // int n1 =3;
        // int n2 = 10;
        // int n3 = 8;
        // int n4 = 2;
        // boolean result3 = n1<n2 && n3>n4;
        // boolean result4 = n1>n2 || n3>n4;
        // System.out.println(result3);
        // System.out.println(result4);


        //bitwise orepator//

        //and(&),or(|),xor(^),leftshift (<<),rightshift(>>);
        //un signed leftshift(<<<),un signed rightshift(>>>)

        System.out.println(3&4);
        System.out.println(8&7);
        int num4 = 4;
        int num5 = 10;
        //int result5 = num4^num5;
        int result5=num4<<1;
        String binary= Integer.toBinaryString(result5);
        System.out.println(binary);
        
    }
    
}
