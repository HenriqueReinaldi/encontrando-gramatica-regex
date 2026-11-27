package org.teste

class Encontrar {
    String texto
    List<String> acentuadas = []

    private processar_acentuadas(){
        String padrao = /\b\w*[çãõÇÃÕ]+\w*\b/

        acentuadas = (texto =~ padrao).findAll()
    }

    Encontrar(String texto) {
        this.texto = texto

        processar_acentuadas()
    }
}
