package Models;

public class Mobile {
    private String name;
    private String price;
    private String battery;
    private String ram;
    private String rom;
    private String display;
    private String camera;
    private String processor;
    private String warranty;

    public Mobile(String name, String price, String battery, String ram, String rom, String display) {
        this.name = name;
        this.price = price;
        this.battery = battery;
        this.ram = ram;
        this.rom = rom;
        this.display = display;
        this.camera = "N/A";
        this.processor = "N/A";
        this.warranty = "N/A";
    }

    public String getName() { 
        return name;
     }
    public void setName(String name) {
        this.name = name;
    }

    public String getPrice() {
        return price;
    }
    public void setPrice(String price) {
        this.price = price;
    }

    public String getBattery() {
        return battery;
    }
    public void setBattery(String battery) {
        this.battery = battery;
    }

    public String getRam() {
        return ram;
    }
    public void setRam(String ram) {
        this.ram = ram;
    }

    public String getRom() {
        return rom;
    }
    public void setRom(String rom) {
        this.rom = rom;
    }

    public String getDisplay() {
        return display;
    }
    public void setDisplay(String display) {
        this.display = display;
    }

    public String getCamera() {
        return camera;
    }
    public void setCamera(String camera) {
        this.camera = camera;
    }

    public String getProcessor() {
        return processor;
    }
    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public String getWarranty() {
        return warranty;
    }
    public void setWarranty(String warranty) {
        this.warranty = warranty;
    }

    @Override
    public String toString() {
        return "Mobile{name='" + name + "', price='" + price + "', ram='" + ram +
                "', rom='" + rom + "', battery='" + battery + "', display='" + display +
                "', camera='" + camera + "', processor='" + processor +
                "', warranty='" + warranty + "'}";
    }
}