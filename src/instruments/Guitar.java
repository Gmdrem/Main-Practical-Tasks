package instruments;

public class Guitar implements Playable {
    @Override
    public void play(int stringsCount) {
        System.out.println("Гитара играет, используя " + stringsCount + " струн");
    }//Выводится текст с количеством струн
} //Классы, реализующие интерфейс Guitar
