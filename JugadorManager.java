import java.util.ArrayList;
import java.util.List;
public final class JugadorManager {

    private static List<Jugador> jugadores = new ArrayList<>();


    public static List<Jugador> getJugadores() {
        return jugadores;
    }

    public static void setJugadores(List<Jugador> lista){
        jugadores = lista;
    }
    
    public static void ordenarEnemigos(){
        List<Jugador> newList = new ArrayList<>();
        
        Jugador e1 = JugadorManager.getJugadores().get(1);
        Jugador e2 = JugadorManager.getJugadores().get(2);
        Jugador e3 = JugadorManager.getJugadores().get(3);

        newList.add(JugadorManager.getJugadores().get(0));
        newList.add(e2);
        newList.add(e3);
        newList.add(e1);
        
        JugadorManager.setJugadores(newList);
        
    }

}
