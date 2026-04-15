public class Main {

    public static void main(String[] args) {
        // Printo emrin tënd dhe moshën tënde në ekran. Përdor variabla String dhe int.
        String name = "Elisa";
        int age = 20;

        System.out.println("My name is: " + name);
        System.out.println("I am " + age + " years old.");

        // Deklaro 4 variabla me tipe të ndryshme dhe printoji (int, double, boolean, char).

        int year = 2026;
        double price = 4.99;
        boolean isStudent = true;
        char bloodType = 'B';

        System.out.println("The year is " + year);
        System.out.println("This product costs " + price + "$");
        System.out.println("Elisa is a student at Metropolitan: " + isStudent);
        System.out.println("My blood type is: " + bloodType);

        //  Deklaro një final konstant për maksimumin e pikëve dhe printoje.
        final int MAX_POINTS = 100;
        System.out.println("The maximum score is: " + MAX_POINTS);

        /* Deklarojme dy numrat te cilet do mblidhen se bashku
        per te dhene shumen, nepermjet funksionit calcSum(). Me pas
        printojme outputin (shumen)
         */
        int nr1 = 11;
        int nr2 = 19;
        int sum = calcSum(nr1, nr2);
        System.out.println("Sum is: " + sum);
    }

    // Krijo një metodë që merr dy numra dhe kthen shumën.
    public static int calcSum(int nr1, int nr2){
        int sum = nr1 + nr2;
        return sum;
    }

}