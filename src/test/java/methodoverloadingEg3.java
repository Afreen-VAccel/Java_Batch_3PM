public class methodoverloadingEg3 {
    /* use return
    Multiply
    1. 2 interger
    2. 3 double value
    3. 2 byte

     */
public int multiply(int x ,int y){
    return x*y;
}

    public double multiply(double x ,double y, double z){
        return x*y*z;
    }

    // 3. Multiply 2 bytes
    public byte multiply(byte a, byte b) {
        return (byte)(a * b); // casting required
    }

    public static void main(String[] args) {
        methodoverloadingEg3 obj = new methodoverloadingEg3();
        int res1 = obj.multiply(2, 3);
        double res2 = obj.multiply(1.1, 1.2, 1.6);
        byte res3 = obj.multiply((byte) 5, (byte) 5);
        System.out.println(res1);
        System.out.println(res2);
        System.out.println(res3);

/*
display
1.interger
2.char
3.String
4.Double
 */
    }


}
