package desafio.itau.Springboot.controller;

import java.util.DoubleSummaryStatistics;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import desafio.itau.Springboot.dto.StatisticsResponse;
import desafio.itau.Springboot.service.TransactionService;


@RestController
@RequestMapping("/estatistica")

public class StatisticsController {
    
    private final TransactionService transactionService;

    public StatisticsController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }
    @GetMapping()
    public ResponseEntity<StatisticsResponse> getStatistics() {
        DoubleSummaryStatistics stats = transactionService.getStatistiscs();
        return ResponseEntity.ok(new StatisticsResponse(stats));
    }
    
}
