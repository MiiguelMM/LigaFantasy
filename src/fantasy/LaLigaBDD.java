package fantasy;

public class LaLigaBDD {
    static{
        // BARCELONA CREACION
    Equipo Barcelona = new Equipo("Barcelona", 85,88,81 );
    Main.Equipos_Liga.add(Barcelona);

    Jugador terStegen = new Jugador("Marc-André ter Stegen", "Portero", 91, 70, 85, "Épico");
    Barcelona.AñadirJugador(terStegen);
    Main.Jugadores_Liga.add(terStegen);

    Jugador kounde = new Jugador("Jules Koundé", "Lateral Derecho", 87, 65, 90, "Épico");
    Barcelona.AñadirJugador(kounde);
    Main.Jugadores_Liga.add(kounde);

    Jugador araujo = new Jugador("Ronald Araujo", "Central Derecho", 89, 85, 87, "Épico");
    Barcelona.AñadirJugador(araujo);
    Main.Jugadores_Liga.add(araujo);

    Jugador christensen = new Jugador("Andreas Christensen", "Central Izquierdo", 85, 80, 85, "Raro");
    Barcelona.AñadirJugador(christensen);
    Main.Jugadores_Liga.add(christensen);

    Jugador balde = new Jugador("Alejandro Balde", "Lateral Izquierdo", 84, 72, 89, "Raro");
    Barcelona.AñadirJugador(balde);
    Main.Jugadores_Liga.add(balde);

    Jugador busquets = new Jugador("Sergio Busquets", "Centrocampista Defensivo", 86, 80, 82, "Épico");
    Barcelona.AñadirJugador(busquets);
    Main.Jugadores_Liga.add(busquets);

    Jugador pedri = new Jugador("Pedri González", "Centrocampista Ofensivo", 87, 90, 88, "Épico");
    Barcelona.AñadirJugador(pedri);
    Main.Jugadores_Liga.add(pedri);

    Jugador deJong = new Jugador("Frenkie de Jong", "Centrocampista", 88, 84, 90, "Épico");
    Barcelona.AñadirJugador(deJong);
    Main.Jugadores_Liga.add(deJong);

    Jugador dembele = new Jugador("Ousmane Dembélé", "Extremo Derecho", 88, 87, 92, "Épico");
    Barcelona.AñadirJugador(dembele);
    Main.Jugadores_Liga.add(dembele);

    Jugador lewandowski = new Jugador("Robert Lewandowski", "Delantero", 92, 85, 95, "Épico");
    Barcelona.AñadirJugador(lewandowski);
    Main.Jugadores_Liga.add(lewandowski);

    Jugador raphinha = new Jugador("Raphinha", "Extremo Izquierdo", 86, 84, 89, "Raro");
    Barcelona.AñadirJugador(raphinha);
    Main.Jugadores_Liga.add(raphinha);

    //Real Madrid Creacion

    Equipo Real_Madrid = new Equipo("Real Madrid", 86,90,85 );
    Main.Equipos_Liga.add(Real_Madrid);

    Jugador courtois = new Jugador("Thibaut Courtois", "Portero", 90, 10, 90, "Raro");
    Main.Jugadores_Liga.add(courtois);
    Real_Madrid.Jugadores.add(courtois);

    Jugador carvajal = new Jugador("Dani Carvajal", "Defensa", 85, 60, 85, "Raro");
    Main.Jugadores_Liga.add(carvajal);
    Real_Madrid.Jugadores.add(carvajal);

    Jugador rudiger = new Jugador("Antonio Rüdiger", "Defensa", 86, 50, 86, "Raro");
    Main.Jugadores_Liga.add(rudiger);
    Real_Madrid.Jugadores.add(rudiger);

    Jugador alaba = new Jugador("David Alaba", "Defensa", 87, 70, 85, "Raro");
    Main.Jugadores_Liga.add(alaba);
    Real_Madrid.Jugadores.add(alaba);

    Jugador mendy = new Jugador("Ferland Mendy", "Defensa", 84, 60, 84, "Raro");
    Main.Jugadores_Liga.add(mendy);
    Real_Madrid.Jugadores.add(mendy);

    Jugador valverde = new Jugador("Federico Valverde", "Centrocampista", 87, 75, 85, "Raro");
    Main.Jugadores_Liga.add(valverde);
    Real_Madrid.Jugadores.add(valverde);

    Jugador modric = new Jugador("Luka Modrić", "Centrocampista", 89, 85, 80, "Épico");
    Main.Jugadores_Liga.add(modric);
    Real_Madrid.Jugadores.add(modric);

    Jugador bellingham = new Jugador("Jude Bellingham", "Centrocampista", 90, 85, 85, "Épico");
    Main.Jugadores_Liga.add(bellingham);
    Real_Madrid.Jugadores.add(bellingham);

    Jugador rodrygo = new Jugador("Rodrygo", "Delantero", 88, 88, 70, "Raro");
    Main.Jugadores_Liga.add(rodrygo);
    Real_Madrid.Jugadores.add(rodrygo);

    Jugador vinicius = new Jugador("Vinícius Júnior", "Delantero", 90, 90, 70, "Épico");
    Main.Jugadores_Liga.add(vinicius);
    Real_Madrid.Jugadores.add(vinicius);

    Jugador mbappe = new Jugador("Kylian Mbappé", "Delantero", 92, 92, 75, "Épico");
    Main.Jugadores_Liga.add(mbappe);
    Real_Madrid.Jugadores.add(mbappe);

    //Atletico 
    Equipo AtleticoMadrid = new Equipo("Atletico de Madrid", 0,0,0 );
    Main.Equipos_Liga.add(AtleticoMadrid);
    Jugador oblak = new Jugador("Jan Oblak", "Portero", 90, 75, 85, "Épico");
    AtleticoMadrid.AñadirJugador(oblak);
    Main.Jugadores_Liga.add(oblak);
    
    Jugador molina = new Jugador("Nahuel Molina", "Lateral Derecho", 84, 78, 86, "Raro");
    AtleticoMadrid.AñadirJugador(molina);
    Main.Jugadores_Liga.add(molina);
    
    Jugador gimenez = new Jugador("José María Giménez", "Central Derecho", 86, 82, 88, "Épico");
    AtleticoMadrid.AñadirJugador(gimenez);
    Main.Jugadores_Liga.add(gimenez);
    
    Jugador savic = new Jugador("Stefan Savić", "Central Izquierdo", 84, 80, 85, "Raro");
    AtleticoMadrid.AñadirJugador(savic);
    Main.Jugadores_Liga.add(savic);
    
    Jugador reinildo = new Jugador("Reinildo Mandava", "Lateral Izquierdo", 83, 76, 87, "Raro");
    AtleticoMadrid.AñadirJugador(reinildo);
    Main.Jugadores_Liga.add(reinildo);
    
    Jugador koke = new Jugador("Koke Resurrección", "Centrocampista Defensivo", 85, 84, 86, "Épico");
    AtleticoMadrid.AñadirJugador(koke);
    Main.Jugadores_Liga.add(koke);
    
    Jugador dePaul = new Jugador("Rodrigo De Paul", "Centrocampista", 86, 85, 87, "Épico");
    AtleticoMadrid.AñadirJugador(dePaul);
    Main.Jugadores_Liga.add(dePaul);
    
    Jugador saul = new Jugador("Saúl Ñíguez", "Centrocampista", 83, 82, 85, "Raro");
    AtleticoMadrid.AñadirJugador(saul);
    Main.Jugadores_Liga.add(saul);
    
    Jugador griezmann = new Jugador("Antoine Griezmann", "Extremo Derecho", 88, 90, 89, "Épico");
    AtleticoMadrid.AñadirJugador(griezmann);
    Main.Jugadores_Liga.add(griezmann);
    
    Jugador morata = new Jugador("Álvaro Morata", "Delantero", 85, 83, 88, "Épico");
    AtleticoMadrid.AñadirJugador(morata);
    Main.Jugadores_Liga.add(morata);
    
    Jugador correa = new Jugador("Ángel Correa", "Extremo Izquierdo", 84, 86, 87, "Raro");
    AtleticoMadrid.AñadirJugador(correa);
    Main.Jugadores_Liga.add(correa);
    
    //Getafe////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////
    Equipo Getafe = new Equipo("Getafe", 85,80,75);
    Main.Equipos_Liga.add(Getafe);
    
    Jugador davidSoria = new Jugador("David Soria", "Portero", 83, 75, 82, "Raro");
    Getafe.AñadirJugador(davidSoria);
    Main.Jugadores_Liga.add(davidSoria);

    Jugador damianSuarez = new Jugador("Damián Suárez", "Lateral Derecho", 81, 74, 80, "Común");
    Getafe.AñadirJugador(damianSuarez);
    Main.Jugadores_Liga.add(damianSuarez);

    Jugador djene = new Jugador("Djené Dakonam", "Central Derecho", 83, 80, 85, "Raro");
    Getafe.AñadirJugador(djene);
    Main.Jugadores_Liga.add(djene);

    Jugador mitrovic = new Jugador("Stefan Mitrović", "Central Izquierdo", 81, 77, 82, "Común");
    Getafe.AñadirJugador(mitrovic);
    Main.Jugadores_Liga.add(mitrovic);

    Jugador alvarez = new Jugador("Gastón Álvarez", "Lateral Izquierdo", 80, 73, 81, "Común");
    Getafe.AñadirJugador(alvarez);
    Main.Jugadores_Liga.add(alvarez);

    Jugador milla = new Jugador("Luis Milla", "Centrocampista Defensivo", 82, 79, 83, "Raro");
    Getafe.AñadirJugador(milla);
    Main.Jugadores_Liga.add(milla);

    Jugador maksimovic = new Jugador("Nemanja Maksimović", "Centrocampista", 83, 81, 84, "Raro");
    Getafe.AñadirJugador(maksimovic);
    Main.Jugadores_Liga.add(maksimovic);

    Jugador aleña = new Jugador("Carles Aleñá", "Centrocampista", 81, 79, 83, "Común");
    Getafe.AñadirJugador(aleña);
    Main.Jugadores_Liga.add(aleña);

    Jugador mayoral = new Jugador("Borja Mayoral", "Extremo Derecho", 83, 80, 85, "Raro");
    Getafe.AñadirJugador(mayoral);
    Main.Jugadores_Liga.add(mayoral);

    Jugador mata = new Jugador("Jaime Mata", "Delantero", 82, 78, 84, "Común");
    Getafe.AñadirJugador(mata);
    Main.Jugadores_Liga.add(mata);

    Jugador greenwood = new Jugador("Mason Greenwood", "Extremo Izquierdo", 85, 84, 87, "Épico");
    Getafe.AñadirJugador(greenwood);
    Main.Jugadores_Liga.add(greenwood);



    


    }
    
}
