public class Operators {


    //Ստեղծել 2 փոփոխական(int a = 8, int b = 6), տպել console -ում  հետևյալ
    public static void printActions(int a, int b) {
        System.out.println("a + b = " + (a + b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a % b = " + (a % b));
    }

    //Ստեղծել 2 փոփոխական(double c = 6.4, double d = 0.03), տպել  console -ում հետևյալը.
    public static void printActions(double c, double d) {
        System.out.println("c + d = " + (c + d));
        System.out.println("c * d = " + (c * d));
        System.out.println("c / d = " + (c / d));
        System.out.println("c - d = " + (c - d));
        System.out.println("c % d = " + (c % d));
    }

    //3․ Տպել  console -ում  հետևյալ արտահայտությունների պատասխանները`
    public static void printResult() {
        int x = 2 * ((5 + 3) * 4 - 8);
        int y = 2 * 5 + 3 * 4 - 8;

        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }

    //4․ Ստեղծել 2 փոփոխական(int e = 10,  int f = -88, boolean n1 = true), տպել console -ում  հետևյալը․
    public static void printActions(int e, int f, boolean n1) {
        System.out.println("-e = " + (-e));
        System.out.println("-f = " + (-f));
        System.out.println("+e = " + e);
        System.out.println("-e + 92 = " + (98 - e));
        System.out.println("!n1 = " + !n1);
        System.out.println("!(!n1) = " + !(!n1));
        System.out.println("e++ = " + e++);
        System.out.println("--f = " + --f);
        int x = 3;
        int y = ++x * 5 / x-- + --x;
        System.out.println("x is " + x);
        System.out.println("y is " + y);
    }

    //5․ Տպել  console -ում  հետևյալ արտահայտությունների պատասխանները`

    public static void TypeCasting(){
        int x = (int)1.0;
        System.out.println("x = " + x);
        short y = (short)1921222;
        System.out.println("y = " + y);
        System.out.print(2147483647 + 1);
        long z = (x = 3);
        System.out.println("z = " + z);
        boolean a = false;
        boolean b = (a = true);
        System.out.println(x);

    }

    //6․ Ստեղծել 2 փոփոխական(int x = 10, int y = 20), տպել console -ում  հետևյալը․
    public static void printComparison(int x, int y){
        System.out.println("x < y is " + (x < y));
        System.out.println("x <= y is " + (x <= y));
        System.out.println("x >= y is " + (x >= y));
        System.out.println("x > y is " + (x > y));
    }

    public static void swap(int a, int b) {

        //aranc 3rd popoxakan
        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
    public static void printBitwise(int a, int b){
        System.out.println("a & b = " + (a & b));
        System.out.println("a ^ b = " + (a ^ b));
        System.out.println("a | b = " + (a | b));
        System.out.println("~a = " + (~a));
        System.out.println("true || (a < 4) = " + (true || (a < 4)));
        System.out.println("(b >= 6) || (++a <= 7) = " + ((b >= 6) || (++a <= 7)));
        System.out.println("(a < b) ? a : b = " + ((a < b) ? a : b));
        System.out.println("b^b = " + (b^b));
    }

    public static void sum(int n){
        System.out.println("sum = " + ((1 + n) * n / 2));
    }

    public static void printShift() {
        System.out.println("10 << 2 = " + (10 << 2));
        System.out.println("-10 << 3 = " + (-10 << 3));
        System.out.println("20 >> 2 = " + (20 >> 2));
        System.out.println("15 >> 3 = " + (15 >> 3));
    }

    public static void multiplyByShifts(int n) {
        System.out.println("n * 8 = " + (n << 3));
        System.out.println("n * 16 = " + (n << 4));
    }

    public static void main(String[] args) {
        printActions(4,5);
        printActions(6.4,0.03);
        printResult();
        printActions(10, -88, true);
        TypeCasting();
        printComparison(10, 20);
        swap(10, 20);
        sum(100);
        printBitwise(8, 3);
        printShift();
        multiplyByShifts(8);
        /*7. Գտնե և ուղղել սխալը․

         1)  float y = 2.1f;

         2)  byte x = 5;
         byte y = 10;
         byte z = (byte)(x + y);

         3)   short x = 10;
         short y = 3;
         short z = (short) (x * y);


         4)    long x = 10;
         int y = 5;
         y = (int)(y * x);
         */
         }
}
