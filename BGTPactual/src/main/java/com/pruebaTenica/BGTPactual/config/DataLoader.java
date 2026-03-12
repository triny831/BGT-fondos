package com.pruebaTenica.BGTPactual.config;

import com.pruebaTenica.BGTPactual.models.Fund;
import com.pruebaTenica.BGTPactual.repository.FundRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataLoader implements CommandLineRunner {

    private final FundRepository fundRepository;

    public DataLoader(FundRepository fundRepository) {
        this.fundRepository = fundRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (fundRepository.count() == 0) {
            List<Fund> funds = List.of(
                    new Fund("1", "FPV_BTG_PACTUAL_RECAUDADORA", 75000.0, "FPV"),
                    new Fund("2", "FPV_BGT_PACTUAL_ECOPETROL", 125000.0, "FPV"),
                    new Fund("3", "DEUDAPRIVADA", 50000.0, "FIC"),
                    new Fund("4", "FPV_BTG_PACTUAL_DINAMICA", 100000.0, "FPV"),
                    new Fund("5", "FDO-ACCIONES", 250000.0, "FIC")
            );

            fundRepository.saveAll(funds);

            System.out.println("Fondos cargados correctamente");
        }
    }
}
