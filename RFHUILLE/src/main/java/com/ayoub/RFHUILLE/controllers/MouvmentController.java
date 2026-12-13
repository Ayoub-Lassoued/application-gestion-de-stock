package com.ayoub.RFHUILLE.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ayoub.RFHUILLE.entites.Mouvment;
import com.ayoub.RFHUILLE.entites.MouvmentDTO;
import com.ayoub.RFHUILLE.services.MouvmentService;

@RestController
@RequestMapping("/mouvments")
@CrossOrigin(
	    origins = "http://localhost:4200",
	    allowedHeaders = "*",
	    methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS}
	)

public class MouvmentController {

    private final MouvmentService mouvmentService;

    public MouvmentController(MouvmentService mouvmentService) {
        this.mouvmentService = mouvmentService;
    }

    @PostMapping
    public ResponseEntity<Mouvment> create(@RequestBody MouvmentDTO dto) {
        return ResponseEntity.ok(mouvmentService.createMouvement(dto));
    }

   
    @GetMapping
    public ResponseEntity<List<MouvmentDTO>> getAll() {
        return ResponseEntity.ok(mouvmentService.getAllMouvments());
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<MouvmentDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(mouvmentService.getMouvmentById(id));
    }
}
