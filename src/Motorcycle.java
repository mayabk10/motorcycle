public class Motorcycle implements  TwoWheeledVehicle{
    private int life = 100;
    private String color = "blue";
    private int currentSpeed = 0;
    private Player player = null;


    public void accelerate() {
        System.out.println("האופנוע מאיץ");
    }


    public void brake() {
        System.out.println("האופנוע בולם");
    }




    private void explode(){
        System.out.println("האופנוע התפוצץ");
    }

    private void throwPlayer(){
        System.out.println("השחקן עף מהאופנוע");
        player = null;
    }

    public void takeDamage(int amount) {
        System.out.println("האופנוע קיבל נזק של " + amount + " נקודות");
        life = life-amount;
        if(life<=0){
            player.takeDamage(5);
            this.throwPlayer();
            this.explode();
        }
        else{
            if(amount>=20){
                player.takeDamage(5);
                this.throwPlayer();
            }
        }

    }
    @Override
    public void mountPlayer(Player player) {
        if(life>0){
            this.player = player;
            System.out.println("השחקן עלה על הופנוע");
        }
        else{
            System.out.println("האופנוע אינו בר שימוש");
        }
    }
}
