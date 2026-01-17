public class FoodsDemo {

    public static void main(String[] args) {

        Foods f1 = Foods.getFoods();
        Foods f2 = Foods.getFoods();

        f1.doSomething();

        System.out.println("Apakah f1 dan f2 object yang sama?");
        System.out.println(f1 == f2);  // harus true
    }
}
