public class DefaultValues {

    // Member variables (fields) without initialization
    byte byteValue;
    short shortValue;
    int intValue;
    long longValue;
    float floatValue;
    double doubleValue;
    char charValue;
    boolean booleanValue;

    public static void main(String[] args) {

        // Creating an object of the class
        DefaultValues obj = new DefaultValues();

        // Printing default values
        System.out.println("Default byte value: " + obj.byteValue);
        System.out.println("Default short value: " + obj.shortValue);
        System.out.println("Default int value: " + obj.intValue);
        System.out.println("Default long value: " + obj.longValue);
        System.out.println("Default float value: " + obj.floatValue);
        System.out.println("Default double value: " + obj.doubleValue);
        System.out.println("Default char value: " + obj.charValue);
        System.out.println("Default boolean value: " + obj.booleanValue);
    }
}

/*
This works because member variables (instance variables) automatically
receive default values when an object is created.

This would NOT work for local variables inside methods because
Java requires local variables to be explicitly initialized
before they are used. Otherwise, the program will give a
compile-time error.
*/