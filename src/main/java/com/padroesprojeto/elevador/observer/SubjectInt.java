package com.padroesprojeto.elevador.observer;

public interface SubjectInt {
    void subscribe(ObserverInt observer);
    void unsubscribe(ObserverInt observer);
    void notifyObservers(int andar, String status, String requisicoes);
}