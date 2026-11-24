package model;

import utils.TamanioInvalidoException;

public class Cuadrado {

    private int[][] matriz;
    private int tamanio;

    public Cuadrado() {}

    public Cuadrado(int tamanio) throws TamanioInvalidoException{
        if (tamanio <= 2) {
            throw new TamanioInvalidoException("Tamaño: "+tamanio+" inválido. Debe ser superior a 2");
        }
        this.tamanio = tamanio;
        this.matriz = new int [tamanio][tamanio];
    }
    
    private boolean yaExiste(int numero) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {


            }
        }
        return false;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void setTamanio(int tamanio) {
        this.tamanio = tamanio;
    }

    public int[][] getMatriz() {
        return matriz;
    }

    public void setMatriz(int[][] matriz) {
        this.matriz = matriz;
    }
}
