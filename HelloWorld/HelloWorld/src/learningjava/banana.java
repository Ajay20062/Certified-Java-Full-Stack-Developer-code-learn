package learningjava;

public class banana {
    /*
     * switch(value/expression){
     * case value1:
     * //statements
     * break;
     * case value2:
     * //statements
     * break;
     * case value3:
     * //statements
     * break;
     * default:
     * //statements
     */
    public static void main(String[] args) {
        String name;

        name = "Laxmish";
        switch (name) {
            case "Laxmish" -> System.out.println("Hello, Laxmish!");
            case "Anjali" -> System.out.println("Hello, Anjali!");
            case "Shreesha" -> System.out.println("Hello, Shreesha!");
            default -> System.out.println("Hello, guest!");
        }
    }
}
