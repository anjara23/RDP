package com.GFA.RDP.api;

import com.GFA.RDP.api.dto.AddClientRequest;
import com.GFA.RDP.api.dto.AddTableRequest;
import com.GFA.RDP.model.Client;
import com.GFA.RDP.model.PetriState;
import com.GFA.RDP.service.PetriService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class RestaurantController {
    private final PetriService petri;

    public RestaurantController(PetriService petri) {
        this.petri = petri;
    }

    @GetMapping("/state")
    public PetriState getState() {
        return petri.snapshot();
    }

    @PostMapping("/tables")
    public ResponseEntity<?> addTables(@RequestBody AddTableRequest req) {
        int newCount = petri.addTables(req.count());
        return ResponseEntity.ok().body("Tables libres (P3) = " + newCount);
    }

    @PostMapping("/clients")
    public Client addClient(@RequestBody AddClientRequest req) {
        return petri.addClientDirect(req.reserved());
    }

    @PostMapping("/transitions/T2/install")
    public Client fireT2() {
        return petri.fireT2Install();
    }

    @PostMapping("/transitions/T3/release")
    public Client fireT3() {
        return petri.fireT3Release();
    }

    @DeleteMapping("/reset")
    public void reset() {
        petri.resetAll();
    }
}
