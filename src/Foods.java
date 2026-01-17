public class Foods {

    // instance tunggal
    private static Foods foods;

    // constructor private supaya tidak bisa dibuat dari luar
    private Foods() {
        System.out.println("Foods Singleton dibuat!");
    }

    // method untuk mengambil instance Singleton
    public static Foods getFoods() {
        if (foods == null) {
            foods = new Foods();
        }
        return foods;
    }

    public void doSomething() {
        System.out.println("Foods sedang melakukan sesuatu...");
    }
}
