package lab5.Builder;

public interface IComputerBuilder {
    void setCPU();
    void setRAM();
    void setStorage();
    void setGPU();
    void setOS();
    void setPowerSupply(); // 🔹 Новый метод
    Computer getComputer();
}
