public class PC {

    int ram;
    int ssd;
    double displaySize;
    String processor;
    String gpu;

    public PC(int ram, int ssd, double displaySize, String processor, String gpu) {
        this.ram = ram;
        this.ssd = ssd;
        this.displaySize = displaySize;
        this.processor = processor;
        this.gpu = gpu;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("PC{");
        sb.append("ram=").append(ram);
        sb.append(", ssd=").append(ssd);
        sb.append(", displaySize=").append(displaySize);
        sb.append(", processor='").append(processor).append('\'');
        sb.append(", gpu='").append(gpu).append('\'');
        sb.append('}');
        return sb.toString();
    }

    static void main(String[] args) {
         PC victus = new PC(8, 512, 15.6, "i513420H", "RTX 3050");

        System.out.println(victus.toString());

    }
}