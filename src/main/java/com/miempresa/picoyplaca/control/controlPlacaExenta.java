package com.miempresa.picoyplaca.control;

import com.miempresa.picoyplaca.model.placaExenta;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class controlPlacaExenta {

    private List<placaExenta> placasExentas;

    public controlPlacaExenta() {
        placasExentas = new ArrayList<>();

        placasExentas.add(new placaExenta("FPZ564", "Exenta", "20-ene-2025: El propietario pagó la tasa por congestión"));
        placasExentas.add(new placaExenta("HVO196", "No Exenta", "12-Jul-2025: No pagó la tasa"));
        placasExentas.add(new placaExenta("CPU173", "Exenta", "19-feb-2025: El propietario pagó la tasa"));
        placasExentas.add(new placaExenta("KLM071", "Exenta", "11-feb-2025: El propietario pagó la tasa"));
        placasExentas.add(new placaExenta("WIH237", "No Exenta", "09-nov-2025: No pagó la tasa"));
    }

    @GetMapping("/placasExentas")
    public List<placaExenta> consultarPlacasExentas() {
        return placasExentas;
    }

    @GetMapping("/placasExentas/{placa}")
    public Optional<placaExenta> consultarPlacaPorNumero(@PathVariable String placa) {
        return placasExentas.stream().filter(p -> p.getPlaca().equals(placa)).findFirst();
    }

    @PostMapping("/placaExenta")
    public void crearPlacaExenta(@RequestBody placaExenta placaExenta) {
        placasExentas.add(placaExenta);
    }

    @PutMapping("/placaExenta")
    public placaExenta actualizarPlacaExenta(@PathVariable String placa, @RequestBody placaExenta nuevaPlacaExenta) {
        for (int i = 0; i < placasExentas.size(); i++) {
            if (placasExentas.get(i).getPlaca().equals(placa)) {
                placasExentas.set(i, nuevaPlacaExenta);
                return nuevaPlacaExenta;

            }
        }

        return null;
    }

    @DeleteMapping("/placaExenta/{placa}")
    public void eliminarPlacaExenta(@PathVariable String placa) {

        placasExentas.removeIf(p -> p.getPlaca().equals(placa));
    }

    @PatchMapping("/{placa}")
    public placaExenta actualizarParcialPlacaExenta(@PathVariable String placa, @RequestBody placaExenta placaExenta) {

        for (placaExenta p: placasExentas) {
            if (p.getPlaca().equals(placa)) {
                if (placaExenta.getEstado() != null) {
                    p.setEstado(placaExenta.getEstado());
                    return p;
                }
                if (placaExenta.getUltimaActualizacion() != null) {
                    p.setUltimaActualizacion(placaExenta.getUltimaActualizacion());
                    return p;
                }
            }
        }

        return null;
    }
}
