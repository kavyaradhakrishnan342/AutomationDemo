package OopsPg;

// Parent Interface
interface TVRemote {
    void powerOn();
    void powerOff();
}

// Child Interface inheriting TVRemote
interface SmartRemote extends TVRemote {
    void browseApps();
}

// Class implementing SmartRemote
class TV implements SmartRemote {

    @Override
    public void powerOn() {
        System.out.println("TV is ON");
    }

    @Override
    public void powerOff() {
        System.out.println("TV is OFF");
    }

    @Override
    public void browseApps() {
        System.out.println("Browsing smart TV apps");
    }
}

// Main class
public class TvInterfacePg {

    public static void main(String[] args) {

        TV ob = new TV();
        ob.powerOn();
        ob.browseApps();
        ob.powerOff();
    }
}
