package lab5.Builder;
public class Computer {
    private String CPU;
    private String RAM;
    private String storage;
    private String GPU;
    private String OS;
    private String powerSupply; // 🔹 Новое поле — блок питания

    // Сеттеры
    public void setCPU(String CPU) { this.CPU = CPU; }
    public void setRAM(String RAM) { this.RAM = RAM; }
    public void setStorage(String storage) { this.storage = storage; }
    public void setGPU(String GPU) { this.GPU = GPU; }
    public void setOS(String OS) { this.OS = OS; }
    public void setPowerSupply(String powerSupply) { this.powerSupply = powerSupply; }

    @Override
    public String toString() {
        return "Компьютер:\n" + "CPU: " + CPU + "\n" + "RAM: " + RAM + "\n" + "Накопитель: " + storage + "\n" +
                "GPU: " + GPU + "\n" + "ОС: " + OS + "\n" + "Блок питания: " + powerSupply + "\n";
    }
}

