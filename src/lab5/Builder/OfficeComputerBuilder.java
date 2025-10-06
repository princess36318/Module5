package lab5.Builder;

public class OfficeComputerBuilder implements IComputerBuilder {
    private Computer computer = new Computer();

    public void setCPU() { computer.setCPU("Intel i3"); }
    public void setRAM() { computer.setRAM("8GB"); }
    public void setStorage() { computer.setStorage("1TB HDD"); }
    public void setGPU() { computer.setGPU("Integrated"); }
    public void setOS() { computer.setOS("Windows 10"); }
    public void setPowerSupply() { computer.setPowerSupply("450W"); } //новое
    public Computer getComputer() { return computer; }
}

