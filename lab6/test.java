class A {
    A() {
print();
    }

    void print() {}
}

class B extends A {
    final int x;

    B() {
         //print();
        x = 20;
    }

    @Override
    void print() {
        System.out.println(x);
    }
    public static void main(String[] args)  {
         A obj= new B();
    }
}
