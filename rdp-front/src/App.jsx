import React from 'react';
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import { fetchState, addTables, addClient, installClient, releaseClient } from './services/api';
import Header from './components/Header';
import StatsBar from './components/StatsBar';
import ActionCards from './components/ActionCards';
import StateCards from './components/StateCards';

export default function App() {
  const queryClient = useQueryClient();

  const { data: state, isLoading, error } = useQuery({
    queryKey: ['state'],
    queryFn: fetchState,
    refetchInterval: 2000,
  });

  const addTablesMutation = useMutation({
    mutationFn: addTables,
    onSuccess: () => queryClient.invalidateQueries(['state']),
  });

  const addClientMutation = useMutation({
    mutationFn: addClient,
    onSuccess: () => queryClient.invalidateQueries(['state']),
  });

  const installClientMutation = useMutation({
    mutationFn: installClient,
    onSuccess: () => queryClient.invalidateQueries(['state']),
  });

  const releaseClientMutation = useMutation({
    mutationFn: releaseClient,
    onSuccess: () => queryClient.invalidateQueries(['state']),
  });

  if (isLoading) return <p>Chargement...</p>;
  if (error) return <p>Erreur lors du chargement des données</p>;

  return (
    <div className="app-container">
      <Header />
      <StatsBar state={state} />
      <h2>Actions</h2>
      <ActionCards
        addTables={addTablesMutation}
        addClient={addClientMutation}
        installClient={installClientMutation}
        releaseClient={releaseClientMutation}
      />
      <h2>État actuel</h2>
      <StateCards state={state} />
    </div>
  );
}