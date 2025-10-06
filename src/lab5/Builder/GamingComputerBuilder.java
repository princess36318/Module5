package lab5.Builder;

public class GamingComputerBuilder implements IComputerBuilder {
    private Computer computer = new Computer();

    public void setCPU() { computer.setCPU("Intel i9"); }
    public void setRAM() { computer.setRAM("32GB"); }
    public void setStorage() { computer.setStorage("1TB SSD"); }
    public void setGPU() { computer.setGPU("NVIDIA RTX 3080"); }
    public void setOS() { computer.setOS("Windows 11"); }
    public void setPowerSupply() { computer.setPowerSupply("850W"); }
    public Computer getComputer() { return computer; }
}
