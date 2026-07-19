class Calculator
{
    void Add(int a, int b)
    {
        System.out.println("Sum of two numbers: " + (a + b));
    }
    void Add(int a, int b, int c)
    {
        System.out.println("Sum of three numbers: " + (a + b + c));
    }
}
public class Calculator_poly{
    public static void main(String args[])
    {
        Calculator c = new Calculator();

        c.Add(5,6);
        c.Add(3,4,5);
    }
}
