public class Go extends Special{
    final static int goPass = 200;

    public Go(String name) {
        super(name);
    }

    public void activate (Player player){
        player.receivePayment(goPass);
    }
}
