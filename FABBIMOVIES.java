//---------------------------------------//
//--FABIAN LEONARDO FLOREZ GONZALEZ------//
//---CODIGO 202614060--------------------//
//---------------------------------:D----//

package com.mycompany;

import java.util.ArrayList;
import java.util.Scanner;

public class FABBIMOVIES {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cine miCine = new Cine("FABBIMOVIES");
        
        int opcion = 0;

        while (opcion != 6) {
            System.out.println("\n============================================================");
            System.out.println("\u001B[33mFABBIMOVIES\u001B[0m - \u001B[37mSERIES Y PELICULAS DE BAJA CALIDAD Y ALTOS PRECIOS\u001B[0m");
            System.out.println("============================================================");
            System.out.println("1. Agregar Pelicula");
            System.out.println("2. Agregar Cliente");
            System.out.println("3. Agregar Sala");
            System.out.println("4. Procesar Reserva");
            System.out.println("5. Mostrar Carteleras y Salas");
            System.out.println("6. Salir");
            System.out.print("Elige una opcion: ");
            
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el titulo de la pelicula: ");
                    String titulo = sc.nextLine();
                    System.out.print("Ingrese la duracion en minutos: ");
                    int duracion = sc.nextInt();
                    sc.nextLine(); 
                    System.out.print("Ingrese el genero: ");
                    String genero = sc.nextLine();
                    
                    miCine.agregarPelicula(titulo, duracion, genero);
                    System.out.println("\u001B[32m✔ Pelicula agregada con exito.\u001B[0m");
                    break;
                    
                case 2:
                    System.out.print("Ingrese el ID del cliente: ");
                    int idCliente = sc.nextInt();
                    sc.nextLine(); 
                    System.out.print("Ingrese el nombre del cliente: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese el saldo inicial: $");
                    double saldo = sc.nextDouble();
                    
                    miCine.agregarCliente(idCliente, nombre, saldo);
                    System.out.println("\u001B[32m✔ Cliente agregado con exito.\u001B[0m");
                    break;
                    
                case 3:
                    if (miCine.getMisPeliculas().isEmpty()) {
                        System.out.println("\u001B[31m❌ Primero debes agregar una pelicula.\u001B[0m");
                        break;
                    }
                    System.out.print("Ingrese el numero de la sala: ");
                    int numSala = sc.nextInt();
                    System.out.print("Ingrese la cantidad de filas: ");
                    int filas = sc.nextInt();
                    System.out.print("Ingrese la cantidad de columnas: ");
                    int columnas = sc.nextInt();
                    sc.nextLine(); // Limpiar buffer
                    
                    System.out.println("Seleccione el titulo de la pelicula para esta sala:");
                    for (Peliculas p : miCine.getMisPeliculas()) {
                        System.out.println("- " + p.getTitulo());
                    }
                    System.out.print("Titulo: ");
                    String tituloBuscar = sc.nextLine();
                    
                    Peliculas peliEncontrada = miCine.buscarPelicula(tituloBuscar);
                    if (peliEncontrada != null) {
                        miCine.agregarSala(numSala, filas, columnas, peliEncontrada);
                        System.out.println("\u001B[32m✔ Sala agregada con exito.\u001B[0m");
                    } else {
                        System.out.println("\u001B[31m❌ Pelicula no encontrada.\u001B[0m");
                    }
                    break;
                    
                case 4:
                    System.out.print("Ingrese el numero de la sala: ");
                    int salaReserva = sc.nextInt();
                    System.out.print("Ingrese el ID del cliente: ");
                    int idClienteReserva = sc.nextInt();
                    System.out.print("Ingrese la fila (desde 0): ");
                    int fila = sc.nextInt();
                    System.out.print("Ingrese la columna (desde 0): ");
                    int columna = sc.nextInt();
                    System.out.print("Ingrese el costo de la boleta: $");
                    double costo = sc.nextDouble();
                    
                    miCine.procesarReserva(salaReserva, fila, columna, idClienteReserva, costo);
                    break;
                    
                case 5:
                    miCine.mostrarCarteleraYSala();
                    break;
                    
                case 6:
                    System.out.println("¡Gracias por usar FABBIMOVIES! Hasta pronto.");
                    break;
                    
                default:
                    System.out.println("\u001B[31m❌ Opcion no valida.\u001B[0m");
            }
        }
        sc.close();
    }
}

class Peliculas {
    private String titulo;
    private int duracionMinutos; 
    private String genero;
    
    public Peliculas(String titulo, int duracionMinutos, String genero) {
        this.titulo = titulo;
        this.duracionMinutos = duracionMinutos;
        this.genero = genero; 
    }
    
    public String getTitulo() { return titulo; }
    public int getDuracion() { return duracionMinutos; } 
    public String getGenero() { return genero; }
    
    @Override
    public String toString() {
        return "Pelicula: " + titulo + " | Genero: (" + genero + ") | Duracion: (" + duracionMinutos + " min)";
    } 
}

class Cliente {
    private final int id;
    private String nombre; 
    private double saldo;
    
    public Cliente(int id, String nombre, double montoInicial) {
        this.id = id;
        this.nombre = nombre;
        this.saldo = Math.max(0, montoInicial); 
    }
    
    public int getId() { return id; }
    public String getNombre() { return nombre; } 
    public double getSaldo() { return saldo; }   
    
    public boolean validarCompra(double monto) {
        if (this.saldo >= monto) {
            this.saldo -= monto;
            return true;
        }
        return false;
    }
    
    public void rembolso(double monto) {
        if (monto > 0) {
            this.saldo += monto;
        }
    }
}

class Sala {
    private int numeroSala;
    private Cliente asientos[][]; 
    private Peliculas peliculaActiva; 
    
    public Sala(int numeroSala, int fila, int colos, Peliculas peliculaActiva) {
        this.numeroSala = numeroSala;
        this.asientos = new Cliente[fila][colos];
        this.peliculaActiva = peliculaActiva;
    }
    
    public int getNumsala() { return numeroSala; }
    public Peliculas getPeliculaActiva() { return peliculaActiva; }
    
    public boolean asientoDisponible(int fila, int columna) {
        if (fila >= 0 && fila < asientos.length && columna >= 0 && columna < asientos[0].length) {
            return asientos[fila][columna] == null;
        }
        return false;
    }
    
    public boolean reservarAsiento(int fila, int columna, Cliente usr) {
        if (asientoDisponible(fila, columna)) {
            asientos[fila][columna] = usr;
            return true;
        }
        return false;
    }
    
    public void mostrarSala() {
        System.out.println("\\====================================================");
        System.out.println("🎬 Viendo la pelicula: " + peliculaActiva.getTitulo());
        System.out.println("📍 SALA N° " + numeroSala);
        
        System.out.print("        ");
        for (int c = 0; c < asientos[0].length; c++) {
            System.out.print("C" + c + "  ");
        }
        System.out.println();
        
        for (int f = 0; f < asientos.length; f++) {
            System.out.print("Fila " + f + ":  ");
            for (int c = 0; c < asientos[f].length; c++) {
                if (asientoDisponible(f, c)) {
                    System.out.print("\u001B[32m[D]\u001B[0m "); 
                } else {
                    System.out.print("\u001B[31m[X]\u001B[0m "); 
                }
            }
            System.out.println(); 
        }
        System.out.println("------------------------------------------------");
    }
}

class Cine {
    private String nombreCine;

    private ArrayList<Sala> misSalas; 
    private ArrayList<Peliculas> misPeliculas;
    private ArrayList<Cliente> misClientes;
    
    public Cine(String nombreCine) {
        this.nombreCine = nombreCine;
        this.misSalas = new ArrayList<>();
        this.misPeliculas = new ArrayList<>();
        this.misClientes = new ArrayList<>();
    }
    
    public String getNombreCine() { return nombreCine; }
    public ArrayList<Peliculas> getMisPeliculas() { return misPeliculas; }
    
    public void agregarPelicula(String titulo, int duracion, String genero) {
        Peliculas nuevaPeli = new Peliculas(titulo, duracion, genero);
        misPeliculas.add(nuevaPeli);
    }
    
    public void agregarCliente(int id, String nombre, double saldo) {
        Cliente nuevoCliente = new Cliente(id, nombre, saldo);
        misClientes.add(nuevoCliente);
    }
    
    public void agregarSala(int numSala, int fila, int columnas, Peliculas pelicula) {
        Sala nuevaSala = new Sala(numSala, fila, columnas, pelicula);
        misSalas.add(nuevaSala);
    }
    
    public Sala buscarSala(int numSala) {
        for (Sala s : misSalas) {
            if (s.getNumsala() == numSala) {
                return s;
            }
        }
        return null;
    }

    public Peliculas buscarPelicula(String titulo) {
        for (Peliculas p : misPeliculas) {
            if (p.getTitulo().equalsIgnoreCase(titulo)) {
                return p;
            }
        }
        return null;
    }

    public Cliente buscarCliente(int id) {
        for (Cliente c : misClientes) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
    
    public boolean procesarReserva(int numSala, int fil, int colm, int idCliente, double pago) {
        Sala salaActiva = buscarSala(numSala);
        Cliente clienteActivo = buscarCliente(idCliente);
        
        if (salaActiva == null) {
            System.out.println("\u001B[31m❌ La sala " + numSala + " no existe.\u001B[0m");
            return false;
        }
        if (clienteActivo == null) {
            System.out.println("\u001B[31m❌ El cliente con ID " + idCliente + " no existe.\u001B[0m");
            return false;
        }
        if (!salaActiva.asientoDisponible(fil, colm)) {
            System.out.println("\u001B[31m❌ El asiento ya esta ocupado o no existe.\u001B[0m");
            return false;
        }
        

        if (clienteActivo.validarCompra(pago)) {
            salaActiva.reservarAsiento(fil, colm, clienteActivo);
            System.out.println("\u001B[32m✔ Transaccion Exitosa. ¡Asiento reservado para " + clienteActivo.getNombre() + "!\u001B[0m");
            System.out.println("Saldo restante: $" + clienteActivo.getSaldo());
            return true;
        } else {
            System.out.println("\u001B[31m❌ Transaccion Rechazada: Saldo insuficiente.\u001B[0m");
            return false;
        }
    }
    
    public void mostrarCarteleraYSala() {
        if (misSalas.isEmpty()) {
            System.out.println("No hay salas configuradas por el momento.");
            return;
        }
        for (Sala s : misSalas) {
            s.mostrarSala();
        }
    }
}
