package com.GFA.RDP.service;

import com.GFA.RDP.model.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PetriService {

    private final Queue<Client> p1Waiting = new ArrayDeque<>();      // P1
    private final Queue<Client> p2Reserved = new ArrayDeque<>();     // P2
    private final List<Client> seated = new ArrayList<>();           // interne
    private final List<Client> p4Served = new ArrayList<>();         // P4

    private int p3FreeTables = 0;                                    // P3

    private final AtomicLong seq = new AtomicLong(1);

    // T1 : Arrivée d'un client (ajout client)
    public synchronized Client fireT1AddClient(boolean reserved) {
        Client c = new Client(seq.getAndIncrement(), reserved,
                reserved ? ClientState.RESERVED_QUEUE : ClientState.WAITING);

        if (reserved) {
            p2Reserved.add(c); // P2
        } else {
            p1Waiting.add(c);  // P1
        }
        return c;
    }

    // T2 : Installer client
    public synchronized Client fireT2Install() {
        if (p3FreeTables <= 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Aucune table libre (P3=0)");
        }
        Client c = p2Reserved.poll();
        if (c == null) {
            c = p1Waiting.poll();
        }
        if (c == null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Aucun client à installer");
        }
        p3FreeTables -= 1;
        c.setState(ClientState.SEATED);
        seated.add(c);
        return c;
    }

    // T3 : Libérer table
    public synchronized Client fireT3Release() {
        if (seated.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Aucun client installé à libérer");
        }
        Client c = seated.remove(0);
        c.setState(ClientState.SERVED);
        p4Served.add(c);
        p3FreeTables += 1;
        return c;
    }

    // Gestion des ressources
    public synchronized int addTables(int count) {
        if (count <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le nombre de tables doit être > 0");
        }
        p3FreeTables += count;
        return p3FreeTables;
    }

    public synchronized Client addClientDirect(boolean reserved) {
        return fireT1AddClient(reserved);
    }

    // Lecture état
    public synchronized PetriState snapshot() {
        return PetriState.builder()
                .p1WaitingCount(p1Waiting.size())
                .p2ReservedCount(p2Reserved.size())
                .p3FreeTables(p3FreeTables)
                .p4ServedCount(p4Served.size())
                .seatedCount(seated.size())
                .waitingClients(List.copyOf(p1Waiting))
                .reservedClients(List.copyOf(p2Reserved))
                .seatedClients(List.copyOf(seated))
                .servedClients(List.copyOf(p4Served))
                .build();
    }

    public synchronized void resetAll() {
        p1Waiting.clear();
        p2Reserved.clear();
        seated.clear();
        p4Served.clear();
        p3FreeTables = 0;
        seq.set(1);
    }
}
