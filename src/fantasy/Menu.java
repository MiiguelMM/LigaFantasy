package fantasy;

import java.util.Scanner;

public class Menu {
    boolean EquipoCreado = false;

    public Menu() {}

    public void primerMenu() {
        
        
        if (EquipoCreado == false) {
        Equipo tuEquipo = new Equipo();
        EquipoCreado=tuEquipo.Crear_Equipo();  
        tuEquipo.CalcularEstadisticas(Main.Equipos_Liga.get(19));
        
        
        Jornada jornada = new Jornada();
        jornada.crearCalendarioRoundRobinDoble(Main.Equipos_Liga);  
        
        System.out.println("Mucha suerte en primera division");
        
        }

        Jornada jornada = new Jornada();
           
        
        Scanner n = new Scanner(System.in);
        boolean salir = false;
        int eleccion = 0;

        while (!salir) {
        
            
            final String RESET = "\u001B[0m";
            final String BLUE = "\u001B[34m";
            final String BRIGHT_WHITE = "\u001B[97m";
            final String YELLOW = "\u001B[33m";
            final String GREEN = "\u001B[32m";

            System.out.println(BLUE + "╔════════════════════════════════════╗" + RESET);
            System.out.println(BRIGHT_WHITE + "║        FANTASY FOOTBALL            ║" + RESET);
            System.out.println(BLUE + "╠════════════════════════════════════╣" + RESET);
            System.out.println(YELLOW + "║  Nº  │          OPCIÓN             ║" + RESET);
            System.out.println(BLUE + "╠══════│═════════════════════════════╣" + RESET);
            System.out.println(GREEN + "║  1   │ Ver Clasificación           ║" + RESET);
            System.out.println(GREEN + "║  2   │ Ver Calendario              ║" + RESET);
            System.out.println(GREEN + "║  3   │ Simular Jornada             ║" + RESET);
            System.out.println(GREEN + "║  4   │ Tienda                      ║" + RESET);
            System.out.println(GREEN + "║  5   │ Ver Equipo                  ║" + RESET);
            System.out.println(GREEN + "║  6   │ Salir                       ║" + RESET);
            System.out.println(BLUE + "╚════════════════════════════════════╝" + RESET);
            System.out.print(YELLOW + "Seleccione una opción: " + RESET);




            eleccion = n.nextInt();

            switch(eleccion) {
                case 1:
                    jornada.ImprimirClasificacion(Main.Equipos_Liga);
                    break;
                case 2:
                    jornada.imprimirCalendario(Main.Jornadas_Creadas);
                    break;
                case 3:
                    jornada.SimularJornada(Main.Jornadas_Creadas);
                    break;
                case 4:
                    menuTienda();
                    break;
                case 5:
                    menuEquipo(Main.Equipos_Liga.get(19));
                    break;
                case 6:
                    System.out.println("Hasta luego");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }

    public void menuEquipo(Equipo tuEquipo) {
        Scanner n = new Scanner(System.in);
        boolean salir = false;
        int eleccion = 0;

        while (!salir) {
            final String RESET = "\u001B[0m";
            final String BLUE = "\u001B[34m";
            final String BRIGHT_WHITE = "\u001B[97m";
            final String YELLOW = "\u001B[33m";
            final String GREEN = "\u001B[32m";

            System.out.println(BLUE + "╔══════════════════════════════╗" + RESET);
            System.out.println(BRIGHT_WHITE + "║        MENÚ DE EQUIPO        ║" + RESET);
            System.out.println(BLUE + "╠══════════════════════════════╣" + RESET);
            System.out.println(YELLOW + "║  1 │ Ver todos tus jugadores ║" + RESET);
            System.out.println(GREEN + "║  2 │ Cambiar Titulares       ║" + RESET);
            System.out.println(GREEN + "║  3 │ Volver al menú principal║" + RESET);
            System.out.println(BLUE + "╚══════════════════════════════╝" + RESET);
            System.out.print(YELLOW + "Seleccione una opción: " + RESET);

            eleccion = n.nextInt();

            switch(eleccion) {
                case 1:
                    tuEquipo.VerJugadores(tuEquipo);
                    break;
                case 2:
                    
                    tuEquipo.CambiarAlineacion();
                    tuEquipo.CalcularEstadisticas(Main.Equipos_Liga.get(19));
                    break;
                case 3:
                    primerMenu();
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }

    public void menuTienda() {
        Scanner n = new Scanner(System.in);
        boolean salir = false;
        int eleccion = 0;
        Tienda tienda = new Tienda();
        

        while (!salir) {
            Equipo TuEquipo = Main.Equipos_Liga.get(19);
            int dinero = TuEquipo.getDinero();

            final String RESET = "\u001B[0m";
            final String BLUE = "\u001B[34m";
            final String BRIGHT_WHITE = "\u001B[97m";
            final String YELLOW = "\u001B[33m";
            final String GREEN = "\u001B[32m";



            System.out.println(BLUE + "╔════════════════════════════════╗" + RESET);
            System.out.println(BRIGHT_WHITE + "║            TIENDA              ║" + RESET);
            System.out.println(BLUE + "╠════════════════════════════════╣" + RESET);
            System.out.println(YELLOW + "║  Dinero actual: $ " + dinero + "         ║" + RESET);
            System.out.println(BLUE + "╠════════════════════════════════╣" + RESET);
            System.out.println(GREEN + "║  1  │ Sobre Común       -  300 ║" + RESET);
            System.out.println(GREEN + "║  2  │ Sobre Raro        -  600 ║" + RESET);
            System.out.println(GREEN + "║  3  │ Sobre Épico       - 1200 ║" + RESET);
            System.out.println(GREEN + "║  4  │ Sobre Legendario  - 2500 ║" + RESET);
            System.out.println(GREEN + "║  5  │ Volver                   ║" + RESET);
            System.out.println(BLUE + "╚════════════════════════════════╝" + RESET);
            System.out.print(YELLOW + "Seleccione una opción: " + RESET);


            
            eleccion = n.nextInt();

            switch(eleccion) {
                case 1:
                    tienda.ComprarSobreComun(Main.Jugadores_Liga);
                    break;
                case 2:
                    tienda.ComprarSobreRaro(Main.Jugadores_Liga);
                    break;
                case 3:
                    tienda.ComprarSobreEpico(Main.Jugadores_Liga);
                    break;
                case 4:
                    tienda.ComprarSobreLegendario(Main.Jugadores_Liga);
                    break;
                case 5:
                    primerMenu();
                    
                default:
                    System.out.println("Opción no válida");
            }
        }
    }
}
