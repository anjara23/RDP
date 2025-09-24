import React from 'react';
import { FaHourglassHalf, FaBookmark, FaTable, FaUtensils, FaChair } from 'react-icons/fa';

export default function StateCards({ state }) {
  return (
    <div className="card-grid">
      <div className="card">
        <FaHourglassHalf size={30} />
        <h3>Clients en attente</h3>
        <p>{state.p1WaitingCount}</p>
      </div>
      <div className="card">
        <FaBookmark size={30} />
        <h3>Réservation</h3>
        <p>{state.p2ReservedCount}</p>
      </div>
      <div className="card">
        <FaTable size={30} />
        <h3>Tables libres</h3>
        <p>{state.p3FreeTables}</p>
      </div>
      <div className="card">
        <FaUtensils size={30} />
        <h3>Clients servis</h3>
        <p>{state.p4ServedCount}</p>
      </div>
      <div className="card">
        <FaChair size={30} />
        <h3>Clients en cours de service</h3>
        <p>{state.seatedCount}</p>
      </div>
    </div>
  );
}