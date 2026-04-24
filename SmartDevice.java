// Abstract Class — mendefinisikan identitas (IS-A) semua perangkat pintar
public abstract class SmartDevice {

    // Atribut identitas perangkat: alamat IP di jaringan lokal
    protected String ipAddress;

    // Constructor untuk menginisialisasi ipAddress saat objek dibuat
    public SmartDevice(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    // Abstract method — WAJIB di-override oleh setiap subclass konkret
    // Tidak ada implementasi di sini; logika bergantung pada tiap perangkat
    public abstract void turnOn();
}
