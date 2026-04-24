package com.semana7;

public class Ejemplos_UsoArreglos {

    // forma 1 : declaracion e inicializacion con tamaño
    public static void creacionArregloForma1(){
        int[] edades = new int[5];
        edades[0] = 18;
        edades[1] = 25;
        edades[2] = 30;
        edades[3] = 42;
        edades[4] = 50;

        for (int i = 0; i < edades.length; i++) {
            System.out.println("Tamaño total del arreglo: " + edades.length);
            System.out.println("Edad: "+ i + " ::: " + edades[i]);
        }
    }

    public static void creacionArregloForma2(){
        String[] dias = {"lunes","martes","miercoles","jueves","viernes"};

        for (int i = 0; i < dias.length; i++) {
            System.out.println("Tamaño total del arreglo: " + dias.length);
            System.out.println("Dia: "+ i + " ::: " + dias[i]);
        }

    }

    public static void creacionArregloForma3(){
        double[] precios;
        precios = new double[]{19.99, 34.34, 346.34, 98.34};

        for (int i = 0; i < precios.length; i++) {
            System.out.println("Tamaño total del arreglo: " + precios.length);
            System.out.println("precio: "+ i + " ::: " + precios[i]);
        }

        for(double precio : precios){
            System.out.println(precio);
        }
    }

    public static void busquedaSecuencial(){
        int[] bingo = {45,56,23,90,67,34,76,12,10,35,345,354,679,6753,234,98};
        int valorBuscado = 10;

        //-------------- BUsqueda lineal for clasico ----------------//
        int posicionEncontrada = -1;

        for (int i = 0; i < bingo.length ; i++) {
            if(bingo[i] == valorBuscado){
                posicionEncontrada = i;
                break;
            }
        }
        if(posicionEncontrada != -1){
            System.out.println("Valor: " + valorBuscado + " encontrado en la posicion " + posicionEncontrada);
        }else{
            System.out.println("El valor" + valorBuscado + " no se encontro" );
        }

        //-----------Recorrido con foreach----------------//
        System.out.println("Todas las notas registradas");
        for(int numBingo : bingo){
            System.out.println(numBingo);
        }

        // ---------- Contar cuantos numeros de bingo son mayores a 100 ------------ //
        int numerosGrandes = 0;
        for(int numBingo : bingo){
            if(numBingo >= 100){
                numerosGrandes++;
            }
        }
        System.out.println("Total de numeros mayores a 100 " + numerosGrandes);
    }

    public static void actualizarValorArreglo(){

        String[] productos = {"Pan","Leche","Huevos","Arroz","Azucar"};

        System.out.println("Estado inicial del arreglo: ");
        imprimir(productos);

        // Actualizacion directa por indice
        productos[1] = "Leche descremada";
        productos[4] = "Azucar Morena";

        System.out.println("\n Despues de actualizar posiciones 1 y 4:");
        imprimir(productos);

        //actualizacion segura
        int indiceaEditar = 10;
        String nuevoValor = "Cafe";

        if(indiceaEditar >= 0 && indiceaEditar < productos.length){
            productos[indiceaEditar] = nuevoValor;
            System.out.println("\n Actualizacion realizada");
        }else{
            System.out.println("\n Indice " + indiceaEditar + " Fuera de rango");
        }
    }

    private static void imprimir(String[] arreglo) {
        for (int i = 0; i < arreglo.length ; i++) {
            System.out.println(" [" + i + "] " + arreglo[i]);
        }
    }
}
