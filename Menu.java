import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Menu {
    static Scanner sc = new Scanner(System.in);
    public static void mostrarMenuInicial(){
        System.out.println("Claroscuro expedicion 6 7");
        System.out.println();
        int option = 0;
        while(option < 1 || option > 4){
            System.out.println("Elige a un personaje");
            System.out.println("1- \u001B[32mMaelle:\u001B[0m Tienes uno de vida, pero haces un 15% más de daño");
            System.out.println("2- \u001B[32mGustave:\u001B[0m Consigues el doble de \"Monocos\" al realizar un parry exitoso");
            System.out.println("3- \u001B[32mLune:\u001B[0m Ves un segundo más de los ataques enemigos");
            System.out.println("4- \u001B[32mSciel:\u001B[0m Empieza el combate con un \"Monoco\"");
            try{
                option = Integer.parseInt(sc.nextLine());
            } catch(IllegalArgumentException e){
                option = 0;
            }

            
        }
        switch(option){
            case 1 -> menuCombate(new Maelle(), new Gustave(), new Lune(), new Sciel());
            case 2 -> menuCombate(new Gustave(), new Lune(), new Sciel(), new Maelle());
            case 3 -> menuCombate(new Lune(), new Maelle(), new Gustave(), new Sciel());
            case 4 -> menuCombate(new Sciel(), new Lune(), new Maelle(), new Gustave());
        }
        
    }

    public static void menuCombate(Jugador jugador, Jugador enemigo1, Jugador enemigo2, Jugador enemigo3){
        String nombrePlayer = jugador.getNombre();
        boolean firstTime = true;
        while(jugador.getVida()>0){
        if(!firstTime)
        sc.nextLine();
        else
        firstTime = false;
        System.out.println(nombrePlayer + ", prepárate para el combate!");
        System.out.println();
        System.out.println(mostrarEnemigos(jugador));
        System.out.println("¿Qué quieres hacer?");
        System.out.println("1- Atacar\t\t\t\t2- Recibir Ataque\t\t\t\t3- Mostrar Info");

        int option = 0;
        while(option < 1 || option > 3){

            try{
                option = Integer.parseInt(sc.nextLine());
            } catch(IllegalArgumentException e){
                option = 0;
            }

            
        }
        switch(option){
            case 1: ataquesDisponibles(jugador); break;
            case 2: 
                Random random = new Random();
                try{
                    jugador.ejecutarAtaqueEnemigo(random.nextInt(5,15), jugador.getSegundosVisibles());
                } catch(Exception e){
                    
                }          
            break;
            case 3: mostrarInfo(jugador); break;
        }
        }
        System.out.println("La expedicion 6 7 ha fracasado...");

    }

    public static String mostrarEnemigos(Jugador jugador){
        return jugador.getNombre().charAt(0) + "  vs  " + JugadorManager.getJugadores().get(1).getNombre().charAt(0) + " - " 
                        + JugadorManager.getJugadores().get(2).getNombre().charAt(0) + " - " 
                        + JugadorManager.getJugadores().get(3).getNombre().charAt(0);
    }

    

    public static void ataquesDisponibles(Jugador jugador){
        System.out.println("\t\t\t\t\u001B[34mMonocos: \u001B[0m" + jugador.getMonocos());
        System.out.println("Estos son tus ataques");
        for (int i = 0; i < jugador.getAtaqueString().size(); i++) {
            System.out.println(i+1 +"- \u001B[36m" + jugador.getAtaqueString().get(i) + "\u001B[0m" + introducirEspacios(jugador.getAtaqueString().get(i) + "...") + "\u001B[31mCoste: \u001B[0m" + (i+1) + " monocos");           
        }
        int option = 0;
        while(option < 1 || option > 3){
            System.out.println("¿Qué ataque quieres realizar?");
            try{
                option = Integer.parseInt(sc.nextLine());
            } catch(IllegalArgumentException e){
                option = 0;
            }          
        }
        switch(option){
            case 1: 
            if(jugador.getMonocos()>=option){
                jugador.setAtaqueElegido(jugador.getAtaqueLista().get(option-1));
                jugador.ataqueElegido.estrategia(jugador);
                jugador.setMonocos(jugador.getMonocos()-option);
            }   
            else
            System.out.println("No tienes suficientes monocos!");
            break;
            case 2: 
            if(jugador.getMonocos()>=option){
                jugador.setAtaqueElegido(jugador.getAtaqueLista().get(option-1));
                jugador.ataqueElegido.estrategia(jugador);
                jugador.setMonocos(jugador.getMonocos()-option);
            }
            else
            System.out.println("No tienes suficientes monocos!");
            break;
            case 3: 
            if(jugador.getMonocos()>=option){
                jugador.setAtaqueElegido(jugador.getAtaqueLista().get(option-1));
                jugador.ataqueElegido.estrategia(jugador);
                jugador.setMonocos(jugador.getMonocos()-option);
            }
            else
            System.out.println("No tienes suficientes monocos!");
            break;
        }




    }

    public static void mostrarInfo(Jugador jugador){
        System.out.println(mostrarEnemigos(jugador));
        System.out.println();
        System.out.println("\u001B[32mJugador: \u001B[0m" + jugador.getNombre());
        System.out.println("Vida: " + jugador.getVida());
        System.out.println("Monocos: " + jugador.getMonocos());
        System.out.println("Ataques disponibles");
        System.out.println("  -" + jugador.getAtaqueString().get(0));
        System.out.println("  -" + jugador.getAtaqueString().get(1));
        System.out.println("  -" + jugador.getAtaqueString().get(2));
        System.out.println();
        System.out.println("\u001B[31mEnemigo 1: \u001B[0m" + JugadorManager.getJugadores().get(1).getNombre());
        System.out.println("Vida: " + JugadorManager.getJugadores().get(1).getVida());
        System.out.println();
        System.out.println("\u001B[31mEnemigo 2: \u001B[0m" + JugadorManager.getJugadores().get(2).getNombre());
        System.out.println("Vida: " + JugadorManager.getJugadores().get(2).getVida());
        System.out.println();
        System.out.println("\u001B[31mEnemigo 3: \u001B[0m" + JugadorManager.getJugadores().get(3).getNombre());
        System.out.println("Vida: " + JugadorManager.getJugadores().get(3).getVida());
    }

    public static String introducirEspacios(String current){
        String retorno = "";
        int espacios = 50 - (current.length());
        for (int i = 0; i < espacios; i++) {
            retorno += " ";
        }
        return retorno;
    }
}
