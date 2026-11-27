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
}
