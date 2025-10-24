package com.miempresa.picoyplaca.control;

import com.miempresa.picoyplaca.model.Parametro;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.*;

@RestController
public class primerControlador {

    // Mapa para llevar el conteo de consultas por placa
    private Map<String, Integer> contadorConsultas = new HashMap<>();

    @GetMapping("/consulta/{pNumPlaca}/{pFecha}/{pTipoServicio}")
    public ResponseEntity<String> consultaPicoyPlaca(
            @PathVariable String pNumPlaca,
            @PathVariable String pFecha,
            @PathVariable String pTipoServicio) {

        controladorParametro cp = new controladorParametro();
        LocalDate fecha = LocalDate.parse(pFecha);
        String nombreDia = fecha.getDayOfWeek().getDisplayName(TextStyle.FULL, new Locale("es", "ES"));

        // -------------------------------
        // 1️⃣ VALIDAR TIPO DE SERVICIO EXENTO (antes de contar)
        // -------------------------------
        Parametro pExento = (Parametro) cp.consultaParametro("Tipo_Servicio_Exento").getBody();
        if (pExento != null && pExento.getEstado().equalsIgnoreCase("Activo")) {
            if (pTipoServicio.equalsIgnoreCase(pExento.getValor())) {
                return ResponseEntity.ok("Vehículo exento por tipo de servicio: " + pTipoServicio);
            }
        }

        // -------------------------------
        // 2️⃣ VALIDAR CANTIDAD MÁXIMA
        // -------------------------------
        Parametro pCant = (Parametro) cp.consultaParametro("Cant_Max_Consultas").getBody();
        if (pCant != null && pCant.getEstado().equalsIgnoreCase("Activo")) {
            int cantMax = Integer.parseInt(pCant.getValor());
            int actuales = contadorConsultas.getOrDefault(pNumPlaca, 0);

            if (actuales >= cantMax) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("🚫 Límite de consultas alcanzado según el parámetro: " + pCant.getCodigo());
            }

            // aumentar contador solo si no es exento
            contadorConsultas.put(pNumPlaca, actuales + 1);
        }

        // -------------------------------
        // 3️⃣ VALIDAR DÍA DE PICO Y PLACA
        // -------------------------------
        char ultimoDigito = pNumPlaca.charAt(pNumPlaca.length() - 1);
        int dig = Character.getNumericValue(ultimoDigito);

        // Reglas de restricción según día
        Map<String, int[]> reglas = new HashMap<>();
        reglas.put("lunes", new int[]{0, 1});
        reglas.put("martes", new int[]{2, 3});
        reglas.put("miércoles", new int[]{4, 5});
        reglas.put("jueves", new int[]{6, 7});
        reglas.put("viernes", new int[]{8, 9});

        // Validación según el día de la fecha ingresada
        if (reglas.containsKey(nombreDia.toLowerCase())) {
            int[] restric = reglas.get(nombreDia.toLowerCase());
            for (int r : restric) {
                if (r == dig) {
                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                            .body("🚫 El vehículo con placa terminada en " + dig +
                                    " tiene restricción el día " + nombreDia);
                }
            }
        }

        // -------------------------------
        // ✅ RESPUESTA FINAL SI TODO OK
        // -------------------------------
        return ResponseEntity.ok("✅ Consulta exitosa -> Placa: " + pNumPlaca +
                ", Fecha: " + pFecha +
                ", TipoServicio: " + pTipoServicio);
    }
}
