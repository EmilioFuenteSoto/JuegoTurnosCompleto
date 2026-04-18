import java.util.Scanner;
public class EstocadaSelecta implements Ataque{
    final static Scanner sc = new Scanner(System.in);
    @Override
    public void estrategia(Jugador jugador) {
        System.out.println("A quien le quieres hacer la estocada (1,2,3)");
        int opcion = 0;
        while(opcion < 1 || opcion > 3){
            opcion = Integer.parseInt(sc.nextLine());
        }
        
        JugadorManager.getJugadores().get(opcion).setVida(JugadorManager.getJugadores().get(opcion).getVida()-(4*(jugador.getDanoMultiplicador())));
        System.out.println("Has hecho " + (4*(jugador.getDanoMultiplicador())) + " de daño al enemigo " + JugadorManager.getJugadores().get(opcion).getNombre());
    }


}
