public class Student {
    String name;
   public static <T extends Number> Number add(T a, T b) {
    return a.doubleValue() + b.doubleValue();  // ✅ Works!
}

// Usage
public static void main(String[] args) {
    Number sum1 = add(5, 10);           // 15.0
Number sum2 = add(5.5, 10.2);       // 15.7
System.out.println(sum1.doubleValue()+sum2.doubleValue());
Double vis=new Double(2);
}



}
