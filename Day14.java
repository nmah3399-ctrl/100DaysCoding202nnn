public class Main {
    public static void main(String[] args) {
      
    String strInt = "128" ;
    String strDouble = "2.45";
    String strLong = "25336";
    String strFloat = "2.37";
        
    int angkaInt = Integer.parseInt(strInt);
    System.out.println("int: " + angkaInt);
    
    double angkaDouble = Double.parseDouble(strDouble);
    System.out.println("double: " + angkaDouble);
        
    long angkaLong = Long.parseLong(strLong);
    System.out.println("long: " + angkaLong);
    
    float angkaFloat = Float.parseFloat(strFloat);
    System.out.println("float: " + angkaFloat);
    }
    
}
