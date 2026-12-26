package Exercise2;

class Main {
    public static void main(String args[]){
        Complex<Integer> c1 = new Complex<Integer>(1, 2);
        Complex<Integer> c2 = new Complex<Integer>(1, 2);
        Complex<Double> c3 = Complex.addComplex(c1, c2);
        System.out.println(c3.toString());
    }
}
