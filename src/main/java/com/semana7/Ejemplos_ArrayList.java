package com.semana7;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Ejemplos_ArrayList {

    public static void listaTareasArrayList(){
        List<String> listaDeTareas = new ArrayList<>();
        List<String> listaDeTareas2 = new ArrayList<>();

        //podemos agregar elementos
        listaDeTareas.add("Crear tarjeta Jira");
        listaDeTareas.add("ir a la daily");
        listaDeTareas.add("tomar cafe");
        listaDeTareas.add("chismosear con los compas");
        listaDeTareas.add("programar un poquito");
        System.out.println("Cantidad de tareas: " + listaDeTareas.size());
        System.out.println("Primera tarea: " + listaDeTareas.get(0));

        //recorrer
        for (String tarea: listaDeTareas){
            System.out.println(" - " + tarea);
        }

        //eliminar un valor
        listaDeTareas.remove("chismosear con los compas");

        // add agrega al final de la lista
        listaDeTareas.add("Hacer redeploy");

        listaDeTareas2 = listaDeTareas;

        System.out.println(listaDeTareas2);
    }

    public static void manejaMascotas(){
        List<Mascota> listaMascotas = new ArrayList<>();

        List<Ejemplos_UsoArreglos> listaExtraña = new ArrayList<>();

        Ejemplos_UsoArreglos obj = new Ejemplos_UsoArreglos();

        listaExtraña.add(obj);

        System.out.println("imprimimos el experimento");
        System.out.println(listaExtraña.get(0).getClass());

        Mascota mascota1 = new Mascota("PERRO","RUFO",2,true);
        Mascota mascota2 = new Mascota("GATO","MISHI",4,true);
        Mascota mascota3 = new Mascota("IGUANA","CARLITOS",5,true);
        Mascota mascota4 = new Mascota("TORTUGA","DONY",1,false);
        Mascota mascota5 = new Mascota("POLILLA","TOKIO",3,true);

        listaMascotas.add(mascota1);
        listaMascotas.add(mascota2);
        listaMascotas.add(mascota3);
        listaMascotas.add(mascota4);
        listaMascotas.add(mascota5);

        /*System.out.println(listaMascotas.get(0).getTipo());
        System.out.println(listaMascotas.get(0).getNombre());
        System.out.println(listaMascotas.get(0).getEdad());
        System.out.println(listaMascotas.get(0).isTieneVacunas());*/
        //System.out.println(listaMascotas);

        for (int i = 0; i < listaMascotas.size(); i++) {
            System.out.println(listaMascotas.get(i));
        }

    }
}
