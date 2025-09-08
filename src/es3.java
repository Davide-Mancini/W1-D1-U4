public class es3 {
    public static void main(String[] args) {
        System.out.println(perimetroRettangolo(5.4, 3.2));
        System.out.println(pariDispari(7));
        System.out.println(perimetroTriangolo(5.5,6.9,7.2));
    }
    public static double perimetroRettangolo(double n1, double n2){
        int due = 2;
        return due*(n1+n2);

    }
    public static  int pariDispari (int n1){
        return n1%2;

    }
    public static Double perimetroTriangolo (double n1, double n2, double n3){
        double semiP =  (n1+n2+n3)/2;
        double differenza1 = semiP-n1;
        double differenza2 = semiP-n2;
        double differenza3 = semiP-n3;
        double moltiplica = semiP*differenza1*differenza2*differenza3;
        double radice = Math.sqrt(moltiplica);
        return radice;
    }
}
