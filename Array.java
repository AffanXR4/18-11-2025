public class Array {
    public static void main(String[] args) {
        int[] angka = {1, 2, 3, 4, 5};
        //System.out.println(angka);
        //Tanda [] artinya variable array

        for (int i = 0; i < angka.length; i++) {
            //System.out.println(angka[i]);
        }

        String nama[] = {"Andi", "Putri", "Arga", "Rina", "Kelly"};
        for (int j = 0; j < nama.length; j++) {
            System.out.println((j + 1) + " . " + nama [j]);
        }

    }
}