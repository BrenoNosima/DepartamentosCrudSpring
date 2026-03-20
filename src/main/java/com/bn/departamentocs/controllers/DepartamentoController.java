package com.bn.departamentocs.controllers;

import com.bn.departamentocs.models.DepartamentoModel;
import com.bn.departamentocs.repositories.DepartamentoRepository;
import com.bn.departamentocs.services.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(path = "/departamentos")
public class DepartamentoController {
    @Autowired
    private DepartamentoService departamentoService;

    @PostMapping
    public ResponseEntity<DepartamentoModel> salvar(@RequestBody DepartamentoModel departamentoModel) {
        DepartamentoModel request = departamentoService.criar(departamentoModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/departamentos/{id}").buildAndExpand(request.getId()).toUri();
        return ResponseEntity.created(uri).body(request);
    }

    @GetMapping
    public ResponseEntity<List<DepartamentoModel>> listar() {
        List<DepartamentoModel> request = departamentoService.listar();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartamentoModel> procurarPorId(@PathVariable Long id) {
        DepartamentoModel request = departamentoService.procurarPorId(id);
        return ResponseEntity.ok().body(request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        departamentoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
