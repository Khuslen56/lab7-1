import java.util.ArrayList;
import java.util.List;

abstract class Livestock {
    protected final String name;
    protected final int age;

    public Livestock(String name, int age) {
        this.name = name;
        this.age = age;
    }

    abstract String makeSound();

    public void graze() {
        System.out.println(name + " бэлчээрт идээшилж байна.");
    }

    public String getInfo() {
        return name + " (" + age + " настай)";
    }
}

interface WorkRole {
    String performTask();
}

class Horse extends Livestock implements WorkRole {
    public Horse(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Янцгаана!";
    }

    @Override
    public String performTask() {
        return "Морь талбайд уналгад хэрэглэгдэнэ.";
    }
}

class Sheep extends Livestock {
    public Sheep(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Маа!";
    }
}

class Camel extends Livestock implements WorkRole {
    public Camel(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Буйлна!";
    }

    @Override
    public String performTask() {
        return "Тэмээ говийн тээвэрт хэрэглэгдэнэ.";
    }
}

class Goat extends Livestock {
    public Goat(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Майлана!";
    }

    public String makeSound(int volume) {
        if (volume <= 3) {
            return "аяархан майлана.";
        }

        if (volume <= 7) {
            return "тод майлана!";
        }

        return "чангаар майлана!!!";
    }
}

class Cow extends Livestock implements WorkRole {
    public Cow(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Мөөрнө!";
    }

    @Override
    public String performTask() {
        return "Үхэр сүү, махны ашиг шим өгнө.";
    }
}

class Herd {
    private final List<Livestock> livestock = new ArrayList<>();

    void addLivestock(Livestock animal) {
        livestock.add(animal);
    }

    void dailyRoutine() {
        for (Livestock animal : livestock) {
            System.out.println(animal.name + ": " + animal.makeSound());

            if (animal instanceof WorkRole) {
                WorkRole worker = (WorkRole) animal;
                System.out.println(worker.performTask());
            }
        }
    }

    Livestock[] toArray() {
        return livestock.toArray(new Livestock[0]);
    }
}

public class NomadLivestockDemo {
    public static void main(String[] args) {
        Herd herd = new Herd();
        herd.addLivestock(new Horse("Шарга", 4));
        herd.addLivestock(new Sheep("Халзан", 2));
        herd.addLivestock(new Camel("Хүрэн", 6));
        herd.addLivestock(new Goat("Ягаан", 3));
        herd.addLivestock(new Cow("Алаг", 5));

        System.out.println("=== Өдөр тутмын ажил ===");
        herd.dailyRoutine();

        System.out.println();
        System.out.println("=== Арга дахин тодорхойлох жишээ ===");
        Goat goat = new Goat("Борлон", 1);
        System.out.println(goat.name + ": " + goat.makeSound());
        System.out.println(goat.name + " " + goat.makeSound(8));

        System.out.println();
        System.out.println("=== Полиморфизм: Livestock массив ===");
        Livestock[] animals = herd.toArray();
        for (Livestock animal : animals) {
            System.out.println(animal.getInfo());
            animal.graze();
        }
    }
}
