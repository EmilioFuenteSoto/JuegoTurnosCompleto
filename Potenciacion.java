public class Potenciacion implements Ataque{

    @Override
    public void estrategia(Jugador jugador) {
        jugador.setDanoMultiplicador(jugador.getDanoMultiplicador()+0.2f);
        System.out.println("Has sumado +0.2 a tu multiplicador de daño");
    }

}
