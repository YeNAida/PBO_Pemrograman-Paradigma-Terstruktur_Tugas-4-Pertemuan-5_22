public class Kendaraan { //kelas Kendaraan

    public String merk; //atribut public merk
    public String warna; //atribut public warna
    public int tahunProduksi; //atribut public tahunProduksi

}
class Mobil extends Kendaraan { //kelas Mobil yang merupakan subclass dari kelas Kendaraan
    public int jumlahRoda = 4; //atribut public jumlahRoda

    void jumlahRoda() { //method jumlahRoda
        System.out.println("Jumlah Roda : "+jumlahRoda); //menampilkan jumlah rodapada mobil
    }
}

class Motor extends Kendaraan { //kelas Motor yang merupakan subclass dari kelas Kendaraan
    public int jumlahRoda = 2; //atribut public jumlahRoda

    void jumlahRoda() { //method jumlahRoda
        System.out.println("Jumlah Roda: " + jumlahRoda); //menampilkan jumlah roda pada motor
    }
}

class TestKendaraan { //kelas TestKendaraan untuk mengetes kelas Kendaraan, Mobil, dan Motor
    public static void main(String[] args) { //method main
        Mobil mobil = new Mobil(); //membuat objek mobil
        mobil.merk = "Toyota"; //mengisi atribut merk
        mobil.warna = "Merah"; //mengisi atribut warna
        mobil.tahunProduksi = 2020; //mengisi atribut tahunProduksi 
        

        Motor motor = new Motor(); //membuat objek motor
        motor.merk = "Yamaha"; //mengisi atribut merk
        motor.warna = "Hitam"; //mengisi atribut warna
        motor.tahunProduksi = 2021; //mengisi atribut tahunProduksi
        

        System.out.println("Mobil:"); //menampilkan informasi mobil
        System.out.println("Merk: " + mobil.merk); //menampilkan atribut merk
        System.out.println("Warna: " + mobil.warna); //menampilkan atribut warna
        System.out.println("Tahun Produksi: " + mobil.tahunProduksi); //menampilkan atribut tahunProduksi
        System.out.println("Jumlah Roda: " + mobil.jumlahRoda);     //menampilkan atribut jumlahRoda

        System.out.println("\nMotor:"); //menampilkan informasi motor
        System.out.println("Merk: " + motor.merk); //menampilkan atribut merk
        System.out.println("Warna: " + motor.warna); //menampilkan atribut warna
        System.out.println("Tahun Produksi: " + motor.tahunProduksi); //menampilkan atribut tahunProduksi
        System.out.println("Jumlah Roda: " + motor.jumlahRoda);   //menampilkan atribut jumlahRoda
    }
}