package com.dest1.GTA_VI.controller;

import com.dest1.GTA_VI.GtaViApplication;
import com.dest1.GTA_VI.entities.GTAVI;
import com.dest1.GTA_VI.repository.GTAVIRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("gta")

public class GTAVIController {

    @Autowired
    GTAVIRepository repository;

    @GetMapping
    public List<GTAVI> mostrar (){
        return repository.findAll();
    }

    @PostMapping
    public GTAVI criar(@RequestBody GTAVI gta){
        return repository.save(gta);
    }

}