package com.pruebaTenica.BGTPactual.controller;

import com.pruebaTenica.BGTPactual.dto.SubscribeRequest;
import com.pruebaTenica.BGTPactual.service.FundService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/funds")
public class FundController {

    private final FundService fundService;

    public FundController(FundService fundService) {
        this.fundService = fundService;
    }

    @PostMapping("/{fundId}/subscribe")
    public void subscribe(@PathVariable String fundId, @RequestBody SubscribeRequest request) {

        fundService.subscribe(fundId, request);
    }

    @PostMapping("/subscriptions/{id}/cancel")
    public void cancel(@PathVariable String id) {

        fundService.cancelSubscription(id);
    }
}
