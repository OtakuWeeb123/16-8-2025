public class NovellTest {
    public static void main(String[] args) {
        // Membuat beberapa objek Novel
        Novell novel1 = new Novell("978-6020324789", "Andrea Hirata", "Laskar Pelangi", "Drama", 85000);
        Novell novel2 = new Novell("978-6022911215", "Pramoedya Ananta Toer", "Bumi Manusia", "Sejarah", 95000);
        Novell novel3 = new Novell("978-9792294026", "Ahmad Fuadi", "Negeri 5 Menara", "Inspirasi", 78000);

        // Menampilkan data novel
        System.out.println("Daftar Novel:");
        novel1.displayInfo();
        novel2.displayInfo();
        novel3.displayInfo();
    }
}
