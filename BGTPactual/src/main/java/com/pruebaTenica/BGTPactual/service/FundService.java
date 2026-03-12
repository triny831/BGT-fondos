package com.pruebaTenica.BGTPactual.service;

import com.pruebaTenica.BGTPactual.dto.SubscribeRequest;

public interface FundService {

    void subscribe(String foundId, SubscribeRequest request);
    void cancelSubscription(String subscriptionId);
}
