public class Main {
    public static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        Calcyl calcul = new Calcul();
        System.out.println("Hello user");
        while(true){
            System.out.println("+ \n - \n * \n /");
            String firstFlag = scanner.nextLine();
            switch(firstFlag){
                case "+" -> Calcul.sum();
                case "-" -> Calcul.dev();
                case "*" -> Calcul.mult();
                case "/" -> Calcul.del();
                default -> System.exit(0);
            }
        }
    }
}