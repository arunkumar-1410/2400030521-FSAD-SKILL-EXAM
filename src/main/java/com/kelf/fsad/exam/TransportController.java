package com.kelf.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transport")
public class TransportController
{
    @Autowired
    private TransportService service;

    @PostMapping("/add")
    public String addTransport(@RequestBody Transport t)
    {
        return service.addTransport(t);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTransport(@PathVariable int id)
    {
        return service.deleteTransport(id);
    }
}