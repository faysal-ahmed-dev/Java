import pkg.cardetails.Car;
import pkg.pcdetails.PC;

public class Packages {

    static void main(String[] args) {
        pkg.cardetails.Car carPkg = new Car(4, 6, "black", 23.5, 265.5);

        System.out.println(carPkg);

        pkg.pcdetails.PC pcPkg = new PC(8, 512, 15.6, "i513420H", "RTX 3050"); 

        System.out.println(pcPkg);
    }
}
