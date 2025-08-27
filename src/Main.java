//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int age = 18;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }


        int age2 = 17;
        if (age2 >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }


        int degrees = 4;
        if (degrees < 5) {
            System.out.println("На улице " + degrees + "градусов нужно надеть шапку");
        } else {
            System.out.println("На улице " + degrees + "градусов то можно идти без шапки");
        }

        int degrees2 = 7;
        if (degrees2 < 5) {
            System.out.println("На улице " + degrees2 + "градусов нужно надеть шапку");
        } else {
            System.out.println("На улице " + degrees2 + "градусов то можно идти без шапки");
        }


        int speed =80;
if (speed >60) {
    System.out.println("Если скорость " + speed + ", то придется заплатить штраф");
} else {
    System.out.println("Если скорость " + speed + ", то можно ездить спокойно");
}
        int speed2 =50;
        if (speed2 >60) {
            System.out.println("Если скорость " + speed2 + ", то придется заплатить штраф");
        } else {
            System.out.println("Если скорость " + speed2     + ", то можно ездить спокойно");
        }


        int ageFrom2To6 =  2;
        if (ageFrom2To6>=2 && ageFrom2To6 <6) {
            System.out.println("Если возраст человека равен " + ageFrom2To6+   ", то ему нужно ходить  в детский сад");
        } else {
            System.out.println("Ему не нужно ходить в детский сад");
        }

        int ageFrom7To18 =  7;
        if (ageFrom7To18>=7 && ageFrom7To18 < 18) {
            System.out.println("Если возраст человека равен " + ageFrom7To18+   ", то ему нужно ходить  в школу");
        } else {
            System.out.println("Ему не нужно ходить в школу");
        }

        int ageFrom18To24 =  18;
        if (ageFrom18To24>=18 && ageFrom18To24 < 24) {
            System.out.println("Если возраст человека равен " + ageFrom18To24+   ", то ему нужно ходить в университет");
        } else {
            System.out.println("Ему не нужно ходить в университет");
        }

        int ageFromMoreThan24  =  25;
        if (ageFromMoreThan24>24 ) {
            System.out.println("Если возраст человека равен " + ageFromMoreThan24 +   ", то ему нужно ходить на работу");
        } else {
            System.out.println("Ему не нужно ходить на работу");
        }




        int ageFromLessThan5   =  4;
        if (ageFromLessThan5<5 ) {
            System.out.println("Если возраст  ребенка равен " + ageFromLessThan5  +   ", то  он не может кататься на аттракционе.");
        } else {
            System.out.println("Если больше 5 лет, то может каталься на аттракционев в присутвствии взрослого");
        }

        int ageFrom5To14 = 6;
        if (ageFrom5To14 > 5 && ageFrom5To14 < 14) {
            System.out.println("Если возраст  ребенка равен " + ageFrom5To14  +   ", то  он   может кататься на аттракционе в сопровождении  взрослого.");
        } else {
            System.out.println("Если больше 14 лет, то может кататься без  сопровождения взрослого");
        }

        int ageFromMoreThan14 = 14;
        if (ageFromMoreThan14 >= 14) {
            System.out.println("Если возраст  ребенка равен " + ageFromMoreThan14  +   ", то  он   может кататься на " +
                    "аттракционе  без  сопровождения взрослого.");
        } else {
            System.out.println("Если меньше 14 лет, то может кататься, но в  сопровождении взрослого ");
        }



        int place = 0;
        if (place  >  60) {
            System.out.println("Если место под номером " + place  +   ", то   место стоячее");
        }
        if (place  <= 60 && place != 0) {
            System.out.println("Если место под номером " + place + ", то   место сидячее");
        }   else {
            System.out.println("Если мест " + place +  ", то вагон уже полностью забит ");
        }



        int One = 10;
        int Two = 2;
        int Three = 3;

        if (One>Two && One>Three) {
            System.out.println("Максимальное число равное " + One );
        }
        else if (Two>One && Two>Three) {
            System.out.println("Максимальное число равное " + Three );
        }
        else if  (Three>One && Three>Two) {
            System.out.println("Максимальное число равное " + Three );
        }


























}
    }
