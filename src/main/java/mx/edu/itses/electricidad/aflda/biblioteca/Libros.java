/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.biblioteca;

/**
 *
 * @author ferlo
 */
public class Libros {
    
    private String titulo;
    private int year;
    private String autor;
    private String genero;

    public Libros(String titulo) {
        this.titulo = titulo;
    }
    
    

    public Libros(String titulo, int year) {
        this.titulo = titulo;
        this.year = year;
    }
    
    
    

    public Libros(String titulo, int year, String autor) {
        this.titulo = titulo;
        this.year = year;
        this.autor = autor;
    }
    
    

    public Libros(String titulo, int year, String autor, String genero) {
        this.titulo = titulo;
        this.year = year;
        this.autor = autor;
        this.genero = genero;
    }
    
    

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Libros{" + "titulo=" + titulo + ", year=" + year + ", autor=" + autor + ", genero=" + genero + '}';
    }
    
    
    
    
}
