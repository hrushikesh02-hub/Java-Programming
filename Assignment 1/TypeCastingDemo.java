class TypeCastingDemo {
    public static void main(String[] args) {
        int intValue = 10;
        double doubleValue = intValue;
        double price = 9.8;
        int roundedPrice = (int) price;
        System.out.println(doubleValue);
        System.out.println(roundedPrice);
    }
}