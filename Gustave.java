import java.util.ArrayList;

public class Gustave extends Jugador{

    public Gustave(){
        this.vida = 14;
        this.nombre = "Gustave";
        this.monocos = 0;
        this.danoMultiplicador = 1f;
        this.segundosVisibles = 3;
        this.monocosPorParry = 2;
        this.ataqueString = new ArrayList<>();
        ataqueString.add("Estocada Selecta");
        ataqueString.add("Potenciación");
        ataqueString.add("Sobrecarga");

        this.ataqueLista = new ArrayList<>();
        ataqueLista.add(new EstocadaSelecta());
        ataqueLista.add(new Potenciacion());
        ataqueLista.add(new Sobrecarga());

        JugadorManager.getJugadores().add(this);
    }
}
