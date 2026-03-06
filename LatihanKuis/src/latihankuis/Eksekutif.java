/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihankuis;

/**
 *
 * @author Aliza Alfarisi
 */
public class Eksekutif extends Tiket implements LayananEksklusif {
    public Eksekutif (String Kode, Jadwal jadwal, double harga)
            throws DataTiketInvalidException { 
        super(Kode, jadwal, harga);
    }
    
       @Override
       public double hitung(){
       return harga + 50000;
    }
       
      @Override
       public String getFasilitasTambahan(){
       return "Makan Siang";
    }
}
