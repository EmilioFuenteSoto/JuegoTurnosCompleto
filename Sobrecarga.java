public class Sobrecarga implements Ataque{

    @Override
    public void estrategia(Jugador jugador) {
        JugadorManager.getJugadores().get(3).setVida(JugadorManager.getJugadores().get(3).getVida()-(6*(jugador.getDanoMultiplicador())));   
        System.out.println("Has hecho " + 6*(jugador.getDanoMultiplicador()) + " de daño a " + JugadorManager.getJugadores().get(1).getNombre() + " y has forzado su rotación");
        JugadorManager.ordenarEnemigos(); 
    }

}
