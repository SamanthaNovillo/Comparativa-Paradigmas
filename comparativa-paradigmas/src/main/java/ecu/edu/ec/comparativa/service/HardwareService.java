package ecu.edu.ec.comparativa.service;

import ecu.edu.ec.comparativa.entity.HardwareEntity;
import ecu.edu.ec.comparativa.repository.HardwareRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class HardwareService {

    @Autowired
    private HardwareRepository hardwareRepository;

    public Map<String, Map<String, Object>> procesarImperativo() {
        List<HardwareEntity> todos = hardwareRepository.findAll();
        LocalDate fechaLimite = LocalDate.now().minusYears(5);

        List<HardwareEntity> filtrados = new ArrayList<>();
        for (HardwareEntity h : todos) {
            if (h.getEstado().equals("ACTIVO") && h.getFechaCompra().isAfter(fechaLimite)) {
                filtrados.add(h);
            }
        }

        Map<String, List<HardwareEntity>> grupos = new HashMap<>();
        for (HardwareEntity h : filtrados) {
            grupos.computeIfAbsent(h.getCategoria(), k -> new ArrayList<>()).add(h);
        }

        Map<String, Map<String, Object>> resultado = new HashMap<>();
        for (Map.Entry<String, List<HardwareEntity>> entry : grupos.entrySet()) {
            String categoria = entry.getKey();
            List<HardwareEntity> equipos = entry.getValue();

            BigDecimal suma = BigDecimal.ZERO;
            HardwareEntity masCaro = equipos.get(0);
            for (HardwareEntity h : equipos) {
                suma = suma.add(h.getPrecio());
                if (h.getPrecio().compareTo(masCaro.getPrecio()) > 0) {
                    masCaro = h;
                }
            }
            BigDecimal promedio = suma.divide(BigDecimal.valueOf(equipos.size()), 2, java.math.RoundingMode.HALF_UP);

            Map<String, Object> stats = new HashMap<>();
            stats.put("valorTotal", suma);
            stats.put("precioPromedio", promedio);
            stats.put("equipoMasCaro", masCaro.getModelo() + " - $" + masCaro.getPrecio());
            resultado.put(categoria, stats);
        }
        return resultado;
    }

    public Map<String, Map<String, Object>> procesarFuncional() {
        LocalDate fechaLimite = LocalDate.now().minusYears(5);

        return hardwareRepository.findAll().stream()
                .filter(h -> h.getEstado().equals("ACTIVO") && h.getFechaCompra().isAfter(fechaLimite))
                .collect(Collectors.groupingBy(HardwareEntity::getCategoria))
                .entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> {
                            List<HardwareEntity> equipos = entry.getValue();
                            BigDecimal suma = equipos.stream().map(HardwareEntity::getPrecio).reduce(BigDecimal.ZERO, BigDecimal::add);
                            BigDecimal promedio = suma.divide(BigDecimal.valueOf(equipos.size()), 2, java.math.RoundingMode.HALF_UP);
                            HardwareEntity masCaro = equipos.stream().max(Comparator.comparing(HardwareEntity::getPrecio)).orElse(null);

                            Map<String, Object> stats = new HashMap<>();
                            stats.put("valorTotal", suma);
                            stats.put("precioPromedio", promedio);
                            stats.put("equipoMasCaro", masCaro != null ? masCaro.getModelo() + " - $" + masCaro.getPrecio() : "N/A");
                            return stats;
                        }
                ));
    }
}