public class es1 {
    public static void main(String[] args) {
        System.out.println(moltiplica(5,10));
        System.out.println(concatena("davide", " mancini"));
        String[] array = new String[6];
        array[0]="prova1";
        array[1]="prova2";
        array[2]="prova3";
        array[3]="prova4";
        array[4]="prova5";
        System.out.println(inserisciInArray(array,"prova6"));
    }
    public static int moltiplica(int n1, int n2){

        return   n1*n2;
    }
    public static String concatena( String s1, String s2){
        String s = s1 + s2;
        return s;
    }
    public static String[]  inserisciInArray(String[] array , String nuovaStringa ){

     return String[] array[5] = nuovaStringa;

    }
}
