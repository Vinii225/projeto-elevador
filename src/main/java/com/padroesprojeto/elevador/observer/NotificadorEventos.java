package com.padroesprojeto.elevador.observer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class NotificadorEventos implements SubjectInt {

    private final List<ObserverInt> observers = new ArrayList<>();

    @Override
    public void subscribe(ObserverInt observer) {
        Objects.requireNonNull(observer, "O observador não pode ser nulo.");
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void unsubscribe(ObserverInt observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(int andar, String status, String requisicoes) {
        for (ObserverInt observer : new ArrayList<>(observers)) {
            observer.update(andar, status, requisicoes);
        }
    }
}