public class SringDemo {
    public static void main(String args[]){
        String s1 = "HELLO java s1";
        String s2 = new String();
        String s3 = new String("Hello s3");
        String s4 = "Hello s4";
        String s5 = new String("hello s5");
        String s6 = "Hello s6";
        String s8 = new String("JaVaClaSs");
        String s7 = s8.substring(0,3);

        System.out.println(s1.isEmpty());
        System.out.println(s2.isEmpty());
        System.out.println(s1.isEmpty());
        System.out.println(s3.charAt(2));
        
        
        System.out.println();
        System.out.println();

        System.out.println(s3.concat(s1));
        System.out.println(s3);
        System.out.println(s1);

        if(s3==s5){
            System.out.println("yes s3==s5");
        }
        else{
            System.out.println("No s3==s5");
        }
        if(s3.equals(s5)){
            System.out.println("yes s3 equal s5");
        }
        else{
            System.out.println("no s3 not equal s5");
        }

        System.out.println(s7);
        System.out.println(s1);

        s1 = s1.substring(5,13);
        System.out.println("new s1 "+s1);
        System.out.println(s8.toLowerCase());
        System.out.println(s4 + s6);

    }
}
