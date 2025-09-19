//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            Player player = new Player();
            Motorcycle motorcycle = new Motorcycle();
            motorcycle.mountPlayer(player);
            motorcycle.takeDamage(10);
            motorcycle.takeDamage(15);
            motorcycle.takeDamage(30);
            motorcycle.mountPlayer(player);
            motorcycle.takeDamage(50);
            motorcycle.mountPlayer(player);


        }
    }
