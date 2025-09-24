package com.GFA.RDP.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    private long id;
    private boolean reserved; // true si client avec réservation
    private ClientState state; // WAITING (P1) / RESERVED_QUEUE (P2) / SEATED (interne) / SERVED (P4)
}
