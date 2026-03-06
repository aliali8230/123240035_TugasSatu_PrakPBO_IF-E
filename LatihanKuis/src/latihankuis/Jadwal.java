/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihankuis;

/**
 *
 * @author Aliza Alfarisi
 */
public class Jadwal {
    private String tanggal;
    private String waktu;
    private String StaTujuan;
    
    public Jadwal(String tanggal, String waktu, String StaTujuan){
        this.tanggal = tanggal;
        this.waktu = waktu;
        this.StaTujuan = StaTujuan;
    }
    public String getDetail() {
        return  tanggal + waktu +
           " - Tujuan: " + StaTujuan;
        }
        
}
