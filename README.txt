ALUNO: IURI FERNANDES DE DEUS
DISCIPLINA: PADRÕES DE PROJETO

O código é uma simulação de loteria com alguns problemas centrais evidentes:

1- Os nomes não possuem semântica, tudo está incluso em um único método com múltiplas responsabilidades, números mágicos soltos: 60, 6, 15, 0.2, 0.05. O que dificulta a fatoração e a manutenção.
2-O método faz validação, sorteio e cálculo de prêmio tudo de uma vez — violação do Princípio da Responsabilidade Única (SRP). O Random é instanciado dentro de um loop, o que é ineficiente e impossibilita testes.
3- A dependência de new Random() interno torna o resultado imprevisível, impossibilitando testes de unidade confiáveis sem injeção de dependência.

Sobre o código novo:
BilheteLiteria.java  — encapsula e valida os números apostados
SorteioLoteria.java — responsável apenas pelo sorteio (Random injetado)
Premiacao.java — constantes e cálculo de prêmio isolados
Classe Premiacao com constantes e lógica de cálculo
JogoLoteria.java — orquestrador (equivalente ao metodo original, agora legível)

Testes de unidade:
BilheteLoteriaTest.java - Testes de unidade para BilheteLoteria
SorteioLoteriaTest.java - Testes de unidade para SorteioLoteria
PremiacaoTest.java -Testes de unidade para Premiacao
JogoLoteriaTest.java — testes de integração das classes com Random controlado

Princípios aplicados:
SRP (Single Responsibility Principle): a classe original tinha 4 responsabilidades num único método. Cada nova classe tem exatamente uma: BilheteLoteria valida, SorteioLoteria sorteia, Premiacao calcula o prêmio, JogoLoteria orquestra.
Injeção de dependência (DI): o Random era instanciado dentro do loop — impossível de testar. Agora é injetado no construtor de SorteioLoteria. Com new Random(42L) você controla exatamente o que vai ser sorteado, tornando qualquer teste 100% determinístico.

Nomes expressivos: metodo → jogar, num → numerosSelecionados, list2 → numerosSorteados, tot → acertos, s → candidato.
Constantes nomeadas: 0.2 virou FRACAO_CINCO, 60 virou MAX_NUMERO. Números mágicos não devem existir no código de produção.

Exceções ao invés de return 0.0: a validação agora lança IllegalArgumentException com mensagem descritiva em vez de silenciosamente retornar zero, facilitando debug.
Estratégia de testes: os testes de BilheteLoteria cobrem fronteiras (6, 15, 1, 60) e casos inválidos (null, duplicatas, fora de faixa). Os de SorteioLoteria usam seed fixo para garantir determinismo. Os de JogoLoteria descobrem o resultado do sorteio sorteador e constroem bilhetes com exatamente N acertos, o  que retira aleatoriedade nos testes.


