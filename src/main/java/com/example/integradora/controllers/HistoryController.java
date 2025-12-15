package com.example.integradora.controllers;

import com.example.integradora.models.HistoryAction;
import com.example.integradora.services.HistoryService;
import com.example.integradora.services.UndoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/history")
public class HistoryController {

    @Autowired
    private HistoryService historyService;

    @Autowired
    private UndoService undoService;

    // GET /api/history
    @GetMapping
    public ResponseEntity<HistoryAction[]> getHistory() {
        HistoryAction[] history = historyService.getAll();
        return ResponseEntity.ok(history);
    }

    // POST /api/history/undo
    @PostMapping("/undo")
    public ResponseEntity<?> undo() {
        try {
            String message = undoService.undo();
            //// JSON: {"message": "Se deshizo la creación del préstamo..."} para que salga asi, es la linea de abajo
            return ResponseEntity.ok(Map.of("message", message));
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
    }
    }
}
