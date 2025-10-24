package com.miempresa.picoyplaca.control;

import com.miempresa.picoyplaca.model.tipoServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class controladorTipoServicio {

    private tipoServicio[] tablaTipoServicio = {
            new tipoServicio("70", "SERVICIO PÚBLICO URBANO", "ACTIVO"),
            new tipoServicio("40", "SERVICIO PÚBLICO INTERMUNICIPAL", "INACTIVO"),
            new tipoServicio("500", "SERVICIO PARTICULAR", "ACTIVO")
    };

    /* @GetMapping("/tiposServicio")
    public List<tipoServicio> consultaTiposServicio() {
        return Arrays.asList(tablaTipoServicio);
    }*/

    @GetMapping("/tiposServicio")
    public ResponseEntity<List<tipoServicio>> consultaTiposServicio() {
        return ResponseEntity.ok(Arrays.asList(tablaTipoServicio));
    }

    @GetMapping("/tiposServicio/{entrada}")
    public ResponseEntity<?> consultaTipoServicio(@PathVariable String entrada) {

        // Validar que la entrada no sea nula
        if (entrada == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        String normalizado = entrada.trim().toUpperCase();

        // Buscar el tipo de servicio por código o descripción
        for (tipoServicio tsActual : tablaTipoServicio) {
            if (tsActual.getCodigo().toUpperCase().equals(normalizado) ||
                    tsActual.getDescripcion().toUpperCase().equals(normalizado)) {

                // SI se encontró el tipo de registro
                return ResponseEntity.ok(tsActual);
            }
        }

        // NO se encontró el tipo de registro
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    /*
    @PostMapping("/tipoServicio")
    public tipoServicio creaTipoServicio (@RequestBody tipoServicio pNuevoTipo) {

        // Se crea una lista temporal, con los elementos que tiene el arreglo
        List<tipoServicio> listaTemporal = new ArrayList<tipoServicio>(Arrays.asList(tablaTipoServicio));

        // Se agrega el nuevo tipo de servicio dentro de la lista temporal
        listaTemporal.add(pNuevoTipo);

        // Se convierte la lista en un arreglo
        tablaTipoServicio = listaTemporal.toArray(tablaTipoServicio);

        return pNuevoTipo;
    }
    */

    @PostMapping("/tiposServicio")
    public ResponseEntity<?> creaTipoServicio (@RequestBody tipoServicio pNuevoTipo) {

        // Se crea una lista temporal, con los elementos que tiene el arreglo
        List<tipoServicio> listaTemporal = new ArrayList<tipoServicio>(Arrays.asList(tablaTipoServicio));

        // Se agrega el nuevo tipo de servicio dentro de la lista temporal
        listaTemporal.add(pNuevoTipo);

        // Se convierte la lista en un arreglo
        tablaTipoServicio = listaTemporal.toArray(tablaTipoServicio);

        // Se crea un objeto de tipo ubicación
        URI localizacionRecurso = ServletUriComponentsBuilder.fromCurrentRequest().path("/{entrada}").buildAndExpand(pNuevoTipo.getCodigo()).toUri();

        return ResponseEntity.created(localizacionRecurso).build();
    }

    /*
    @PutMapping("/tipoServicio")
    public tipoServicio actualizaTipoServicio (@RequestBody tipoServicio pActualizado) {
        for (tipoServicio ts: tablaTipoServicio) {
            if (ts.getCodigo().equals(pActualizado.getCodigo())) {
                ts.setDescripcion(pActualizado.getDescripcion());
                return ts;
            }
        }

        return null;
    }
    */

    @PutMapping("/tipoServicio")
    public ResponseEntity<?> actualizaTipoServicio (@RequestBody tipoServicio pActualizado) {
        for (tipoServicio ts: tablaTipoServicio) {
            if (ts.getCodigo().equals(pActualizado.getCodigo())) {
                ts.setDescripcion(pActualizado.getDescripcion());
                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }

    /*
    @DeleteMapping("/tipoServicio/{pCodigo}")
    public tipoServicio eliminaTipoServicio (@PathVariable String pCodigo) {
        // Se crea una lista temporal, con todos los elementos que tiene el arreglo
        List<tipoServicio> listaTemporal = new ArrayList<tipoServicio>(Arrays.asList(tablaTipoServicio));

        for (tipoServicio ts: listaTemporal) {
            if (ts.getCodigo().equals(pCodigo)) {
                listaTemporal.remove(ts);

                // Se convierte la lista en un arreglo
                tablaTipoServicio = listaTemporal.toArray(tablaTipoServicio);

                return ts;
            }
        }

        return null;
    }
    */

    @DeleteMapping("/tipoServicio/{pCodigo}")
    public ResponseEntity<?> eliminaTipoServicio (@PathVariable String pCodigo) {
        // Se crea una lista temporal, con todos los elementos que tiene el arreglo
        List<tipoServicio> listaTemporal = new ArrayList<tipoServicio>(Arrays.asList(tablaTipoServicio));

        for (tipoServicio ts: listaTemporal) {
            if (ts.getCodigo().equals(pCodigo)) {
                listaTemporal.remove(ts);

                // Se convierte la lista en un arreglo
                tablaTipoServicio = listaTemporal.toArray(tablaTipoServicio);

                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }

    /*
    @PatchMapping("/tipoServicio")
    public tipoServicio patchTipoServicio (@RequestBody tipoServicio pActualizado) {
        for (tipoServicio ts: tablaTipoServicio) {
            if (ts.getCodigo().equals(pActualizado.getCodigo())) {
                if (pActualizado.getDescripcion() != null) {
                    ts.setDescripcion(pActualizado.getDescripcion());
                    return ts;
                }

                if (pActualizado.getEstado() != null) {
                    ts.setEstado(pActualizado.getEstado());
                    return ts;
                }
            }
        }

        return null;
    }
    */

    @PatchMapping("/tipoServicio")
    public ResponseEntity<?> patchTipoServicio (@RequestBody tipoServicio pActualizado) {
        for (tipoServicio ts: tablaTipoServicio) {
            if (ts.getCodigo().equals(pActualizado.getCodigo())) {
                if (pActualizado.getDescripcion() != null) {
                    ts.setDescripcion(pActualizado.getDescripcion());
                    return ResponseEntity.noContent().build();
                }

                if (pActualizado.getEstado() != null) {
                    ts.setEstado(pActualizado.getEstado());
                    return ResponseEntity.noContent().build();
                }
            }
        }

        return ResponseEntity.notFound().build();
    }

    // ----------------------------------------------------------------------------------
    // Método interno para buscar un tipo de servicio por código o descripción
    // (usado por otros controladores como primerControlador)
    // ----------------------------------------------------------------------------------
    public tipoServicio buscarPorCodigoODescripcion(String entrada) {

        if (entrada == null) return null;

        String normalizado = entrada.trim().toUpperCase();

        for (tipoServicio tsActual : tablaTipoServicio) {
            if (tsActual.getCodigo().toUpperCase().equals(normalizado) ||
                    tsActual.getDescripcion().toUpperCase().equals(normalizado)) {

                // SI se encontró el tipo de registro
                return tsActual;
            }
        }

        // NO se encontró el tipo de registro
        return null;
    }
}