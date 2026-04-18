import java.util.ArrayList;

public class Maelle extends Jugador {

    public Maelle(){
        this.vida = 1;
        this.nombre = "Maelle";
        this.monocos = 0;
        this.danoMultiplicador = 1.15f;
        this.segundosVisibles = 3;
        this.monocosPorParry = 1;
        this.ataqueString = new ArrayList<>();
        ataqueString.add("Estocada Selecta");
        ataqueString.add("Gommage");
        ataqueString.add("Sobrecarga");

        this.ataqueLista = new ArrayList<>();
        ataqueLista.add(new EstocadaSelecta());
        ataqueLista.add(new Gommage());
        ataqueLista.add(new Sobrecarga());
        
        JugadorManager.getJugadores().add(this);
    }
}
