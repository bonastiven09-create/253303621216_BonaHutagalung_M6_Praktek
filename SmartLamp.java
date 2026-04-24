// Kelas konkret SmartLamp
// IS-A SmartDevice (extends) && CAN-DO Connectable (implements)
// Urutan: extends dulu, baru implements — wajib sesuai aturan Java
public class SmartLamp extends SmartDevice implements Connectable {

    // Constructor — meneruskan ipAddress ke constructor SmartDevice (parent)
    public SmartLamp(String ipAddress) {
        super(ipAddress);
    }

    // ── HUTANG 1: dari abstract method SmartDevice ──────────────────────
    @Override
    public void turnOn() {
        System.out.println("Lampu menyala terang dengan IP " + ipAddress);
    }

    // ── HUTANG 2: dari Interface Connectable ────────────────────────────
    @Override
    public void connectWifi() {
        System.out.println("Lampu terhubung ke WiFi rumah");
    }
}
