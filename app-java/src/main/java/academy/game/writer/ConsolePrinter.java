package academy.game.writer;

public class ConsolePrinter {

    public static void printDifficulties(){
        System.out.println("Уровни:"+Colors.GREEN.apply("\n\t1. Easy")+Colors.YELLOW.apply("\n\t2. Medium")+Colors.RED.apply("\n\t3. Hard"));
    }

    public static void printCategories(String[] categories){
        System.out.println("Категории: ");
        for (int i=1; i<=categories.length; i++){
            System.out.println("\t"+i + ". " + categories[i-1]);
        }
    }

}
