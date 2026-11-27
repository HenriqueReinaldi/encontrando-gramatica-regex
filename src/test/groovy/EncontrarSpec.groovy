import org.teste.Encontrar
import spock.lang.Specification

class EncontrarSpec extends Specification {

    def "palavras com ç, ã ou õ são encontradas"() {
        when:
        Encontrar encontrar = new Encontrar(texto)

        then:
        encontrar.acentuadas == resposta

        where:
        texto                                               | resposta
        "palavra"                                           | []
        "o cão"                                             | ["cão"]
        "o cão corre"                                       | ["cão"]
        "o grao tao CÃO corre rápido"                       | ["CÃO"]
        "maçã e banana"                                     | ["maçã"]
        "o cão coração"                                     | ["cão", "coração"]
        "pão cão são"                                       | ["pão", "cão", "são"]
        "a maçã caiu no chão, pão chão"                     | ["maçã", "chão", "pão", "chão"]
        "casa carro árvore como quando a flor e espetaculo" | []
    }

    def "frases repetidas são encontradas"() {
        when:
        Encontrar encontrar = new Encontrar(texto)

        then:
        encontrar.frases_repetidas == resposta

        where:
        texto                                                                                                                                     | resposta
        "palavra"                                                                                                                                 | [:]
        "palavra palavra"                                                                                                                         | [:]
        "Palavra Palavra"                                                                                                                         | [:]
        "Palavra. Palavra."                                                                                                                       | ["Palavra.": 2]
        "Amou daquela vez como se fosse a última."                                                                                                | [:]
        "Amou daquela vez como se fosse a última. Amou daquela vez como se fosse a última."                                                       | ["Amou daquela vez como se fosse a última.": 2]
        "Amou daquela vez como se fosse a última. Beijou sua mulher como se fosse a última."                                                      | [:]
        "Amou daquela vez como se fosse a última. Amou daquela vez como se fosse o último."                                                       | [:]
        "Subiu a construção como se fosse máquina. Subiu a construção como se fosse máquina."                                                     | ["Subiu a construção como se fosse máquina.": 2]
        "Sentou pra descansar como se fosse sábado. Sentou pra descansar como se fosse sábado."                                                   | ["Sentou pra descansar como se fosse sábado.": 2]
        "E tropeçou no céu como se fosse um bêbado. E tropeçou no céu como se fosse um bêbado."                                                   | ["E tropeçou no céu como se fosse um bêbado.": 2]
        "Deus lhe pague. Deus lhe pague."                                                                                                         | ["Deus lhe pague.": 2]
        "Deus lhe pague. Deus lhe pague. Deus lhe pague."                                                                                         | ["Deus lhe pague.": 3]
        "Amou daquela vez como se fosse a última. Beijou sua mulher como se fosse a última. Amou daquela vez como se fosse a última."             | ["Amou daquela vez como se fosse a última.": 2]
        "Sentou pra descansar como se fosse sábado. Comeu feijão com arroz como se fosse um príncipe. Sentou pra descansar como se fosse sábado." | ["Sentou pra descansar como se fosse sábado.": 2]
        "Amou daquela vez como se fosse a última. Amou daquela vez como se fosse o último. Amou daquela vez como se fosse máquina."               | [:]
        "Áeus lhe pague. Áeus lhe pague."                                                                                                         | ["Áeus lhe pague.": 2]

    }

    def "frases de 4 palavras são encontradas"() {
        when:
        Encontrar encontrar = new Encontrar(texto)

        then:
        encontrar.frases_quarteto == resposta

        where:
        texto                                                                                                                                      | resposta
        "Amou daquela vez como se fosse a última."                                                                                                 | []
        "Deus lhe pague. Deus lhe pague MUITO."                                                                                                    | ["Deus lhe pague MUITO."]
        "Deus lhe pague LEGAL. Deus lhe pague MUITO."                                                                                              | ["Deus lhe pague LEGAL.", "Deus lhe pague MUITO."]
        "palavra palavra palavra palavra."                                                                                                         | []
        "Sentou pra descansar como se fosse sábado. Comeu feijão com arroz. Como se fosse um príncipe. Sentou pra descansar como se fosse sábado." | ["Comeu feijão com arroz."]

    }
}
