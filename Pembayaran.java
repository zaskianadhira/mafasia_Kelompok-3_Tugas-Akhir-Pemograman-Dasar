package mafasia;

public class Pembayaran {
    private String username = "";

    public void setUsername(String username) {
    this.username = username;
    }
    // =================================
    // 1. HITUNG TOTAL PEMBAYARAN
    // =================================
    public int hitungTotal(Paket p, int durasi, String promo, int metode) {

        int subtotal = p.getHarga() * durasi;
        double diskonPersen = 0;

        // Diskon berdasarkan durasi berlangganan
        if (durasi >= 12) {
            diskonPersen = 0.20; // 20%
        } else if (durasi >= 6) {
            diskonPersen = 0.15; // 15%
        } else if (durasi >= 3) {
            diskonPersen = 0.10; // 10%
        }

        int diskonDurasi = (int) (subtotal * diskonPersen);

        // Menghitung harga setelah diskon durasi
        int setelahDiskon = subtotal - diskonDurasi;

        // Validasi kode promo menggunakan ternary
        boolean promoValid = promo.equalsIgnoreCase("MAFASIA10");

        int diskonPromo = promoValid
                ? (int) (setelahDiskon * 0.10)
                : 0;

        // Harga setelah diskon promo
        int totalSetelahDiskon = setelahDiskon - diskonPromo;

        // Biaya admin menggunakan switch case
        int biayaAdmin;

        switch (metode) {
            case 1:
                biayaAdmin = 2000;
                break;

            case 2:
                biayaAdmin = 1500;
                break;

            case 3:
                biayaAdmin = 3000;
                break;

            default:
                System.out.println("Metode pembayaran tidak valid!");
                return 0;
        }

        int total = totalSetelahDiskon + biayaAdmin;

        // Menampilkan rincian pembayaran
        System.out.println("\n========== RINCIAN PEMBAYARAN ==========");
        System.out.println("Username        : " + username);
        System.out.println("Nama Paket       : " + p.getNama());
        System.out.println("Harga Paket      : Rp" + p.getHarga());
        System.out.println("Durasi           : " + durasi + " bulan");
        System.out.println("Subtotal         : Rp" + subtotal);
        System.out.println("Diskon Durasi    : Rp" + diskonDurasi);
        System.out.println("Kode Promo       : " + promo);

        if (promoValid) {
            System.out.println("Diskon Promo     : Rp" + diskonPromo);
        } else {
            System.out.println("Diskon Promo     : Rp0 (Promo tidak valid)");
        }

        System.out.println("Biaya Admin      : Rp" + biayaAdmin);
        System.out.println("----------------------------------------");
        System.out.println("TOTAL PEMBAYARAN : Rp" + total);
        System.out.println("========================================");

        return total;
    }


    // =================================
    // 2. UPGRADE PAKET
    // =================================
    public void upgradePaket(Akun a, Paket baru) {

        Paket lama = a.getPaketAktif();

        System.out.println("\n========== UPGRADE PAKET ==========");

        if (baru.getHarga() > lama.getHarga()) {

            int selisih = baru.getHarga() - lama.getHarga();

            System.out.println("Paket Lama       : " + lama.getNama());
            System.out.println("Paket Baru       : " + baru.getNama());
            System.out.println("Harga Paket Lama : Rp" + lama.getHarga());
            System.out.println("Harga Paket Baru : Rp" + baru.getHarga());
            System.out.println("Biaya Upgrade    : Rp" + selisih);

            boolean berhasil = a.setPaketAktif(baru);

            if (berhasil) {
                System.out.println("Upgrade berhasil!");
            } else {
                System.out.println("Upgrade gagal!");
            }

        } else {
            System.out.println("Paket yang dipilih bukan upgrade.");
        }

        System.out.println("===================================");
    }


    // =================================
    // 3. DOWNGRADE PAKET
    // =================================
    public void downgradePaket(Akun a, Paket baru) {

        Paket lama = a.getPaketAktif();

        System.out.println("\n========== DOWNGRADE PAKET ==========");

        if (baru.getHarga() < lama.getHarga()) {

            // Nested if untuk mengecek jumlah profil
            if (a.getJumlahProfil() > baru.getMaxDevice()) {

                System.out.println("Downgrade tidak dapat dilakukan!");
                System.out.println("Jumlah profil saat ini : "
                        + a.getJumlahProfil());

                System.out.println("Batas profil paket baru : "
                        + baru.getMaxDevice());

                System.out.println("Silakan hapus profil terlebih dahulu.");

            } else {

                int selisih = lama.getHarga() - baru.getHarga();

                a.setPaketAktif(baru);

                System.out.println("Paket Lama       : " + lama.getNama());
                System.out.println("Paket Baru       : " + baru.getNama());
                System.out.println("Selisih Harga    : Rp" + selisih);
                System.out.println("Downgrade berhasil!");
            }

        } else {
            System.out.println("Paket yang dipilih bukan downgrade.");
        }

        System.out.println("=====================================");
    }
}
class Akun {
    private Paket paketAktif;
    private int jumlahProfil;

    public Akun() {
    }

    public Paket getPaketAktif() {
        return paketAktif;
    }

    public boolean setPaketAktif(Paket paketAktif) {
        this.paketAktif = paketAktif;
        return true;
    }

    public int getJumlahProfil() {
        return jumlahProfil;
    }
}