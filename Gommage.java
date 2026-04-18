public class Gommage implements Ataque{

    @Override
    public void estrategia(Jugador jugador) {
        JugadorManager.getJugadores().get(1).setVida(JugadorManager.getJugadores().get(1).getVida()-(4*(jugador.getDanoMultiplicador())));
        JugadorManager.getJugadores().get(2).setVida(JugadorManager.getJugadores().get(1).getVida()-(2*(jugador.getDanoMultiplicador())));
        System.out.println("Has hecho " + 4*(jugador.getDanoMultiplicador()) + " a " + JugadorManager.getJugadores().get(1).getNombre() + " y la mitad a " + JugadorManager.getJugadores().get(2).getNombre());
    }

}
