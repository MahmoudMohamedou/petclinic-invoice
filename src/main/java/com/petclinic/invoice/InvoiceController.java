package com.petclinic.invoice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InvoiceController {
    @Autowired
    private InvoiceService invoiceService;

    @GetMapping("/invoice/{id}")
    public Invoice generateInvoice(@PathVariable Long id) {
        return this.invoiceService.generatInvoice(id);
    }

}
