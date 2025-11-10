import instruments.*; //Импортирует всё содержимое пакета instruments

public class Main {
    public static void main(String[] args) {
        Guitar guitar = new Guitar(); //Объекты guitar
        Piano piano = new Piano(); //Объекты piano

        // Количество струн берём из enum
        guitar.play(InstrumentData.Strings.GUITAR.getCount()); // вызывается  GUITAR.PIANO.getCount(), то есть 6
        piano.play(InstrumentData.Strings.PIANO.getCount()); //вызывается  Strings.PIANO.getCount(), то есть 230
    }
}
