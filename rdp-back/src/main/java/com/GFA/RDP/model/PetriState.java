package com.GFA.RDP.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PetriState {
    // Jetons / files par place visible
    private int p1WaitingCount;           // P1
    private int p2ReservedCount;          // P2
    private int p3FreeTables;             // P3
    private int p4ServedCount;            // P4

    // Comptes internes utiles au debug/monitoring
    private int seatedCount;              // clients installés (place interne)

    // Pour inspection détaillée
    private List<Client> waitingClients;     // P1
    private List<Client> reservedClients;    // P2
    private List<Client> seatedClients;      // interne
    private List<Client> servedClients;      // P4
}
