package com.petclinic.invoice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class InvoiceService {

    @Autowired
    private RestClient restClient;

    @Value("${visit.price}")
    private double amount;

    public Invoice generatInvoice(Long id) {
        var invoice = this.restClient.get().uri("/visit/" + id).retrieve().body(Invoice.class);
        invoice.setAmount(this.amount);
        return invoice;
    }

}
