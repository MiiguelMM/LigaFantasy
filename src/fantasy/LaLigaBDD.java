package fantasy;


public class LaLigaBDD {
    static{
        Jugador falcaoo = new Jugador("Radamel Falcao", "Delantero Centro", 84, 86, 72, "Legendario");
        Main.Jugadores_Liga.add(falcaoo);
        Jugador garciaa = new Jugador("Álvaro García", "Extremo Izquierdo", 85, 84, 74, "Épico");
        Main.Jugadores_Liga.add(garciaa);
        Jugador raphinhaa = new Jugador("Raphinha", "Extremo Derecho", 87, 88, 80, "Épico");
        Main.Jugadores_Liga.add(raphinhaa);
        Jugador palazonn = new Jugador("Isi Palazón", "Mediocentro Ofensivo", 86, 85, 78, "Legendario");
        Main.Jugadores_Liga.add(palazonn);
        Jugador ruizz = new Jugador("Sergio Ruiz", "Mediocentro", 82, 76, 80, "Raro");
        Main.Jugadores_Liga.add(ruizz);
        Jugador dormerr = new Jugador("Iddrisu Baba", "Centrocampista Defensivo", 82, 70, 83, "Raro");
        Main.Jugadores_Liga.add(dormerr);
        Jugador baldee = new Jugador("Alejandro Balde", "Lateral Izquierdo", 85, 75, 86, "Épico");
        Main.Jugadores_Liga.add(baldee);
        Jugador maffeeo = new Jugador("Pablo Maffeo", "Lateral Derecho", 82, 72, 83, "Raro");
        Main.Jugadores_Liga.add(maffeeo);
        Jugador railloo = new Jugador("Antonio Raíllo", "Central Derecho", 84, 55, 85, "Épico");
        Main.Jugadores_Liga.add(railloo);
        Jugador torrentee = new Jugador("Raúl Torrente", "Central Derecho", 82, 55, 83, "Raro");
        Main.Jugadores_Liga.add(torrentee);
        Jugador bono = new Jugador("Yassine Bounou", "Portero", 86, 35, 87, "Épico");
        Main.Jugadores_Liga.add(bono);


        // CREACIÓN DEL EQUIPO
Equipo Mallorca = new Equipo("RCD Mallorca", 75, 75, 75);
Main.Equipos_Liga.add(Mallorca);

// JUGADORES (11)
// Portero
Jugador rajkovic = new Jugador("Predrag Rajković", "Portero", 78, 30, 78, "Común");
Mallorca.AñadirJugador(rajkovic);
Main.Jugadores_Liga.add(rajkovic);

// Defensas
Jugador raillo = new Jugador("Antonio Raíllo", "Central Derecho", 84, 55, 85, "Épico");
Mallorca.AñadirJugador(raillo);
Main.Jugadores_Liga.add(raillo);

Jugador valjent = new Jugador("Martin Valjent", "Central Izquierdo", 83, 50, 84, "Raro");
Mallorca.AñadirJugador(valjent);
Main.Jugadores_Liga.add(valjent);

Jugador maffeo = new Jugador("Pablo Maffeo", "Lateral Derecho", 82, 72, 83, "Raro");
Mallorca.AñadirJugador(maffeo);
Main.Jugadores_Liga.add(maffeo);

Jugador costa = new Jugador("Jaume Costa", "Lateral Izquierdo", 81, 68, 82, "Común");
Mallorca.AñadirJugador(costa);
Main.Jugadores_Liga.add(costa);

// Centrocampistas
Jugador rodriguez = new Jugador("Dani Rodríguez", "Centrocampista", 86, 84, 82, "Legendario");
Mallorca.AñadirJugador(rodriguez);
Main.Jugadores_Liga.add(rodriguez);

Jugador morlanes = new Jugador("Manu Morlanes", "Mediocentro", 83, 78, 81, "Épico");
Mallorca.AñadirJugador(morlanes);
Main.Jugadores_Liga.add(morlanes);

Jugador dormer = new Jugador("Iddrisu Baba", "Centrocampista Defensivo", 82, 70, 83, "Raro");
Mallorca.AñadirJugador(dormer);
Main.Jugadores_Liga.add(dormer);

// Delanteros
Jugador muriqi = new Jugador("Vedat Muriqi", "Delantero Centro", 87, 88, 74, "Legendario");
Mallorca.AñadirJugador(muriqi);
Main.Jugadores_Liga.add(muriqi);

Jugador sanchez = new Jugador("Ángel Sánchez", "Extremo Derecho", 84, 85, 72, "Épico");
Mallorca.AñadirJugador(sanchez);
Main.Jugadores_Liga.add(sanchez);

Jugador prats = new Jugador("Abdon Prats", "Delantero", 82, 83, 70, "Raro");
Mallorca.AñadirJugador(prats);
Main.Jugadores_Liga.add(prats);
        // CREACIÓN DEL EQUIPO
Equipo Rayo = new Equipo("Rayo Vallecano", 79, 77, 80);
Main.Equipos_Liga.add(Rayo);

// JUGADORES (11)
// Portero
Jugador dimitrievski = new Jugador("Stole Dimitrievski", "Portero", 85, 35, 86, "Épico");
Rayo.AñadirJugador(dimitrievski);
Main.Jugadores_Liga.add(dimitrievski);

// Defensas
Jugador balliu = new Jugador("Iván Balliu", "Lateral Derecho", 83, 70, 84, "Raro");
Rayo.AñadirJugador(balliu);
Main.Jugadores_Liga.add(balliu);

Jugador lejeune = new Jugador("Florian Lejeune", "Central Derecho", 84, 60, 85, "Épico");
Rayo.AñadirJugador(lejeune);
Main.Jugadores_Liga.add(lejeune);

Jugador catena = new Jugador("Alejandro Catena", "Central Izquierdo", 82, 55, 83, "Raro");
Rayo.AñadirJugador(catena);
Main.Jugadores_Liga.add(catena);

Jugador espino = new Jugador("José Ángel Pozo", "Lateral Izquierdo", 81, 68, 82, "Común");
Rayo.AñadirJugador(espino);
Main.Jugadores_Liga.add(espino);

// Centrocampistas
Jugador valentin = new Jugador("Óscar Valentín", "Centrocampista Defensivo", 83, 72, 84, "Raro");
Rayo.AñadirJugador(valentin);
Main.Jugadores_Liga.add(valentin);

Jugador comesaña = new Jugador("Pathé Ciss", "Centrocampista", 82, 75, 81, "Común");
Rayo.AñadirJugador(comesaña);
Main.Jugadores_Liga.add(comesaña);

Jugador palazon = new Jugador("Isi Palazón", "Mediocentro Ofensivo", 86, 85, 78, "Legendario");
Rayo.AñadirJugador(palazon);
Main.Jugadores_Liga.add(palazon);

// Delanteros
Jugador falcao = new Jugador("Radamel Falcao", "Delantero Centro", 84, 86, 72, "Legendario");
Rayo.AñadirJugador(falcao);
Main.Jugadores_Liga.add(falcao);

Jugador garcia = new Jugador("Álvaro García", "Extremo Izquierdo", 85, 84, 74, "Épico");
Rayo.AñadirJugador(garcia);
Main.Jugadores_Liga.add(garcia);

Jugador trejo = new Jugador("Randy Nteka", "Extremo Derecho", 83, 82, 76, "Raro");
Rayo.AñadirJugador(trejo);
Main.Jugadores_Liga.add(trejo);
        
        // CREACIÓN DEL EQUIPO
Equipo Granada = new Equipo("Granada CF", 78, 77, 79);
Main.Equipos_Liga.add(Granada);

// JUGADORES (11)
// Portero
Jugador maximiano = new Jugador("André Ferreira", "Portero", 84, 35, 85, "Épico");
Granada.AñadirJugador(maximiano);
Main.Jugadores_Liga.add(maximiano);

// Defensas
Jugador torrente = new Jugador("Raúl Torrente", "Central Derecho", 82, 55, 83, "Raro");
Granada.AñadirJugador(torrente);
Main.Jugadores_Liga.add(torrente);

Jugador rubio = new Jugador("Miguel Rubio", "Central Izquierdo", 81, 50, 82, "Común");
Granada.AñadirJugador(rubio);
Main.Jugadores_Liga.add(rubio);

Jugador neva = new Jugador("Carlos Neva", "Lateral Izquierdo", 83, 70, 81, "Raro");
Granada.AñadirJugador(neva);
Main.Jugadores_Liga.add(neva);

Jugador sanchezz = new Jugador("Ricard Sánchez", "Lateral Derecho", 80, 68, 80, "Común");
Granada.AñadirJugador(sanchezz);
Main.Jugadores_Liga.add(sanchezz);

// Centrocampistas
Jugador villar = new Jugador("Gonzalo Villar", "Centrocampista", 84, 78, 82, "Épico");
Granada.AñadirJugador(villar);
Main.Jugadores_Liga.add(villar);

Jugador ruiz = new Jugador("Sergio Ruiz", "Mediocentro", 82, 76, 80, "Raro");
Granada.AñadirJugador(ruiz);
Main.Jugadores_Liga.add(ruiz);

Jugador zaragoza = new Jugador("Bryan Zaragoza", "Extremo Izquierdo", 85, 86, 74, "Legendario");
Granada.AñadirJugador(zaragoza);
Main.Jugadores_Liga.add(zaragoza);

// Delanteros
Jugador uzuni = new Jugador("Myrto Uzuni", "Delantero Centro", 86, 87, 72, "Legendario");
Granada.AñadirJugador(uzuni);
Main.Jugadores_Liga.add(uzuni);

Jugador boye = new Jugador("Lucas Boyé", "Delantero", 83, 84, 70, "Épico");
Granada.AñadirJugador(boye);
Main.Jugadores_Liga.add(boye);

Jugador puertas = new Jugador("Antonio Puertas", "Extremo Derecho", 82, 83, 74, "Raro");
Granada.AñadirJugador(puertas);
Main.Jugadores_Liga.add(puertas);
// CREACIÓN DEL EQUIPO
Equipo LasPalmas = new Equipo("UD Las Palmas", 76, 75, 77);
Main.Equipos_Liga.add(LasPalmas);

// JUGADORES (11)
// Portero
Jugador valles = new Jugador("Álvaro Valles", "Portero", 82, 30, 83, "Épico");
LasPalmas.AñadirJugador(valles);
Main.Jugadores_Liga.add(valles);

// Defensas
Jugador marmol = new Jugador("Mika Mármol", "Central Derecho", 83, 55, 84, "Raro");
LasPalmas.AñadirJugador(marmol);
Main.Jugadores_Liga.add(marmol);

Jugador suarez = new Jugador("Álex Suárez", "Central Izquierdo", 81, 50, 82, "Común");
LasPalmas.AñadirJugador(suarez);
Main.Jugadores_Liga.add(suarez);

Jugador cardona = new Jugador("Sergi Cardona", "Lateral Izquierdo", 82, 70, 81, "Raro");
LasPalmas.AñadirJugador(cardona);
Main.Jugadores_Liga.add(cardona);

Jugador sinkgraven = new Jugador("Daley Sinkgraven", "Lateral Derecho", 80, 68, 80, "Común");
LasPalmas.AñadirJugador(sinkgraven);
Main.Jugadores_Liga.add(sinkgraven);

// Centrocampistas
Jugador kirian = new Jugador("Kirian Rodríguez", "Centrocampista", 85, 78, 83, "Legendario");
LasPalmas.AñadirJugador(kirian);
Main.Jugadores_Liga.add(kirian);

Jugador perrone = new Jugador("Maximo Perrone", "Mediocentro", 83, 76, 82, "Épico");
LasPalmas.AñadirJugador(perrone);
Main.Jugadores_Liga.add(perrone);

Jugador moleiro = new Jugador("Alberto Moleiro", "Mediocentro Ofensivo", 86, 87, 76, "Legendario");
LasPalmas.AñadirJugador(moleiro);
Main.Jugadores_Liga.add(moleiro);

// Delanteros
Jugador munir = new Jugador("Munir El Haddadi", "Delantero Centro", 84, 85, 72, "Épico");
LasPalmas.AñadirJugador(munir);
Main.Jugadores_Liga.add(munir);

Jugador sandro = new Jugador("Sandro Ramírez", "Extremo Derecho", 82, 83, 70, "Raro");
LasPalmas.AñadirJugador(sandro);
Main.Jugadores_Liga.add(sandro);

Jugador marcardona = new Jugador("Marc Cardona", "Delantero", 81, 82, 68, "Común");
LasPalmas.AñadirJugador(marcardona);
Main.Jugadores_Liga.add(marcardona);
        // CREACIÓN DEL EQUIPO
Equipo Girona = new Equipo("Girona FC", 80, 81, 79);
Main.Equipos_Liga.add(Girona);

// JUGADORES (11)
// Portero
Jugador gazzaniga = new Jugador("Paulo Gazzaniga", "Portero", 84, 35, 85, "Épico");
Girona.AñadirJugador(gazzaniga);
Main.Jugadores_Liga.add(gazzaniga);

// Defensas
Jugador martinez = new Jugador("Arnau Martínez", "Lateral Derecho", 83, 72, 82, "Épico");
Girona.AñadirJugador(martinez);
Main.Jugadores_Liga.add(martinez);

Jugador juanpe = new Jugador("Juanpe", "Central Derecho", 82, 58, 83, "Raro");
Girona.AñadirJugador(juanpe);
Main.Jugadores_Liga.add(juanpe);

Jugador davidLopez = new Jugador("David López", "Central Izquierdo", 83, 60, 84, "Raro");
Girona.AñadirJugador(davidLopez);
Main.Jugadores_Liga.add(davidLopez);

Jugador gutierrez = new Jugador("Miguel Gutiérrez", "Lateral Izquierdo", 84, 75, 82, "Épico");
Girona.AñadirJugador(gutierrez);
Main.Jugadores_Liga.add(gutierrez);

// Centrocampistas
Jugador aleixGarcia = new Jugador("Aleix García", "Centrocampista", 86, 84, 82, "Legendario");
Girona.AñadirJugador(aleixGarcia);
Main.Jugadores_Liga.add(aleixGarcia);

Jugador herrera = new Jugador("Yangel Herrera", "Centrocampista Defensivo", 83, 78, 84, "Épico");
Girona.AñadirJugador(herrera);
Main.Jugadores_Liga.add(herrera);

Jugador tsygankov = new Jugador("Viktor Tsygankov", "Extremo Derecho", 85, 86, 76, "Épico");
Girona.AñadirJugador(tsygankov);
Main.Jugadores_Liga.add(tsygankov);

// Delanteros
Jugador stuani = new Jugador("Cristhian Stuani", "Delantero Centro", 87, 89, 74, "Legendario");
Girona.AñadirJugador(stuani);
Main.Jugadores_Liga.add(stuani);

Jugador savio = new Jugador("Sávio", "Extremo Izquierdo", 84, 85, 72, "Épico");
Girona.AñadirJugador(savio);
Main.Jugadores_Liga.add(savio);

Jugador castellanos = new Jugador("Valentín Castellanos", "Delantero", 82, 83, 70, "Raro");
Girona.AñadirJugador(castellanos);
Main.Jugadores_Liga.add(castellanos);
        // CREACIÓN DEL EQUIPO
Equipo Cadiz = new Equipo("Cádiz CF", 76, 75, 77);
Main.Equipos_Liga.add(Cadiz);

// JUGADORES (11)
// Portero
Jugador ledesma = new Jugador("Jeremías Ledesma", "Portero", 83, 30, 84, "Épico");
Cadiz.AñadirJugador(ledesma);
Main.Jugadores_Liga.add(ledesma);

// Defensas
Jugador fali = new Jugador("Fali", "Central Derecho", 82, 55, 83, "Raro");
Cadiz.AñadirJugador(fali);
Main.Jugadores_Liga.add(fali);

Jugador chust = new Jugador("Víctor Chust", "Central Izquierdo", 80, 50, 81, "Común");
Cadiz.AñadirJugador(chust);
Main.Jugadores_Liga.add(chust);

Jugador carcelen = new Jugador("Iza Carcelén", "Lateral Derecho", 81, 68, 80, "Raro");
Cadiz.AñadirJugador(carcelen);
Main.Jugadores_Liga.add(carcelen);

Jugador espinoo = new Jugador("Alfonso Espino", "Lateral Izquierdo", 79, 65, 80, "Común");
Cadiz.AñadirJugador(espinoo);
Main.Jugadores_Liga.add(espinoo);

// Centrocampistas
Jugador alcaraz = new Jugador("Rubén Alcaraz", "Centrocampista Defensivo", 82, 72, 81, "Raro");
Cadiz.AñadirJugador(alcaraz);
Main.Jugadores_Liga.add(alcaraz);

Jugador alex = new Jugador("Álex Fernández", "Centrocampista", 83, 75, 80, "Épico");
Cadiz.AñadirJugador(alex);
Main.Jugadores_Liga.add(alex);

Jugador sanEmeterio = new Jugador("Fede San Emeterio", "Mediocentro", 80, 78, 78, "Raro");
Cadiz.AñadirJugador(sanEmeterio);
Main.Jugadores_Liga.add(sanEmeterio);

// Delanteros
Jugador negredo = new Jugador("Álvaro Negredo", "Delantero Centro", 84, 83, 72, "Legendario");
Cadiz.AñadirJugador(negredo);
Main.Jugadores_Liga.add(negredo);

Jugador marti = new Jugador("Roger Martí", "Delantero", 82, 84, 70, "Épico");
Cadiz.AñadirJugador(marti);
Main.Jugadores_Liga.add(marti);

Jugador ramos = new Jugador("Chris Ramos", "Extremo Derecho", 79, 80, 68, "Común");
Cadiz.AñadirJugador(ramos);
Main.Jugadores_Liga.add(ramos);
        // CREACIÓN DEL EQUIPO
Equipo Almeria = new Equipo("UD Almería", 76, 75, 77);
Main.Equipos_Liga.add(Almeria);

// JUGADORES (11)
// Portero
Jugador fernando = new Jugador("Fernando Martínez", "Portero", 82, 30, 83, "Raro");
Almeria.AñadirJugador(fernando);
Main.Jugadores_Liga.add(fernando);

// Defensas
Jugador chumi = new Jugador("Chumi", "Central Derecho", 78, 55, 79, "Común");
Almeria.AñadirJugador(chumi);
Main.Jugadores_Liga.add(chumi);

Jugador babic = new Jugador("Srdjan Babić", "Central Izquierdo", 79, 50, 80, "Común");
Almeria.AñadirJugador(babic);
Main.Jugadores_Liga.add(babic);

Jugador centelles = new Jugador("Sergio Akieme", "Lateral Izquierdo", 80, 68, 79, "Raro");
Almeria.AñadirJugador(centelles);
Main.Jugadores_Liga.add(centelles);

Jugador pozo = new Jugador("Alejandro Pozo", "Lateral Derecho", 77, 70, 78, "Común");
Almeria.AñadirJugador(pozo);
Main.Jugadores_Liga.add(pozo);

// Centrocampistas
Jugador robertone = new Jugador("Lucas Robertone", "Centrocampista", 83, 77, 79, "Épico");
Almeria.AñadirJugador(robertone);
Main.Jugadores_Liga.add(robertone);

Jugador embarba = new Jugador("Adrián Embarba", "Extremo Derecho", 81, 80, 72, "Raro");
Almeria.AñadirJugador(embarba);
Main.Jugadores_Liga.add(embarba);

Jugador costaa = new Jugador("Largie Ramazani", "Extremo Izquierdo", 82, 84, 70, "Raro");
Almeria.AñadirJugador(costaa);
Main.Jugadores_Liga.add(costaa);

// Delanteros
Jugador melero = new Jugador("Gonzalo Melero", "Mediocentro Ofensivo", 80, 82, 74, "Raro");
Almeria.AñadirJugador(melero);
Main.Jugadores_Liga.add(melero);

Jugador suarezz = new Jugador("Luis Suárez", "Delantero Centro", 84, 85, 72, "Épico");
Almeria.AñadirJugador(suarezz);
Main.Jugadores_Liga.add(suarezz);

Jugador lazarito = new Jugador("Lázaro", "Delantero", 79, 80, 68, "Común");
Almeria.AñadirJugador(lazarito);
Main.Jugadores_Liga.add(lazarito);
        // CREACIÓN DEL EQUIPO
Equipo AtleticoMadrid = new Equipo("Atlético de Madrid", 85, 83, 86);
Main.Equipos_Liga.add(AtleticoMadrid);

// JUGADORES (11)
// Portero
Jugador oblak = new Jugador("Jan Oblak", "Portero", 89, 40, 90, "Legendario");
AtleticoMadrid.AñadirJugador(oblak);
Main.Jugadores_Liga.add(oblak);

// Defensas
Jugador gimenez = new Jugador("José Giménez", "Central Derecho", 86, 65, 88, "Épico");
AtleticoMadrid.AñadirJugador(gimenez);
Main.Jugadores_Liga.add(gimenez);

Jugador savic = new Jugador("Stefan Savić", "Central Izquierdo", 84, 60, 86, "Raro");
AtleticoMadrid.AñadirJugador(savic);
Main.Jugadores_Liga.add(savic);

Jugador molina = new Jugador("Nahuel Molina", "Lateral Derecho", 83, 75, 82, "Raro");
AtleticoMadrid.AñadirJugador(molina);
Main.Jugadores_Liga.add(molina);

Jugador hermoso = new Jugador("Mario Hermoso", "Lateral Izquierdo", 82, 70, 83, "Común");
AtleticoMadrid.AñadirJugador(hermoso);
Main.Jugadores_Liga.add(hermoso);

// Centrocampistas
Jugador koke = new Jugador("Koke Resurrección", "Centrocampista Defensivo", 87, 78, 85, "Legendario");
AtleticoMadrid.AñadirJugador(koke);
Main.Jugadores_Liga.add(koke);

Jugador dePaul = new Jugador("Rodrigo De Paul", "Centrocampista Ofensivo", 85, 80, 82, "Épico");
AtleticoMadrid.AñadirJugador(dePaul);
Main.Jugadores_Liga.add(dePaul);

Jugador llorente = new Jugador("Marcos Llorente", "Mediocentro", 84, 82, 80, "Épico");
AtleticoMadrid.AñadirJugador(llorente);
Main.Jugadores_Liga.add(llorente);

// Delanteros
Jugador griezmann = new Jugador("Antoine Griezmann", "Segundo Delantero", 88, 87, 75, "Legendario");
AtleticoMadrid.AñadirJugador(griezmann);
Main.Jugadores_Liga.add(griezmann);

Jugador morata = new Jugador("Álvaro Morata", "Delantero Centro", 84, 85, 72, "Raro");
AtleticoMadrid.AñadirJugador(morata);
Main.Jugadores_Liga.add(morata);

Jugador correa = new Jugador("Ángel Correa", "Extremo Derecho", 83, 84, 70, "Raro");
AtleticoMadrid.AñadirJugador(correa);
Main.Jugadores_Liga.add(correa);
// CREACIÓN DEL EQUIPO
Equipo Sevilla = new Equipo("Sevilla FC", 83, 81, 84);
Main.Equipos_Liga.add(Sevilla);

// JUGADORES (11)
// Portero
Jugador bonoo = new Jugador("Yassine Bounou", "Portero", 86, 35, 87, "Épico");
Sevilla.AñadirJugador(bonoo);
Main.Jugadores_Liga.add(bonoo);

// Defensas
Jugador navas = new Jugador("Jesús Navas", "Lateral Derecho", 84, 72, 85, "Legendario");
Sevilla.AñadirJugador(navas);
Main.Jugadores_Liga.add(navas);

Jugador badé = new Jugador("Loïc Badé", "Central Derecho", 83, 60, 84, "Raro");
Sevilla.AñadirJugador(badé);
Main.Jugadores_Liga.add(badé);

Jugador marcao = new Jugador("Marcão", "Central Izquierdo", 82, 58, 83, "Común");
Sevilla.AñadirJugador(marcao);
Main.Jugadores_Liga.add(marcao);

Jugador acuna = new Jugador("Marcos Acuña", "Lateral Izquierdo", 85, 75, 84, "Épico");
Sevilla.AñadirJugador(acuna);
Main.Jugadores_Liga.add(acuna);

// Centrocampistas
Jugador rakitic = new Jugador("Ivan Rakitić", "Centrocampista", 85, 80, 82, "Legendario");
Sevilla.AñadirJugador(rakitic);
Main.Jugadores_Liga.add(rakitic);

Jugador jordan = new Jugador("Joan Jordán", "Mediocentro", 82, 77, 80, "Raro");
Sevilla.AñadirJugador(jordan);
Main.Jugadores_Liga.add(jordan);

Jugador fernandoo = new Jugador("Fernando Reges", "Centrocampista Defensivo", 83, 70, 84, "Raro");
Sevilla.AñadirJugador(fernandoo);
Main.Jugadores_Liga.add(fernandoo);

// Delanteros
Jugador ocampos = new Jugador("Lucas Ocampos", "Extremo Derecho", 84, 83, 75, "Épico");
Sevilla.AñadirJugador(ocampos);
Main.Jugadores_Liga.add(ocampos);

Jugador enNesyri = new Jugador("Youssef En-Nesyri", "Delantero Centro", 83, 84, 70, "Raro");
Sevilla.AñadirJugador(enNesyri);
Main.Jugadores_Liga.add(enNesyri);

Jugador lamela = new Jugador("Érik Lamela", "Extremo Izquierdo", 82, 82, 72, "Común");
Sevilla.AñadirJugador(lamela);
Main.Jugadores_Liga.add(lamela);
// CREACIÓN DEL EQUIPO
Equipo Villarreal = new Equipo("Villarreal CF", 84, 85, 82);
Main.Equipos_Liga.add(Villarreal);

// JUGADORES (11)
// Portero
Jugador rulli = new Jugador("Gerónimo Rulli", "Portero", 85, 40, 84, "Épico");
Villarreal.AñadirJugador(rulli);
Main.Jugadores_Liga.add(rulli);

// Defensas
Jugador foyth = new Jugador("Juan Foyth", "Lateral Derecho", 84, 73, 83, "Épico");
Villarreal.AñadirJugador(foyth);
Main.Jugadores_Liga.add(foyth);

Jugador albiol = new Jugador("Raúl Albiol", "Central Derecho", 83, 60, 84, "Raro");
Villarreal.AñadirJugador(albiol);
Main.Jugadores_Liga.add(albiol);

Jugador torres = new Jugador("Pau Torres", "Central Izquierdo", 86, 65, 87, "Legendario");
Villarreal.AñadirJugador(torres);
Main.Jugadores_Liga.add(torres);

Jugador pedraza = new Jugador("Alfonso Pedraza", "Lateral Izquierdo", 82, 75, 80, "Raro");
Villarreal.AñadirJugador(pedraza);
Main.Jugadores_Liga.add(pedraza);

// Centrocampistas
Jugador parejo = new Jugador("Dani Parejo", "Centrocampista", 87, 83, 82, "Legendario");
Villarreal.AñadirJugador(parejo);
Main.Jugadores_Liga.add(parejo);

Jugador capoue = new Jugador("Étienne Capoue", "Centrocampista Defensivo", 83, 75, 82, "Raro");
Villarreal.AñadirJugador(capoue);
Main.Jugadores_Liga.add(capoue);

Jugador baena = new Jugador("Álex Baena", "Mediocentro Ofensivo", 84, 86, 74, "Épico");
Villarreal.AñadirJugador(baena);
Main.Jugadores_Liga.add(baena);

// Delanteros
Jugador moreno = new Jugador("Gerard Moreno", "Delantero Centro", 88, 89, 72, "Legendario");
Villarreal.AñadirJugador(moreno);
Main.Jugadores_Liga.add(moreno);

Jugador chukwueze = new Jugador("Samuel Chukwueze", "Extremo Derecho", 85, 87, 70, "Épico");
Villarreal.AñadirJugador(chukwueze);
Main.Jugadores_Liga.add(chukwueze);

Jugador danjuma = new Jugador("Arnaut Danjuma", "Extremo Izquierdo", 84, 85, 68, "Raro");
Villarreal.AñadirJugador(danjuma);
Main.Jugadores_Liga.add(danjuma);
// CREACIÓN DEL EQUIPO
Equipo RealSociedad = new Equipo("Real Sociedad", 83, 82, 83);
Main.Equipos_Liga.add(RealSociedad);

// JUGADORES (11)
// Portero
Jugador remiro = new Jugador("Álex Remiro", "Portero", 84, 30, 85, "Épico");
RealSociedad.AñadirJugador(remiro);
Main.Jugadores_Liga.add(remiro);

// Defensas
Jugador gorosabel = new Jugador("Andoni Gorosabel", "Lateral Derecho", 82, 70, 83, "Raro");
RealSociedad.AñadirJugador(gorosabel);
Main.Jugadores_Liga.add(gorosabel);

Jugador leNormand = new Jugador("Robin Le Normand", "Central Derecho", 85, 60, 86, "Épico");
RealSociedad.AñadirJugador(leNormand);
Main.Jugadores_Liga.add(leNormand);

Jugador zubeldia = new Jugador("Igor Zubeldia", "Central Izquierdo", 83, 58, 84, "Raro");
RealSociedad.AñadirJugador(zubeldia);
Main.Jugadores_Liga.add(zubeldia);

Jugador aihen = new Jugador("Aihen Muñoz", "Lateral Izquierdo", 81, 68, 82, "Común");
RealSociedad.AñadirJugador(aihen);
Main.Jugadores_Liga.add(aihen);

// Centrocampistas
Jugador zubimendi = new Jugador("Martín Zubimendi", "Centrocampista Defensivo", 86, 75, 85, "Legendario");
RealSociedad.AñadirJugador(zubimendi);
Main.Jugadores_Liga.add(zubimendi);

Jugador merino = new Jugador("Mikel Merino", "Centrocampista", 84, 78, 83, "Épico");
RealSociedad.AñadirJugador(merino);
Main.Jugadores_Liga.add(merino);

Jugador brais = new Jugador("Brais Méndez", "Centrocampista Ofensivo", 83, 82, 76, "Raro");
RealSociedad.AñadirJugador(brais);
Main.Jugadores_Liga.add(brais);

// Delanteros
Jugador oyarzabal = new Jugador("Mikel Oyarzabal", "Extremo Izquierdo", 87, 86, 72, "Legendario");
RealSociedad.AñadirJugador(oyarzabal);
Main.Jugadores_Liga.add(oyarzabal);

Jugador kubo = new Jugador("Takefusa Kubo", "Extremo Derecho", 85, 85, 70, "Épico");
RealSociedad.AñadirJugador(kubo);
Main.Jugadores_Liga.add(kubo);

Jugador sorloth = new Jugador("Alexander Sørloth", "Delantero Centro", 84, 84, 68, "Raro");
RealSociedad.AñadirJugador(sorloth);
Main.Jugadores_Liga.add(sorloth);
// CREACIÓN DEL EQUIPO
Equipo Betis = new Equipo("Real Betis", 82, 83, 80);
Main.Equipos_Liga.add(Betis);

// JUGADORES (11)
// Portero
Jugador bravo = new Jugador("Claudio Bravo", "Portero", 82, 35, 83, "Raro");
Betis.AñadirJugador(bravo);
Main.Jugadores_Liga.add(bravo);

// Defensas
Jugador sabaly = new Jugador("Youssouf Sabaly", "Lateral Derecho", 83, 72, 82, "Raro");
Betis.AñadirJugador(sabaly);
Main.Jugadores_Liga.add(sabaly);

Jugador pezzella = new Jugador("Germán Pezzella", "Central Derecho", 84, 60, 85, "Épico");
Betis.AñadirJugador(pezzella);
Main.Jugadores_Liga.add(pezzella);

Jugador felipe = new Jugador("Luiz Felipe", "Central Izquierdo", 82, 58, 83, "Común");
Betis.AñadirJugador(felipe);
Main.Jugadores_Liga.add(felipe);

Jugador abner = new Jugador("Abner Vinícius", "Lateral Izquierdo", 81, 70, 80, "Común");
Betis.AñadirJugador(abner);
Main.Jugadores_Liga.add(abner);

// Centrocampistas
Jugador canales = new Jugador("Sergio Canales", "Centrocampista", 85, 84, 78, "Legendario");
Betis.AñadirJugador(canales);
Main.Jugadores_Liga.add(canales);

Jugador rodri = new Jugador("Rodri Sánchez", "Mediocentro", 82, 77, 80, "Raro");
Betis.AñadirJugador(rodri);
Main.Jugadores_Liga.add(rodri);

Jugador guardado = new Jugador("Andrés Guardado", "Centrocampista Defensivo", 81, 70, 82, "Común");
Betis.AñadirJugador(guardado);
Main.Jugadores_Liga.add(guardado);

// Delanteros
Jugador fekir = new Jugador("Nabil Fekir", "Mediapunta", 86, 87, 74, "Legendario");
Betis.AñadirJugador(fekir);
Main.Jugadores_Liga.add(fekir);

Jugador luiz = new Jugador("Luiz Henrique", "Extremo Derecho", 83, 84, 70, "Épico");
Betis.AñadirJugador(luiz);
Main.Jugadores_Liga.add(luiz);

Jugador jose = new Jugador("Borja Iglesias", "Delantero Centro", 84, 83, 72, "Épico");
Betis.AñadirJugador(jose);
Main.Jugadores_Liga.add(jose);
// CREACIÓN DEL EQUIPO
Equipo Athletic = new Equipo("Athletic Club", 82, 81, 83);
Main.Equipos_Liga.add(Athletic);

// JUGADORES (11)
// Portero
Jugador unaiSimon = new Jugador("Unai Simón", "Portero", 87, 40, 88, "Legendario");
Athletic.AñadirJugador(unaiSimon);
Main.Jugadores_Liga.add(unaiSimon);

// Defensas
Jugador deMarcos = new Jugador("Óscar de Marcos", "Lateral Derecho", 83, 72, 84, "Raro");
Athletic.AñadirJugador(deMarcos);
Main.Jugadores_Liga.add(deMarcos);

Jugador yeray = new Jugador("Yeray Álvarez", "Central Derecho", 85, 65, 86, "Épico");
Athletic.AñadirJugador(yeray);
Main.Jugadores_Liga.add(yeray);

Jugador inigo = new Jugador("Iñigo Martínez", "Central Izquierdo", 86, 60, 87, "Legendario");
Athletic.AñadirJugador(inigo);
Main.Jugadores_Liga.add(inigo);

Jugador balenziagaa = new Jugador("Mikel Balenziaga", "Lateral Izquierdo", 81, 68, 82, "Común");
Athletic.AñadirJugador(balenziagaa);
Main.Jugadores_Liga.add(balenziagaa);

// Centrocampistas
Jugador vesga = new Jugador("Mikel Vesga", "Centrocampista Defensivo", 83, 75, 84, "Raro");
Athletic.AñadirJugador(vesga);
Main.Jugadores_Liga.add(vesga);

Jugador sancet = new Jugador("Oihan Sancet", "Mediocentro Ofensivo", 84, 82, 78, "Épico");
Athletic.AñadirJugador(sancet);
Main.Jugadores_Liga.add(sancet);

Jugador dGarcia = new Jugador("Dani García", "Centrocampista", 82, 76, 83, "Raro");
Athletic.AñadirJugador(dGarcia);
Main.Jugadores_Liga.add(dGarcia);

// Delanteros
Jugador inaki = new Jugador("Iñaki Williams", "Extremo Derecho", 85, 86, 74, "Legendario");
Athletic.AñadirJugador(inaki);
Main.Jugadores_Liga.add(inaki);

Jugador nico = new Jugador("Nico Williams", "Extremo Izquierdo", 83, 84, 70, "Épico");
Athletic.AñadirJugador(nico);
Main.Jugadores_Liga.add(nico);

Jugador guruzeta = new Jugador("Gorka Guruzeta", "Delantero Centro", 82, 82, 72, "Común");
Athletic.AñadirJugador(guruzeta);
Main.Jugadores_Liga.add(guruzeta);
// CREACIÓN DEL EQUIPO
Equipo Valencia = new Equipo("Valencia CF", 81, 80, 82);
Main.Equipos_Liga.add(Valencia);

// JUGADORES (11)
// Portero
Jugador mamardashvili = new Jugador("Giorgi Mamardashvili", "Portero", 85, 35, 86, "Épico");
Valencia.AñadirJugador(mamardashvili);
Main.Jugadores_Liga.add(mamardashvili);

// Defensas
Jugador correaa = new Jugador("Thierry Correia", "Lateral Derecho", 82, 70, 83, "Raro");
Valencia.AñadirJugador(correaa);
Main.Jugadores_Liga.add(correaa);

Jugador paulista = new Jugador("Gabriel Paulista", "Central Derecho", 84, 60, 85, "Épico");
Valencia.AñadirJugador(paulista);
Main.Jugadores_Liga.add(paulista);

Jugador diakhaby = new Jugador("Mouctar Diakhaby", "Central Izquierdo", 82, 58, 83, "Común");
Valencia.AñadirJugador(diakhaby);
Main.Jugadores_Liga.add(diakhaby);

Jugador gaya = new Jugador("José Gayà", "Lateral Izquierdo", 85, 75, 86, "Legendario");
Valencia.AñadirJugador(gaya);
Main.Jugadores_Liga.add(gaya);

// Centrocampistas
Jugador guillamon = new Jugador("Hugo Guillamón", "Centrocampista Defensivo", 83, 75, 84, "Épico");
Valencia.AñadirJugador(guillamon);
Main.Jugadores_Liga.add(guillamon);

Jugador almeida = new Jugador("André Almeida", "Centrocampista", 81, 76, 82, "Raro");
Valencia.AñadirJugador(almeida);
Main.Jugadores_Liga.add(almeida);

Jugador guerra = new Jugador("Javi Guerra", "Mediocentro Ofensivo", 82, 82, 78, "Épico");
Valencia.AñadirJugador(guerra);
Main.Jugadores_Liga.add(guerra);

// Delanteros
Jugador kluivert = new Jugador("Justin Kluivert", "Extremo Derecho", 83, 84, 72, "Épico");
Valencia.AñadirJugador(kluivert);
Main.Jugadores_Liga.add(kluivert);

Jugador duro = new Jugador("Hugo Duro", "Delantero Centro", 82, 83, 70, "Raro");
Valencia.AñadirJugador(duro);
Main.Jugadores_Liga.add(duro);

Jugador lino = new Jugador("Samuel Lino", "Extremo Izquierdo", 84, 85, 74, "Épico");
Valencia.AñadirJugador(lino);
Main.Jugadores_Liga.add(lino);
// CREACIÓN DEL EQUIPO
Equipo Celta = new Equipo("Celta de Vigo", 80, 82, 78);
Main.Equipos_Liga.add(Celta);

// JUGADORES (11)
// Portero
Jugador marchesin = new Jugador("Agustín Marchesín", "Portero", 83, 30, 84, "Raro");
Celta.AñadirJugador(marchesin);
Main.Jugadores_Liga.add(marchesin);

// Defensas
Jugador mallon = new Jugador("Hugo Mallo", "Lateral Derecho", 81, 68, 82, "Común");
Celta.AñadirJugador(mallon);
Main.Jugadores_Liga.add(mallon);

Jugador unaiNunez = new Jugador("Unai Núñez", "Central Derecho", 83, 60, 84, "Raro");
Celta.AñadirJugador(unaiNunez);
Main.Jugadores_Liga.add(unaiNunez);

Jugador aidoo = new Jugador("Joseph Aidoo", "Central Izquierdo", 82, 58, 83, "Común");
Celta.AñadirJugador(aidoo);
Main.Jugadores_Liga.add(aidoo);

Jugador galan = new Jugador("Javi Galán", "Lateral Izquierdo", 84, 75, 82, "Épico");
Celta.AñadirJugador(galan);
Main.Jugadores_Liga.add(galan);

// Centrocampistas
Jugador beltran = new Jugador("Fran Beltrán", "Centrocampista Defensivo", 82, 74, 83, "Raro");
Celta.AñadirJugador(beltran);
Main.Jugadores_Liga.add(beltran);

Jugador veiga = new Jugador("Gabri Veiga", "Mediocentro Ofensivo", 85, 86, 74, "Legendario");
Celta.AñadirJugador(veiga);
Main.Jugadores_Liga.add(veiga);

Jugador suarezzzz = new Jugador("Denis Suárez", "Centrocampista", 81, 80, 78, "Raro");
Celta.AñadirJugador(suarezzzz);
Main.Jugadores_Liga.add(suarezzzz);

// Delanteros
Jugador aspas = new Jugador("Iago Aspas", "Delantero Centro", 86, 88, 70, "Legendario");
Celta.AñadirJugador(aspas);
Main.Jugadores_Liga.add(aspas);

Jugador cervi = new Jugador("Franco Cervi", "Extremo Izquierdo", 82, 81, 72, "Raro");
Celta.AñadirJugador(cervi);
Main.Jugadores_Liga.add(cervi);

Jugador seferovic = new Jugador("Haris Seferović", "Delantero", 80, 82, 68, "Común");
Celta.AñadirJugador(seferovic);
Main.Jugadores_Liga.add(seferovic);
// CREACIÓN DEL EQUIPO
Equipo Osasuna = new Equipo("CA Osasuna", 79, 78, 80);
Main.Equipos_Liga.add(Osasuna);

// JUGADORES (11)
// Portero
Jugador herreraa = new Jugador("Sergio Herrera", "Portero", 82, 30, 83, "Raro");
Osasuna.AñadirJugador(herreraa);
Main.Jugadores_Liga.add(herreraa);

// Defensas
Jugador peña = new Jugador("Juan Cruz", "Lateral Derecho", 80, 68, 81, "Común");
Osasuna.AñadirJugador(peña);
Main.Jugadores_Liga.add(peña);

Jugador david = new Jugador("David García", "Central Derecho", 84, 60, 85, "Épico");
Osasuna.AñadirJugador(david);
Main.Jugadores_Liga.add(david);

Jugador unai = new Jugador("Unai García", "Central Izquierdo", 82, 58, 83, "Raro");
Osasuna.AñadirJugador(unai);
Main.Jugadores_Liga.add(unai);

Jugador manu = new Jugador("Manu Sánchez", "Lateral Izquierdo", 81, 70, 82, "Común");
Osasuna.AñadirJugador(manu);
Main.Jugadores_Liga.add(manu);

// Centrocampistas
Jugador torro = new Jugador("Lucas Torró", "Centrocampista Defensivo", 83, 72, 84, "Épico");
Osasuna.AñadirJugador(torro);
Main.Jugadores_Liga.add(torro);

Jugador moncayola = new Jugador("Jon Moncayola", "Mediocentro", 82, 76, 83, "Raro");
Osasuna.AñadirJugador(moncayola);
Main.Jugadores_Liga.add(moncayola);

Jugador mendez = new Jugador("Aimar Oroz", "Centrocampista Ofensivo", 81, 80, 78, "Raro");
Osasuna.AñadirJugador(mendez);
Main.Jugadores_Liga.add(mendez);

// Delanteros
Jugador avila = new Jugador("Ante Budimir", "Delantero Centro", 83, 84, 70, "Épico");
Osasuna.AñadirJugador(avila);
Main.Jugadores_Liga.add(avila);

Jugador kike = new Jugador("Kike García", "Delantero", 80, 81, 72, "Común");
Osasuna.AñadirJugador(kike);
Main.Jugadores_Liga.add(kike);

Jugador ruben = new Jugador("Rubén García", "Extremo Izquierdo", 82, 83, 74, "Raro");
Osasuna.AñadirJugador(ruben);
Main.Jugadores_Liga.add(ruben);
// CREACIÓN DEL EQUIPO
Equipo Getafe = new Equipo("Getafe CF", 78, 76, 80);
Main.Equipos_Liga.add(Getafe);

// JUGADORES (11)
// Portero
Jugador soria = new Jugador("David Soria", "Portero", 84, 35, 85, "Épico");
Getafe.AñadirJugador(soria);
Main.Jugadores_Liga.add(soria);

// Defensas
Jugador suarezzz = new Jugador("Damián Suárez", "Lateral Derecho", 82, 70, 83, "Raro");
Getafe.AñadirJugador(suarezzz);
Main.Jugadores_Liga.add(suarezzz);

Jugador duarte = new Jugador("Omar Alderete", "Central Derecho", 83, 60, 84, "Raro");
Getafe.AñadirJugador(duarte);
Main.Jugadores_Liga.add(duarte);

Jugador djene = new Jugador("Djené Dakonam", "Central Izquierdo", 84, 58, 85, "Legendario");
Getafe.AñadirJugador(djene);
Main.Jugadores_Liga.add(djene);

Jugador alderete = new Jugador("Fabrizio Angileri", "Lateral Izquierdo", 80, 68, 81, "Común");
Getafe.AñadirJugador(alderete);
Main.Jugadores_Liga.add(alderete);

// Centrocampistas
Jugador milla = new Jugador("Luis Milla", "Centrocampista Defensivo", 82, 72, 83, "Raro");
Getafe.AñadirJugador(milla);
Main.Jugadores_Liga.add(milla);

Jugador alena = new Jugador("Carles Aleñá", "Centrocampista", 83, 80, 78, "Épico");
Getafe.AñadirJugador(alena);
Main.Jugadores_Liga.add(alena);

Jugador maksimovic = new Jugador("Nemanja Maksimović", "Mediocentro", 81, 76, 82, "Raro");
Getafe.AñadirJugador(maksimovic);
Main.Jugadores_Liga.add(maksimovic);

// Delanteros
Jugador unal = new Jugador("Enes Ünal", "Delantero Centro", 85, 86, 72, "Legendario");
Getafe.AñadirJugador(unal);
Main.Jugadores_Liga.add(unal);

Jugador mayoral = new Jugador("Borja Mayoral", "Delantero", 82, 83, 70, "Raro");
Getafe.AñadirJugador(mayoral);
Main.Jugadores_Liga.add(mayoral);

Jugador portu = new Jugador("Portu", "Extremo Derecho", 81, 82, 74, "Común");
Getafe.AñadirJugador(portu);
Main.Jugadores_Liga.add(portu);
// CREACIÓN DEL EQUIPO
Equipo RealMadrid = new Equipo("Real Madrid", 88, 87, 86);
Main.Equipos_Liga.add(RealMadrid);

// JUGADORES (11)
// Portero
Jugador courtois = new Jugador("Thibaut Courtois", "Portero", 91, 45, 90, "Legendario");
RealMadrid.AñadirJugador(courtois);
Main.Jugadores_Liga.add(courtois);

// Defensas
Jugador carvajal = new Jugador("Dani Carvajal", "Lateral Derecho", 87, 70, 88, "Épico");
RealMadrid.AñadirJugador(carvajal);
Main.Jugadores_Liga.add(carvajal);

Jugador rudiger = new Jugador("Antonio Rüdiger", "Central Derecho", 88, 65, 89, "Épico");
RealMadrid.AñadirJugador(rudiger);
Main.Jugadores_Liga.add(rudiger);

Jugador alaba = new Jugador("David Alaba", "Central Izquierdo", 87, 68, 88, "Épico");
RealMadrid.AñadirJugador(alaba);
Main.Jugadores_Liga.add(alaba);

Jugador mendy = new Jugador("Ferland Mendy", "Lateral Izquierdo", 84, 72, 85, "Raro");
RealMadrid.AñadirJugador(mendy);
Main.Jugadores_Liga.add(mendy);

// Centrocampistas
Jugador tchouameni = new Jugador("Aurélien Tchouaméni", "Centrocampista Defensivo", 86, 78, 87, "Épico");
RealMadrid.AñadirJugador(tchouameni);
Main.Jugadores_Liga.add(tchouameni);

Jugador kroos = new Jugador("Toni Kroos", "Centrocampista", 89, 85, 84, "Legendario");
RealMadrid.AñadirJugador(kroos);
Main.Jugadores_Liga.add(kroos);

Jugador camavinga = new Jugador("Eduardo Camavinga", "Centrocampista", 87, 83, 86, "Épico");
RealMadrid.AñadirJugador(camavinga);
Main.Jugadores_Liga.add(camavinga);

// Delanteros
Jugador vinicius = new Jugador("Vinícius Jr", "Extremo Izquierdo", 90, 92, 80, "Legendario");
RealMadrid.AñadirJugador(vinicius);
Main.Jugadores_Liga.add(vinicius);

Jugador rodrygo = new Jugador("Rodrygo Goes", "Extremo Derecho", 88, 89, 78, "Épico");
RealMadrid.AñadirJugador(rodrygo);
Main.Jugadores_Liga.add(rodrygo);

Jugador bellingham = new Jugador("Jude Bellingham", "Mediocentro Ofensivo", 89, 88, 85, "Legendario");
RealMadrid.AñadirJugador(bellingham);
Main.Jugadores_Liga.add(bellingham);
// CREACIÓN DEL EQUIPO
Equipo Barcelona = new Equipo("Barcelona", 87, 88, 85);
Main.Equipos_Liga.add(Barcelona);

// JUGADORES (11)
// Portero
Jugador terStegen = new Jugador("Marc-André ter Stegen", "Portero", 91, 50, 90, "Legendario");
Barcelona.AñadirJugador(terStegen);
Main.Jugadores_Liga.add(terStegen);

// Defensas
Jugador kounde = new Jugador("Jules Koundé", "Lateral Derecho", 88, 70, 87, "Épico");
Barcelona.AñadirJugador(kounde);
Main.Jugadores_Liga.add(kounde);

Jugador araujo = new Jugador("Ronald Araujo", "Central Derecho", 89, 65, 90, "Legendario");
Barcelona.AñadirJugador(araujo);
Main.Jugadores_Liga.add(araujo);

Jugador christensen = new Jugador("Andreas Christensen", "Central Izquierdo", 86, 60, 87, "Raro");
Barcelona.AñadirJugador(christensen);
Main.Jugadores_Liga.add(christensen);

Jugador balde = new Jugador("Alejandro Balde", "Lateral Izquierdo", 85, 75, 86, "Épico");
Barcelona.AñadirJugador(balde);
Main.Jugadores_Liga.add(balde);

// Centrocampistas
Jugador gavi = new Jugador("Gavi", "Centrocampista Ofensivo", 88, 86, 84, "Legendario");
Barcelona.AñadirJugador(gavi);
Main.Jugadores_Liga.add(gavi);

Jugador pedri = new Jugador("Pedri González", "Centrocampista", 90, 89, 85, "Legendario");
Barcelona.AñadirJugador(pedri);
Main.Jugadores_Liga.add(pedri);

Jugador deJong = new Jugador("Frenkie de Jong", "Centrocampista", 89, 84, 87, "Épico");
Barcelona.AñadirJugador(deJong);
Main.Jugadores_Liga.add(deJong);

// Delanteros
Jugador lewandowski = new Jugador("Robert Lewandowski", "Delantero", 92, 93, 78, "Legendario");
Barcelona.AñadirJugador(lewandowski);
Main.Jugadores_Liga.add(lewandowski);

Jugador raphinha = new Jugador("Raphinha", "Extremo Derecho", 87, 88, 80, "Épico");
Barcelona.AñadirJugador(raphinha);
Main.Jugadores_Liga.add(raphinha);

Jugador yamal = new Jugador("Lamine Yamal", "Extremo Izquierdo", 90, 92, 77, "Raro");
Barcelona.AñadirJugador(yamal);
Main.Jugadores_Liga.add(yamal);




        }
        

    }