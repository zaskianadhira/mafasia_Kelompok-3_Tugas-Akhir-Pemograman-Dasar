package mafasia;

public class Paket {
    private String nama;
    private int harga;
    private int maxDevice;
    private String resolusi;
    private int maxDownload;
    
    public Paket (String nama, int harga, int maxDevice, String resolusi,int maxDownload){
    this.nama = nama;
    this.harga = harga;
    this.maxDevice = maxDevice;
    this.resolusi = resolusi;
    this.maxDownload = maxDownload;
    }
    
    public String getNama(){
    return nama;
    }
    
    public int getHarga(){
    return harga;
    }
    
    public int getMaxDevice(){
     return maxDevice;        
    }
    
    public String getResolusi(){
      return resolusi;
    }
       
    
    public int getMaxDownload(){
        return maxDownload;
    }
    
     
    public static Paket[] daftarPaket(){
        Paket[] daftar = new Paket[4];
        daftar[0] = new Paket("Ponsel", 54000, 1, "480p (SD)", 1);
        daftar[1] = new Paket("Dasar", 65000, 1, "720p (HD)", 1);
        daftar[2] = new Paket("Standar", 120000, 2, "1080p (Full HD)", 2);
        daftar[3] = new Paket("Premium", 186000, 4, "4K (Ultra HD) + HDR", 6);
        return daftar;
    }

    public static Paket pilihPaket(Paket[] daftar, int pilihan){
        if (pilihan >= 1 && pilihan <= daftar.length){
            return daftar[pilihan - 1];
        }
        return null;
    }

    public void printInfo(){
        System.out.println(nama +"- Rp"+ harga + "/bulan | " + maxDevice + " device | "+ resolusi + " | download " + maxDownload + " device");

        
    }

    public static void printKatalogPaket (Paket [] daftar){
            for ( int i=0; i <daftar.length; i++){
                System.out.print((i+1)+". ");
                daftar[i].printInfo();
            }
        }

        
}