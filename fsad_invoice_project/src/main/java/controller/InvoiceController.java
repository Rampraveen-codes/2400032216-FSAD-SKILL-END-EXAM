package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Invoice;
import com.klef.fsad.exam.service.InvoiceService;

@RestController
public class InvoiceController 
{
    @Autowired
    InvoiceService service;

    @PostMapping("/addinvoice")
    public Invoice add(@RequestBody Invoice i)
    {
        return service.addInvoice(i);
    }

    @GetMapping("/viewall")
    public List<Invoice> view()
    {
        return service.getInvoices();
    }
}
