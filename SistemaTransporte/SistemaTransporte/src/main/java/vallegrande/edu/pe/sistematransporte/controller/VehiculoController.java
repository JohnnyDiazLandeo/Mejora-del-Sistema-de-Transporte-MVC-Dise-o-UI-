package vallegrande.edu.pe.sistematransporte.controller;

import vallegrande.edu.pe.sistematransporte.model.Vehiculo;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class VehiculoController {

    private final ArrayList<Vehiculo> lista = new ArrayList<>();

    public void agregar(Vehiculo v) {
        lista.add(v);
    }

    public void eliminar(int i) {
        if (i >= 0 && i < lista.size())
            lista.remove(i);
    }

    public void editar(int i, String tipo, String marca, String modelo) {
        if (i >= 0 && i < lista.size()) {
            lista.get(i).setTipo(tipo);
            lista.get(i).setMarca(marca);
            lista.get(i).setModelo(modelo);
        }
    }

    public ArrayList<Vehiculo> getLista() {
        return lista;
    }

    /** Busca vehículos cuya marca contenga el texto (sin importar mayúsculas) */
    public ArrayList<Vehiculo> buscarPorMarca(String texto) {
        if (texto == null || texto.trim().isEmpty()) return lista;
        String lower = texto.toLowerCase();
        return lista.stream()
                .filter(v -> v.getMarca().toLowerCase().contains(lower))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public int totalVehiculos() {
        return lista.size();
    }
}
