package patterns.structural.proxy.example;

public class SecretRoom implements Room{

    @Override
    public void enter(Player player) {
        System.out.println("Bienvenido a la sala secreta " + player.getName());
        System.out.println("Un gran enemigo te espera");
    }
}
