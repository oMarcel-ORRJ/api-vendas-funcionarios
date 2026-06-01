package org.example.apivendah2.controller;

import org.example.apivendah2.model.Venda;
import org.example.apivendah2.service.VendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/vendas")
public class VendaController {
    @Autowired
    private VendaService vendaService;

    @GetMapping
    public List<Venda> findAll() { return vendaService.findAll(); }

    @GetMapping("/{id}")
    public Optional<Venda> findById(@PathVariable Long id) { return vendaService.findById(id); }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody Venda venda) {
        try {
            return ResponseEntity.ok(vendaService.save(venda));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Venda venda) {
        try {
            Venda vendaAtualizada = vendaService.update(id, venda);
            if (vendaAtualizada == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(vendaAtualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { vendaService.delete(id); }
}
