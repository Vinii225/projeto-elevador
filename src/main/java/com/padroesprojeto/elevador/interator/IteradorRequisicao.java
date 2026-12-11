//Define como percorrer os elementos.

package com.padroesprojeto.elevador.interator;

import com.padroesprojeto.elevador.model.Requisicao;

public interface IteradorRequisicao {

    boolean hasNext();
    Requisicao next();

}
