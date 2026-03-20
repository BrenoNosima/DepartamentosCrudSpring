package com.bn.departamentocs.services;

import com.bn.departamentocs.models.DepartamentoModel;
import com.bn.departamentocs.repositories.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartamentoService {
    @Autowired
    private DepartamentoRepository departamentoRepository;

    public DepartamentoModel criar(DepartamentoModel departamento) {
        return departamentoRepository.save(departamento);
    }

    public List<DepartamentoModel> listar() {
        return departamentoRepository.findAll();
    }

    public DepartamentoModel procurarPorId(Long id) {
        return departamentoRepository.findById(id).get();
    }

    public void deletar(Long id) {
        departamentoRepository.deleteById(id);
    }
}
