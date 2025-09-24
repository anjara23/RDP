package com.GFA.RDP.model;

public enum ClientState {
    WAITING,           // P1 : Client en attente (sans réservation)
    RESERVED_QUEUE,    // P2 : Client avec réservation (arrivé, en attente de son installation immédiate)
    SEATED,            // Place interne : client installé (en cours de repas)
    SERVED             // P4 : Client servi (a terminé)

}
