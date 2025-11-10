package instruments;

public class Piano implements Playable {
    @Override
    public void play(int stringsCount) {
        System.out.println("Пианино играет, используя " + stringsCount + " струн");
    }//Выводится текст с количеством струн
} //Классы, реализующие интерфейс Piano
