package com.kelf.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransportServiceImpl implements TransportService
{
    @Autowired
    private TransportRepository repo;

    public String addTransport(Transport t)
    {
        repo.save(t);
        return "Transport Added Successfully";
    }

    public String deleteTransport(int id)
    {
        repo.deleteById(id);
        return "Transport Deleted Successfully";
    }
}