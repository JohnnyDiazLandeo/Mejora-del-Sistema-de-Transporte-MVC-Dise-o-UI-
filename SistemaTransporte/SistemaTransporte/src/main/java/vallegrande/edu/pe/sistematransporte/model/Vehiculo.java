package vallegrande.edu.pe.sistematransporte.model;

public class Vehiculo {

    private String tipo, marca, modelo;

    public Vehiculo(String tipo, String marca, String modelo) {
        this.tipo  = tipo;
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getTipo()  { return tipo;   }
    public String getMarca() { return marca;  }
    public String getModelo(){ return modelo; }

    public void setTipo(String tipo)     { this.tipo   = tipo;   }
    public void setMarca(String marca)   { this.marca  = marca;  }
    public void setModelo(String modelo) { this.modelo = modelo; }
}
