package mafasia;

public class Akun {
    private String username;
    private String password;
    private Paket paket;
    private Profil[] daftarProfil;
    private int jumlahProfil-;

    public Akun(String username, String password, Paket paket) {
        this.username = username;
        this.password = password;
        this.paket = paket;
        this.daftarProfil = new Profil[paket.getMaxDevice()];
        this.jumlahProfil = 0;
    }

    public String getEmail() {
        return username;
    }

    public Paket getPaket() {
        return paket;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username)
                && this.password.equals(password);
    }

    public boolean tambahProfil(String namaProfil) {
        if (jumlahProfil >= paket.getMaxDevice()) {
            System.out.println("Jumlah profil sudah mencapai batas paket!");
            return false;
        }

        daftarProfil[jumlahProfil] = new Profil(namaProfil);
        jumlahProfil++;

        System.out.println("Profil berhasil ditambahkan!");
        return true;
    }

    public void tampilkanProfil() {
        System.out.println("\n=== DAFTAR PROFIL ===");

        for (int i = 0; i < jumlahProfil; i++) {
            System.out.println((i + 1) + ". "
                    + daftarProfil[i].getNamaProfil());
        }
    }

    public boolean hapusProfil(int nomor) {
        if (nomor < 1 || nomor > jumlahProfil) {
            System.out.println("Nomor profil tidak valid!");
            return false;
        }

        for (int i = nomor - 1; i < jumlahProfil - 1; i++) {
            daftarProfil[i] = daftarProfil[i + 1];
        }

        daftarProfil[jumlahProfil - 1] = null;
        jumlahProfil--;

        System.out.println("Profil berhasil dihapus!");
        return true;
    }

    public void upgradePaket(Paket paketBaru) {
        this.paket = paketBaru;

        Profil[] profilBaru = new Profil[paketBaru.getMaxDevice()];

        for (int i = 0; i < jumlahProfil; i++) {
            profilBaru[i] = daftarProfil[i];
        }

        daftarProfil = profilBaru;

        System.out.println("Paket berhasil diupgrade ke "
                + paket.getNama());
    }

    public int getJumlahProfil() {
        return jumlahProfil;
    }
}