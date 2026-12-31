public class M implements R, S {
    @Override
    public void greet() {

    }

    public static void main(String[] args) {
        M obj = new M();
        R.greeting();
    }
}
