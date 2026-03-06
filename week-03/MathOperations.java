public class MathOperations
{
    public static void main(String[] args) {
        //arithemtic operators demonstration
        int a=16, b=4;
        System.out.println("addition a+b= " + (a+b));
        System.out.println("subtraction a-b= " + (a-b));
        System.out.println("multiplication a*b= " + (a*b));
        System.out.println("division a/b= " + (a/b));
        System.out.println("remainder a%b= " + (a%b));
        
        //unary operators
        int x=10;
        System.out.println("orginal value is x=" + x);
        System.out.println("post increment (x++),value of x= " + (x++));
        System.out.println("pre increment ++x, value of x=" + (++x));
        
        //assignment operators...
        int y=30;
        System.out.println("to add and assign i.e y+=2" + (x+=2));
        System.out.println("to subtract and assign i.e y-=2" + (y-=2));
        System.out.println("to multiply and assign i.e y*=4" + (y*=4));
        System.out.println("to divide and assign value i.e y/=6 " + (y/=6));
        System.out.println("to modulus and asssign valueee i.e y%=2" + (y%=2));
        
        // relational operators
        int m = 5, n = 10;
        System.out.println("p == q : " + (m == n));
        System.out.println("p != q : " + (m != n));
        System.out.println("p > q : " + (m > n));
        System.out.println("p < q : " + (m < n));
        System.out.println("p >= q : " + (m >= n));
        System.out.println("p <= q : " + (m <= n));

        // Logical Operators
        boolean condition1 = true, condition2 = false;
        System.out.println("condition1 && condition2 : " + (condition1 && condition2));
        System.out.println("cond1iton1 || condition2 : " + (condition1 || condition2));
        System.out.println("!condition1 : " + (!condition1));

        // Ternary Operator
        int j = 50, p = 16;
        int myax = (j > p) ? j : p;
        System.out.println("Maximum value = " + myax);
    }
}