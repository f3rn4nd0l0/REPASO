/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.biblioteca;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class Biblioteca {

    public static void main(String[] args) {
        int option = 0;
        ArrayList<Libros> biblioteca = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        
        while(option != 7){
            System.out.println("Opcion 1: Agregar Libros");
            System.out.println("Opcion 2: Eliminar Libro");
            System.out.println("Opcion 3: Buscar Libro");
            System.out.println("Opcion 4: Listar todos los libros");
            System.out.println("Opcion 5: Prestar Libros");
            System.out.println("Opcion 6: Devolver Libros");
            System.out.println("Opcion 7: Salir");
            
            try {
                option = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un número válido.");
                sc.nextLine(); // Limpiar el buffer
                
                
            }
            
            switch(option){
                case 1://Agregar Libros
                    System.out.println("Ingresa el titulo: ");
                    String titulo = sc.next();
                    
                    
                    int year;
                    while(true){
                     try{
                         System.out.println("Ingresa el año");
                         year = sc.nextInt();
                         if(year <= 0){
                             System.out.println("Ingrese el año correctamente: ");
                             continue;
                         }
                         break;
                             
                      }catch(Exception e){
                          System.out.println("Ingrese el año del libro correctamente: ");
                          sc.nextLine();
                      }
                          }
                    
                    System.out.println("Ingresa el autor del libro: ");
                    String autor = sc.next();
                    
                    
                    System.out.println("Ingresa el genero del libro: ");
                    String genero = sc.next();
                    
                    Libros libro = new Libros(titulo, year, autor, genero);
                    biblioteca.add(libro);
                    System.out.println("Se agrego el libro con exito!!!");
                    
            
                    
                    break;
                    
                case 2://Eliminar libro
                    
                    if(biblioteca.isEmpty()){
                        System.out.println("No hay libros en la biblioteca: ");
                        break;
                    }
                    
                    System.out.println("Escribe el titulo del libro que deseas eliminar: ");
                    String EliminarLibro = sc.next();
                    
                    boolean buscandoLibro = false;
                    for (int i = 0; i < biblioteca.size(); i++) {
                        if (biblioteca.get(i).getTitulo().equalsIgnoreCase(EliminarLibro)) {
                            biblioteca.remove(i);
                            System.out.println("Libro eliminado exitosamente!!!");
                            buscandoLibro = true;
                            break;
                        }
                        
                    }
                    
                    if (!buscandoLibro) {
                        System.out.println("Libro no encontrado en la biblioteca...");
                    }
                    
                    
                    break;
                    
                case 3://Buscar libro
                    
                    if (biblioteca.isEmpty()) {
                        System.out.println("No hay ningún libro");
                        break;
                    }
                    
                    System.out.println("Ingresa el titulo o autor del libro: ");
                    String Buscarlibro = sc.next();
                    
                    boolean encontrando = false;
                    for (Libros l : biblioteca) {
                    if (l.getTitulo().equalsIgnoreCase(Buscarlibro) || l.getAutor().equalsIgnoreCase(Buscarlibro)) {
                            System.out.println("Libro encontrado!!!");
                            System.out.println("Titulo: " + l.getTitulo());
                            System.out.println("Year: " + l.getYear());
                            System.out.println("Autor: " + l.getAutor());
                            System.out.println("Genero: " + l.getGenero());
                            encontrando = true;
                            break;
                        }
                    }
                    
                    if (!encontrando) {
                        System.out.println("Libro no encontrado en la biblioteca...");
                        
                    }
                    
                    
                    break;
                    
                    
                    
                case 4://Listar todos los libros
                    
                    if(biblioteca.isEmpty()){
                        System.out.println("No hay libros disponibles: ");
                        break;
                    }
                    
                    System.out.println("Mostraremos una lista de todos nuestros libros y su información: ");
                    
                    for (Libros lll : biblioteca) {
                        System.out.println(lll.toString());
                        
                        
                    }
                    
                    
                    
          break;
                    
                case 5://prestar libros
                    if(biblioteca.isEmpty()){
                        System.out.println("No tenemos ese libro por el momento");
                        break;
                    }
                    
                    System.out.println("Escribe el titulo del libro que deseas que te prestemos: ");
                    String Prestarlibro = sc.next();
                    
                    boolean prestar = false;
                    for (int i = 0; i < biblioteca.size(); i++) {
                    if(biblioteca.get(i).getTitulo().equalsIgnoreCase(Prestarlibro)){
                        biblioteca.remove(i);
                        System.out.println("Claro que tenemos el libro, toma te lo prestamos!!");
                        prestar = true;
                        break;
                       }
                    }
                    
                    if(!prestar){
                        System.out.println("No tenemos el libro...");
                    }
                        
                    
                        
                    
                    
                    break;
                    
                case 6://Devolver libros
                    
                    System.out.println("¿Quiéres devolver un libro? POR SUPUESTO, dime el titulo para recibirlo");
                    String devolverlibro = sc.next();
                    
                    boolean devolver = false;
                    for(Libros ll : biblioteca){
                    if(ll.getTitulo().equalsIgnoreCase(devolverlibro)){
                        biblioteca.add(ll);
                        System.out.println("Gracias por devolverlo");
                        devolver = true;
                        
                    }
                        }


                    
                    break;
                    
                case 7: //Salir
                    
                    System.out.println("Saliendo del sistema....");
                    
                    break;
                    
                default:
                    System.out.println("Opción no valida");
            }
        }

    }
}
