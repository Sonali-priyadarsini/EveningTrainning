class Construct {
    void show() {
        System.out.println();
    }

    void show(int x) {
        System.out.println(x);
    }

    void show(int x, int y) {
        System.out.println(x + " " + y);
    }

    void show(float z, int u) {
        System.out.println(z + " " + u);
    }
}

class Loadeconstructor {
    public static void main(String args[]) {
        Construct obj1 = new Construct();
        obj1.show();          // (1)
        obj1.show(34);        // (2)
        obj1.show(78, 99);    // (3)
        obj1.show(99.7f, 78); // (4)
    }
}