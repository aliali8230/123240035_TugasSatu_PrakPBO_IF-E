/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihankuis;

/**
 *
 * @author Aliza Alfarisi
 */
abstract class Tiket {
    protected String Kode;
    protected Jadwal jadwal;
    protected double harga;
    
    public Tiket(String Kode, Jadwal jadwal, double harga)
        throws DataTiketInvalidException {
    
        if (harga <= 0) {
            throw new DataTiketInvalidException ("Harga tidak boleh <= 0");
        }
        
        if (!Kode.startsWith("TIX")) {
            throw new DataTiketInvalidException("Kode tiket harus diawali denga TIX");
        }
        this.Kode = Kode;
        this.jadwal = jadwal;
        this.harga = harga;
    }
      public String getKode() {
            return Kode;
        }  
     
        public String getjadwal() {
            return jadwal.getDetail();
        } 
        
      public abstract double hitung();  
    }

