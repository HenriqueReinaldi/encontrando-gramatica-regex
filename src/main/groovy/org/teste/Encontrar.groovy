package org.teste

class Encontrar {
    String texto
    List<String> acentuadas = []
    Map<String, Integer> frases_repetidas = [:]

    private processar_acentuadas(){
        String padrao = /\b\w*[çãõÇÃÕ]+\w*\b/

        acentuadas = (texto =~ padrao).findAll()
    }

    private processar_frases_repetidas(){

    }

    Encontrar(String texto) {
        this.texto = texto + "\n"

        processar_acentuadas()
    }
}
