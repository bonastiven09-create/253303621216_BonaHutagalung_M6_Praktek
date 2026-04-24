public class MainHub {
    public static void main(String[] args) {

        // ── UPCASTING ────────────────────────────────────────────────────
        // Objek SmartLamp disimpan dalam wadah SmartDevice (tipe induk).
        // Legal karena SmartLamp IS-A SmartDevice.
        // Konsekuensi: wadah SmartDevice hanya "melihat" method milik SmartDevice,
        // sehingga connectWifi() dari Connectable tidak dapat dipanggil langsung.
        SmartDevice device = new SmartLamp("192.168.1.10");

        // Memanggil turnOn() — tersedia di wadah SmartDevice, polimorfisme bekerja
        device.turnOn();

        // ── DOWNCASTING ──────────────────────────────────────────────────
        // Mengonversi wadah SmartDevice kembali ke tipe Connectable
        // agar method connectWifi() menjadi dapat diakses.
        // Ini aman karena objek aslinya adalah SmartLamp yang implements Connectable.
        // Tanpa Downcasting ini, compiler akan menolak: "cannot find symbol connectWifi()"
        Connectable connectable = (Connectable) device;
        connectable.connectWifi();
    }
}
