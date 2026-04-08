 //Драконий мир
 // Создать класс Dragon, добавить в него два свойства (поля) name и tooth.
 // Создать два метода getter-а getName() getTooth()
 // Добавить метод для удара огнем fire(). Этот метод принимает в качестве
 // значения другого дракона Dragon и описывает в виде строки в консоли, что один дракон ударил другого.


public class Main
{
    static void main()
    {
        Dragon shiporez = new Dragon("Shiporez12", 120);
        Dragon gromel = new Dragon("Gromel12", 360);

        System.out.println("Dragon " + shiporez.getName() + " has " + shiporez.getTooth() + " teeth");
        System.out.println("Dragon " + gromel.getName() + " has " + gromel.getTooth() + " teeth");

        gromel.fire(shiporez);
        shiporez.fire(gromel);
    }
}
