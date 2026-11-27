package org.teste

import java.util.regex.Matcher

class Encontrar {
    String texto
    List<String> acentuadas = []
    List<String> frases_quarteto = []
    Map<String, Integer> frases_repetidas = [:]


    private String letras_maiusculas = "A-ZÀ-ÖÙ-Ü"
    private String letras = "A-ZÀ-ÖÙ-Üà-ïò-öù-üa-z"

    private processar_acentuadas(){
        String padrao = /\b\w*[çãõÇÃÕ]+\w*\b/

        acentuadas = (texto =~ padrao).findAll()
    }

    private processar_frases_repetidas(){

        String padrao_achar = /([${letras_maiusculas}]+[^.!?\n]+[.!?\n]+)(?=[\w\W]*?\1)/

        List<String> repetidas = (texto =~ padrao_achar).collect{it[1]}
        for (String frase : repetidas) {
            String padrao_frase = /${frase}/
            int quantia = (texto =~ padrao_frase).findAll().size()
            frases_repetidas[frase] = quantia
        }
    }

    private processar_frases_quarteto(){

        String padrao = /[${letras_maiusculas}]+[${letras}]+[ ]+[${letras}]+[ ]+[${letras}]+[ ]+[${letras}]+[.!?\n]/

        frases_quarteto = (texto =~ padrao).findAll()
    }

    Encontrar(String texto) {
        this.texto = texto + "\n"

        processar_acentuadas()
        processar_frases_repetidas()
        processar_frases_quarteto()
    }
}
