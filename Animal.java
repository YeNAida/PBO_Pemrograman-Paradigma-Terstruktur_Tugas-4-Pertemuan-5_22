public class Animal {
    public String Herbivore; //atribut public herbivora kelas Animal
    public String Carnivore; //atribut public karnivora kelas Animal
    private String Omnivore; //atribut private omnivora kelas Animal

    class Omnivore extends Animal { //kelas Omnivore yang merupakan subclass dari kelas Animal
        public String jenisMakanan = "Daging dan Tumbuhan"; //atribut public jenisMakanan
        public String JumlahKaki = "2"; //atribut public JumlahKaki

        void jenisMakanan() { //method jenisMakanan
            System.out.println("Jenis Makanan: " + jenisMakanan); //menampilkan jenis makanan
        }

        void JumlahKaki() { //method JumlahKaki
            System.out.println("Jumlah Kaki: " + JumlahKaki); //menampilkan jumlah kaki
        }
    }
}
class Carnivore extends Animal { //kelas Carnivore yang merupakan subclass dari kelas Animal
    public String jenisDaging = "Daging Ayam"; //atribut public jenisDaging
    public String JumlahKaki = "2"; //atribut public JumlahKaki

    void jenisDaging() { //method jenisDaging
        System.out.println("Jenis Daging: " + jenisDaging); //menampilkan jenis daging
    }

    void JumlahKaki() { //method JumlahKaki
        System.out.println("Jumlah Kaki: " + JumlahKaki); //menampilkan jumlah kaki
    }
}

class Herbivore extends Animal { //kelas Herbivore yang merupakan subclass dari kelas Animal
    public String jenisTumbuhan = "Tumbuhan Rumput"; //atribut public jenisTumbuhan
    public String JumlahKaki = "4"; //atribut public JumlahKaki

    void jenisTumbuhan() { //method jenisTumbuhan
        System.out.println("Jenis Tumbuhan: " + jenisTumbuhan); //menampilkan jenis tumbuhan
    }

    void JumlahKaki() { //method JumlahKaki
        System.out.println("Jumlah Kaki: " + JumlahKaki); //menampilkan jumlah kaki
    }
}

class cow extends Herbivore { //kelas cow yang merupakan subclass dari kelas Herbivore
    public String suara = "Moo"; //atribut public suara

    void suara() { //method suara
        System.out.println("Suara Sapi: " + suara); //menampilkan suara sapi
    }
}

class sheep extends Herbivore { //kelas sheep yang merupakan subclass dari kelas Herbivore
    public String suara = "Baa"; //atribut public suara

    void suara() { //method suara 
        System.out.println("Suara Domba: " + suara); //menampilkan suara domba
    }
}

class goat extends Herbivore { //kelas goat yang merupakan subclass dari kelas Herbivore
    public String suara = "Mbe"; //atribut public suara

    void suara() { //method suara
        System.out.println("Suara Kambing: " + suara); //menampilkan suara kambing
    }
}

class TestAnimal { //kelas main untuk menampilkan hasil
    public static void main(String[] args) { //method main
        cow cow = new cow(); //membuat objek cow
        System.out.println("Sapi:"); //menampilkan teks Sapi
        cow.jenisTumbuhan(); //memanggil method jenisTumbuhan dari objek cow
        cow.JumlahKaki(); //memanggil method jumlahkaki dari objek com 
        cow.suara(); //memanggil method suara dari objek cow

        sheep sheep = new sheep(); //membuat objek sheep
        System.out.println("\nDomba:"); //menampilkan teks Domba
        sheep.jenisTumbuhan(); //memanggil method jenis tumbuhan dari objek sheep
        sheep.JumlahKaki(); //memanggil method jumlahkaki dari objek sheep
        sheep.suara(); //memanggil method suara dari objek sheep

        goat goat = new goat(); //membuat objek goat
        System.out.println("\nKambing:"); //menampilkan teks Kambing
        goat.jenisTumbuhan(); //memanggil method jenis tumbuhan dari objek goat
        goat.JumlahKaki(); //memanggil method jumlahkaki dari objek goat
        goat.suara(); //memanggil method suara dari objek goat

        Carnivore carnivore = new Carnivore(); //membuat objek carnivore
        System.out.println("\nKarnivora:"); //menampilkan teks Karnivora
        carnivore.jenisDaging(); //memanggil method jenisDaging dari objek carnivore
        carnivore.JumlahKaki(); //memanggil method jumlahkaki dari objek carnivore

        Animal.Omnivore omnivore = new Animal().new Omnivore(); //membuat objek omnivore
        System.out.println("\nOmnivora:"); //menampilkan teks Omnivora
        omnivore.jenisMakanan();  //memanggil method jenisMakanan dari objek omnivore
        omnivore.JumlahKaki();   //memanggil method jumlahkaki dari objek omnivore
    }
}

