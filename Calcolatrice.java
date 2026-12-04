public class Calcolatrice {
    public static void main(String[] args) {
        int v1 = 2;
        int v2 = 1;
        int v3 = 8;
        int v4 = 4;
        int v5 = 6;
        int v6 = 8;
        int v7 = 5;

        int op1 = v1 + v2 - v3;
        int op2 = v4 - v5 + v6 * v7;
        int op3 = op1*op2;
        
        System.out.print("Il valore calcolato e`: ");
        System.out.println(op3);

    }
}