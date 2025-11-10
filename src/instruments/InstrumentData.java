package instruments;

public class InstrumentData {

    // Вложенный enum с количеством струн
    public enum Strings {
        GUITAR(6), // у гитары 6 струн
        PIANO(230); // у фортепиано около 230 струн

        private final int count; //хранит количество струн

        Strings(int count) {
            this.count = count;
        } //Конструктор вызывается при загрузке класса и создаёт единственные экземпляры GUITAR и PIANO

        public int getCount() {
            return count;
        } //Геттер для доступа к значению
    }     //Хранит фиксированный набор констант
} //Класс с вложенным Enum — InstrumentData
