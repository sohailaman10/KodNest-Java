import java.util.Scanner;

public class UserInput {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        //byte value
        System.out.println("Enter byte value : ");
        byte a = sc.nextByte();
        System.out.println("Byte value is : " + a);

        //short value
        System.out.println("Enyter short value : ");
        short b = sc.nextShort();
        System.out .println("short value is : " + b);

        //int value
        System.out.println("Enter int value : ");
        int c = sc.nextInt();
        System.out.println("integer value is : " + c);

        //long value
        System.out.println("Enter long value : ");
        long d = sc.nextLong();
        System.out.println("Long value is : " + d);

        //float value
        System.out.println("Enter flaot value : ");
        float e = sc.nextFloat();
        System.out.println("Float value is : " + e);

        //double value
        System.out.println("Enter double value : ");
        double f = sc.nextDouble();
        System.out.println("Double value is : " + f);

        //boolean value
        System.out.println("Enter boolean value : ");
        boolean g = sc.nextBoolean();
        System.out.println("Boolean value is : " + g);

        sc.close();
    }
}
