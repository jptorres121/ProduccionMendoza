package app.models;

public class Obra {

    private String titulo;
    private String autor;
    private double precio;
    private int stock;

    public Obra(String titulo,String autor,double precio,int stock){
        this.titulo = titulo;
        this.autor = autor;
        this.precio = precio;
        this.stock = stock;
    }

    public String getTitulo(){ return titulo; }

    public String getAutor(){ return autor; }

    public double getPrecio(){ return precio; }

    public int getStock(){ return stock; }

}