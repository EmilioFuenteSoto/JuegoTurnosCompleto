import java.util.ArrayList;

public class Sciel extends Jugador{

    public Sciel(){
        this.vida = 18;
        this.nombre = "Sciel";
        this.monocos = 1;
        this.danoMultiplicador = 1f;
        this.segundosVisibles = 3;
        this.ataqueString = new ArrayList<>();
        ataqueString.add("Estocada Selecta");
        ataqueString.add("Gommage");
        ataqueString.add("Potenciación");

        this.ataqueLista = new ArrayList<>();
        ataqueLista.add(new EstocadaSelecta());
        ataqueLista.add(new Gommage());
        ataqueLista.add(new Potenciacion());

        JugadorManager.getJugadores().add(this);
    }
}
