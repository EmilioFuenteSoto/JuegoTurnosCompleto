import java.util.ArrayList;

public class Lune extends Jugador{

    public Lune(){
        this.vida = 10;
        this.nombre = "Lune";
        this.monocos = 0;
        this.danoMultiplicador = 1f;
        this.segundosVisibles = 4;
        this.monocosPorParry = 1;
        this.ataqueString = new ArrayList<>();
        ataqueString.add("Potenciación");
        ataqueString.add("Gommage");
        ataqueString.add("Sobrecarga");

        this.ataqueLista = new ArrayList<>();
        ataqueLista.add(new Potenciacion());
        ataqueLista.add(new Gommage());
        ataqueLista.add(new Sobrecarga());
        
        JugadorManager.getJugadores().add(this);
    }
}
