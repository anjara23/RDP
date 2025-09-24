import React from 'react';
import { FaTable, FaUsers, FaChair } from 'react-icons/fa'; // Icônes

export default function StatsBar({ state }) {
  return (
    <div className="stats-bar">
      <div>RESTAURANT STATS</div>
        <div style={{ display: 'flex', gap: '20px', alignItems: 'center' }}>
        <span><FaTable /> Tables libres: {state.p3FreeTables}</span>
        <span><FaUsers /> En attente: {state.p1WaitingCount + state.p2ReservedCount}</span>
        <span><FaChair /> En cours de service: {state.seatedCount}</span>
        </div>

      <div>Clients servis: {state.p4ServedCount} clients</div>
    </div>
  );
}