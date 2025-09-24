import React from 'react';
import { FaPlus, FaUserPlus, FaChair, FaCoffee } from 'react-icons/fa';

export default function ActionCards({ addTables, addClient, installClient, releaseClient }) {
  return (
    <div className="card-grid">
      <div className="card" onClick={() => addTables.mutate(1)}>
        <h3>Tables</h3>
        <FaPlus size={30} />
      </div>
      <div className="card" onClick={() => addClient.mutate(true)}>
        <h3>Réservé</h3>
        <FaUserPlus size={30} />
      </div>
      <div className="card" onClick={() => addClient.mutate(false)}>
        <h3>Non Réservé</h3>
        <FaUserPlus size={30} />
      </div>
      <div className="card notification-card" onClick={() => installClient.mutate()}>
        <h3>Installer Client (T2)</h3>
        <FaCoffee size={30} />
      </div>
      <div className="card notification-card" onClick={() => releaseClient.mutate()}>
        <h3>Libérer Table (T3)</h3>
        <FaChair size={30} />
      </div>
    </div>
  );
}