// Interface — kontrak CAN-DO untuk kemampuan koneksi jaringan
// Kelas apapun yang implements Connectable WAJIB menyediakan connectWifi()
public interface Connectable {

    // Method kosong (abstrak implisit) — logika diisi oleh kelas yang implements
    void connectWifi();
}
