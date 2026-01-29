public class Calcyl {
    public double sum(){
        double n1 = Main.scanner.nextDouble();
        double n2 = Main.scanner.nextDouble();
        Main.scanner.nextLine();
        return n1 + n2;
    }
    public double dev(){
        double n1 = Main.scanner.nextDouble();
        double n2 = Main.scanner.nextDouble();
        Main.scanner.nextLine();
        return n1 - n2;
    }
    public double mult(){
        double n1 = Main.scanner.nextDouble();
        double n2 = Main.scanner.nextDouble();
        Main.scanner.nextLine();
        return n1 * n2;
    }
    public double del(){
        double n1 = Main.scanner.nextDouble();
        double n2 = Main.scanner.nextDouble();
        Main.scanner.nextLine();
        return n1 / n2;
    }
}
