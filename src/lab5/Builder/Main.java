package lab5.Builder;

public class Main {
    public static void main(String[] args) {
        IComputerBuilder officeBuilder = new OfficeComputerBuilder();
        ComputerDirector director = new ComputerDirector(officeBuilder);
        director.constructComputer();
        Computer officePC = director.getComputer();
        System.out.println(officePC);

        System.out.println("------------------------------");
        IComputerBuilder gamingBuilder = new GamingComputerBuilder();
        director = new ComputerDirector(gamingBuilder);
        director.constructComputer();
        Computer gamingPC = director.getComputer();
        System.out.println(gamingPC);
    }
}
