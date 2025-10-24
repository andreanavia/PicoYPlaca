package com.miempresa.picoyplaca.control;

import com.miempresa.picoyplaca.model.Parametro;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

@RestController
public class controladorParametro {

    // 🔹 Arreglo inicial con todos los parámetros (incluye Cantidad_Máxima)
    private Parametro[] tablaParametros = {

            new Parametro("Dias_Exentos", "Días en que no se aplica el pico y placa", "Sábado, Domingo", "Activo"),
            new Parametro("Hora_Inicial", "Hora inicial desde la cual se aplica el pico y placa", "6", "Activo"),
            new Parametro("Hora_Final", "Hora final hasta la cual se aplica el pico y placa", "19", "Activo"),
            new Parametro("Placas_Bloqueadas", "Listado de placas bloqueadas", "ABC123,XYZ987", "Activo"),
            new Parametro("Cant_Max_Consultas", "Cantidad máxima de consultas por placa", "2", "Activo")
    };

    // 🔹 GET - Consultar todos los parámetros
    @GetMapping("/parametros")
    public ResponseEntity<List<Parametro>> consultaParametros() {
        return ResponseEntity.ok(Arrays.asList(tablaParametros));
    }

    // 🔹 GET - Consultar un parámetro por su código
    @GetMapping("/parametros/{pCodigo}")
    public ResponseEntity<?> consultaParametro(@PathVariable String pCodigo) {
        for (Parametro p : tablaParametros) {
            if (p.getCodigo().equalsIgnoreCase(pCodigo)) {
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Parámetro no encontrado");
    }

    // 🔹 POST - Crear un nuevo parámetro
    @PostMapping("/parametros")
    public ResponseEntity<Parametro> creaParametro(@RequestBody Parametro nuevoParametro) {
        List<Parametro> listaTemporal = new ArrayList<>(Arrays.asList(tablaParametros));
        listaTemporal.add(nuevoParametro);
        tablaParametros = listaTemporal.toArray(new Parametro[0]);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoParametro);
    }

    // 🔹 PUT - Actualizar completamente un parámetro
    @PutMapping("/parametros")
    public ResponseEntity<?> actualizaParametro(@RequestBody Parametro parametroActualizado) {
        for (Parametro p : tablaParametros) {
            if (p.getCodigo().equals(parametroActualizado.getCodigo())) {
                p.setDescripcion(parametroActualizado.getDescripcion());
                p.setValor(parametroActualizado.getValor());
                p.setEstado(parametroActualizado.getEstado());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Parámetro no encontrado");
    }

    // 🔹 PATCH - Actualizar parcialmente un parámetro
    @PatchMapping("/parametros")
    public ResponseEntity<?> patchParametro(@RequestBody Parametro parametroActualizado) {
        for (Parametro p : tablaParametros) {
            if (p.getCodigo().equals(parametroActualizado.getCodigo())) {

                if (parametroActualizado.getDescripcion() != null)
                    p.setDescripcion(parametroActualizado.getDescripcion());

                if (parametroActualizado.getValor() != null)
                    p.setValor(parametroActualizado.getValor());

                if (parametroActualizado.getEstado() != null)
                    p.setEstado(parametroActualizado.getEstado());

                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Parámetro no encontrado");
    }

    // 🔹 DELETE - Eliminar un parámetro por su código
    @DeleteMapping("/parametros/{pCodigo}")
    public ResponseEntity<?> eliminaParametro(@PathVariable String pCodigo) {
        List<Parametro> listaTemporal = new ArrayList<>(Arrays.asList(tablaParametros));

        for (Parametro p : listaTemporal) {
            if (p.getCodigo().equals(pCodigo)) {
                listaTemporal.remove(p);
                tablaParametros = listaTemporal.toArray(new Parametro[0]);
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Parámetro no encontrado");
    }
    // 🔸 Método interno para listar parámetros (uso interno desde otros controladores)
    public ResponseEntity<List<Parametro>> listarParametros() {
        try {
            List<Parametro> lista = Arrays.asList(tablaParametros);
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }



}



