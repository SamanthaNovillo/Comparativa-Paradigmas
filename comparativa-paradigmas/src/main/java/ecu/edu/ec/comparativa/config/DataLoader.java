package ecu.edu.ec.comparativa.config;

import ecu.edu.ec.comparativa.entity.HardwareEntity;
import ecu.edu.ec.comparativa.repository.HardwareRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private HardwareRepository hardwareRepository;

    @Override
    public void run(String... args) {
        if (hardwareRepository.count() == 0) {
            List<HardwareEntity> equipos = new ArrayList<>();
            Random random = new Random();
            String[] categorias = {"Laptop", "PC", "Servidor"};
            String[] modelos = {"Dell XPS", "HP Elite", "Lenovo ThinkPad", "MacBook Pro", "Acer Swift"};
            String[] estados = {"ACTIVO", "DEBAJA"};

            for (int i = 0; i < 10000; i++) {
                String categoria = categorias[random.nextInt(categorias.length)];
                String modelo = modelos[random.nextInt(modelos.length)] + " " + (i + 1);
                BigDecimal precio = BigDecimal.valueOf(500 + random.nextDouble() * 4500);
                LocalDate fechaCompra = LocalDate.now().minusYears(random.nextInt(8));
                String estado = estados[random.nextInt(estados.length)];

                equipos.add(new HardwareEntity(modelo, categoria, precio, fechaCompra, estado));
            }
            hardwareRepository.saveAll(equipos);
            System.out.println("10,000 registros de hardware generados");
        }
    }
}