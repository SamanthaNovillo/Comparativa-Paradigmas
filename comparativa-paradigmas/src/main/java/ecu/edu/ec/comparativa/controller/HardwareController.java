package ecu.edu.ec.comparativa.controller;

import ecu.edu.ec.comparativa.service.HardwareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/hardware")
public class HardwareController {

    @Autowired
    private HardwareService hardwareService;

    @GetMapping("/reporte/imperativo")
    public Map<String, Map<String, Object>> obtenerReporteImperativo() {
        return hardwareService.procesarImperativo();
    }

    @GetMapping("/reporte/funcional")
    public Map<String, Map<String, Object>> obtenerReporteFuncional() {
        return hardwareService.procesarFuncional();
    }
}