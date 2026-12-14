package model;

public class Coche {

    private String marca;
    private String modelo;
    private int precio;
    private String color;
    private int cv;
    private int nBastidor;

    // constructor
    // metodos
    // getter
    // setter


    public Coche() {}

    public Coche(String marca, String modelo, int precio, String color, int cv, int nBastidor) {
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.color = color;
        this.cv = cv;
        this.nBastidor = nBastidor;
    }

    public Coche(String marca, String modelo, int nBastidor) {
        this.marca = marca;
        this.modelo = modelo;
        this.nBastidor = nBastidor;
    }
    
    public void mostrarDatos() {
        System.out.println("marca = " + marca);
        System.out.println("modelo = " + modelo);
        System.out.println("precio = " + precio);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getCv() {
        return cv;
    }

    public void setCv(int cv) {
        this.cv = cv;
    }

    public int getnBastidor() {
        return nBastidor;
    }

    public void setnBastidor(int nBastidor) {
        this.nBastidor = nBastidor;
    }
}
