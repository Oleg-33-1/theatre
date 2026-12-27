import java.util.ArrayList;

public class Theatre {
    public static void main(String[] args) {
        Actor petrov = new Actor("Александр", "Петров", Gender.MALE, 180);
        Actor sidorova = new Actor("Мария", "Сидорова", Gender.FEMALE, 168);
        Actor kozlovsky = new Actor("Данила", "Козловский", Gender.MALE, 175);

        Director first = new Director("Антон", "Великий", Gender.MALE, 12);
        Director second = new Director("Людмила", "Лесная", Gender.FEMALE, 7);

        Person composer = new Person("Пётр", "Чайковский", Gender.MALE);
        Person choreographer = new Person("Игорь", "Моисеев", Gender.MALE);

        Show play = new Show("Ревизор", 150, first, new ArrayList<>());
        Opera opera = new Opera("Евгений Онегин", 180, second, new ArrayList<>(),
                composer, "История Онегина и Татьяны.", 40);
        Ballet ballet = new Ballet("Лебединое озеро", 160, first, new ArrayList<>(),
                composer, "История принца Зигфрида и Одетты.", choreographer);

        play.addActor(petrov);
        play.addActor(sidorova);
        opera.addActor(sidorova);
        opera.addActor(kozlovsky);
        ballet.addActor(petrov);
        ballet.addActor(sidorova);

        play.printActors();
        opera.printActors();
        ballet.printActors();

        play.replaceActor(kozlovsky, "Петров");
        play.printActors();

        opera.replaceActor(petrov, "Иванов");

        opera.printLibretto();
        ballet.printLibretto();

        play.printDirector();
    }
}