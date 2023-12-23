## LDTS_0304 - Monopoly

Este projeto consiste no jogo Monopoly. Neste jogo de tabuleiro, os jogadores levam turnos a lançar dois dados e avançam o número de casas correspondente, sendo que cada casa pode ter diferentes comportamentos. Ao calhar num espaço de propriedade, o jogador pode comprá-la (se estiver livre e tiver dinheiro) ou terá de pagar a renda ao proprietário. Também há espaços em que o jogador terá de tirar uma carta que lhe poderá tirar ou dar dinheiro ou também fazê-lo mover para uma determinada casa, espaços que não têm nenhum comportamento especial (Free parking ou Jail no caso de ser um visitante), um espaço que o colocará noutro em específico(Go to Jail) ou um espaço que obriga o jogador a obter um Double (os dois dados caírem com a mesma face) para poder mover (In Jail). Para além disso, no início de cada turno o jogador pode hipotecar, desipotecar ou trocar uma das suas propriedades com outro jogaor. Neste jogo ganha o jogador que, dado um determinado número turnos escolhido pelos jogadores incialmente, tiver mais património e dinheiro na sua banca.
Este projeto foi realizado por António Pereira(up202205501 – up202205501@up.pt),João Lamas(up202208948 – jomilamas@gmail.com) ) e 
Tiago Gonçalves(up202205081 –up202205081@up.pt).

### IMPLEMENTED FEATURES

    • **Lançamento de dados** - O jogador, quando for a sua vez, lança dois dados que determinam o número de casas que avança.
    • **Compra de propriedade** - Quando o jogador calha num espaço de propriedade ele pode comprá-la se esta já não tiver proprietário.
    • **Pagamento de renda** - Quando o jogador calha num espaço de propriedade que já tenha proprietário, ele terá de pagar ao dono uma renda.
    • **Aumento da renda** - Quando o jogador calha num espaço de propriedade que já tenha proprietário e cujo proprietário tenha duas ou mais casas do mesmo grupo, ele terá de pagar ao dono a renda vezes o número de casas dentro do mesmo grupo.
    • **Cartas** - Quando o jogador calha num espaço “Chance” ele terá de tirar uma carta que lhe poderá tirar ou dar dinheiro ou também fazê-lo mover para uma determinada casa.
    • **Prisão (Jail)** - No caso do jogador ser enviado para a prisão, para poder sair da mesma terá de lançar um double (Ambos os dados com a mesma face).
    • **Hipoteca/Recuperação de propriedade** - No início do seu turno, o jogador pode decidir se pretende hipotecar alguma propriedade, invalidando o pagamento da renda da mesma, recebendo uma parte do valor da mesma ou se pretende recuperar alguma propriedade, tendo de pagar um determinado valor, fazendo com que o pagamento da renda se torne ativo.
    • **Troca de propriedades** - No início do seu turno, o jogador pode propor uma troca de propriedades, estando ao critério do adversário decidir se aceita ou não a troca.

#### OS CLIENTES TÊM DE SER CAPAZES DE IGNORAR AS DIFERENÇAS ENTRE AS PROPRIEDADES INDIVIDUAIS E OS GRUPOS DE PROPRIEDADES

**Problema em questão**

Na classe property, era necessário ter propriedades individuais como casas e estações de comboio, mas também era necessário agrupá-las, por exemplo as quatro estações de comboio, ou seja, é uma hierarquia parte-todo. No entanto, queríamos aplicar os mesmos métodos tanto nas propriedades individuais como nos grupos de propriedades sem a necessidade de muita lógica condicional.

**O Padrão de Design”
Nós aplicamos o padrão **composite**. Este permite que representemos uma hierarquia parte-todo, na qual não seja preciso distinguir entre as folhas, que são propriedades individuais, das composições, que são os grupos de propriedades.

**Implementação**

A figura seguinte mostra como as funções do padrão foram mapeadas para as classes de aplicação.

![image](https://github.com/FEUP-LDTS-2023/project-l03gr04/assets/145542732/b38ed38c-3a4d-46dd-93f4-fe82e139877d)


As classes podem ser encontradas nos seguintes ficheiros:

[MonopolyProperty](https://github.com/FEUP-LDTS-2023/project-l03gr04/blob/final-delivery/src/main/java/Property/MonopolyProperty.java)

[IndividualProperty](https://github.com/FEUP-LDTS-2023/project-l03gr04/blob/final-delivery/src/main/java/Property/IndividualProperty.java)

[GroupProperty](https://github.com/FEUP-LDTS-2023/project-l03gr04/blob/final-delivery/src/main/java/Property/GroupProperty.java)





**Consequências**

O uso do padrão **composite** no nosso design atual permitiu-nos:

- Conseguimos aplicar os mesmo métodos, embora eles tenham diferente implementação, para propriedades individual e grupos sem a necessidade de lógica condicional.

- Se quisermos expandir, isto é, adicionar mais leafs ou composites será simples.



#### É NECESSÁRIA A DISTINÇÃO DO ESTADO ATUAL DO JOGO PARA DETERMINAR A PRÓXIMA AÇÃO

**Problema em questão**

No decorrer do jogo é necessário saber se este se encontra no menu principal (antes de iniciar o jogo), no jogo ou no menu final (após o término do jogo), de modo a ser possível determinar a próxima ação a ser tomada.

**O Padrão de Design”
Nós aplicamos o padrão **state**. Este permite que o jogo altere o seu comportamento conforme o seu estado interno. Este padrão é útil quando um determinado objeto pode ter vários comportamentos que são dependentes do seu estado interno, sendo que as transições entre os estados ocorrem durante a execução.

**Implementação**

As classes podem ser encontradas nos seguintes ficheiros:

[State](https://github.com/FEUP-LDTS-2023/project-l03gr04/blob/final-delivery/src/main/java/State/State.java)

[GameState](https://github.com/FEUP-LDTS-2023/project-l03gr04/blob/final-delivery/src/main/java/State/GameState.java)

[MainMenuState](https://github.com/FEUP-LDTS-2023/project-l03gr04/blob/final-delivery/src/main/java/State/MainMenuState.java)

[EndState](https://github.com/FEUP-LDTS-2023/project-l03gr04/blob/final-delivery/src/main/java/State/EndState.java)



**Consequências**

O uso do padrão **state** no nosso design atual permitiu-nos:

- Localizar e separar comportamentos para diferentes estados.

- Tornar as transições entre estados explícitas.

![image](https://github.com/FEUP-LDTS-2023/project-l03gr04/assets/145542678/6d7d3208-12b0-4eaa-b146-66eafb26fae8)


#### UML DIAGRAM

A figura seguinte mostra o diagrama de classes, os seus relacionamentos e as operações e atributos das classes. 

![image](https://github.com/FEUP-LDTS-2023/project-l03gr04/assets/145542732/8f8e091d-a28d-462d-9f69-af17bbc6c2ab)


## TESTING

### Screenshot of coverage report

![image](https://github.com/FEUP-LDTS-2023/project-l03gr04/assets/145542732/0ee99332-0492-4bbf-ae76-ead0073da81a)


### SELF-EVALUATION

António Pereira - 33.3 %
João Lamas - 33.3 %
Tiago Gonçalves - 33.3 %

