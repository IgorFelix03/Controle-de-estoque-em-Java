Recuperação A3 - Controle de estoque em Java

Disciplina: Algoritmos e Programação
Aluno(a): Igor Félix Flaviano

Objetivo
O programa controla o estoque de três produtos. Ele recebe o nome e a quantidade de cada produto pelo teclado e mostra se o estoque está OK ou se precisa de reposição. No final, apresenta a soma das unidades em estoque e a quantidade de produtos que precisam ser repostos.

A regra é simples: de 0 a 2 unidades, o produto precisa de reposição. A partir de 3 unidades, o estoque está OK. Quantidades negativas não são aceitas.

Etapas do desenvolvimento
Etapa 1 - Um produto
A primeira versão utiliza o Scanner para receber o nome e a quantidade. A condição quantidade <= 2 define se o produto precisa de reposição. O else trata as quantidades a partir de 3.
Quantidade	Resultado esperado antes do teste	Resultado observado na execução assistida
2	Repor	Repor
3	Estoque OK	Estoque OK


Etapa 2 - Três produtos
Na segunda versão foram usados dois vetores de três posições, um para os nomes e outro para as quantidades. O mesmo índice identifica o produto nos dois vetores. O for percorre as três posições e o while repete a leitura da quantidade enquanto ela for negativa.

Depois do cadastro, outro for percorre os vetores, soma as quantidades e conta os produtos que precisam de reposição.

Exemplo de acompanhamento do laço do relatório, com os dados Caneta 2, Caderno 3 e Lápis 5:
Índice	Produto	Quantidade	Soma acumulada	Contador de reposições
Antes do laço	-	-	0	0
0	Caneta	2	2	1
1	Caderno	3	5	1
2	Lápis	5	10	1


Etapa 3 - Classe Produto
Na versão final, os dois vetores foram substituídos por um vetor de objetos do tipo Produto.

A classe Produto guarda o nome e a quantidade em atributos privados. O construtor recebe esses dados e os métodos getNome() e getQuantidade() permitem consultar os valores. O método precisaReposicao() retorna verdadeiro quando a quantidade é menor ou igual a 2 e falso nos demais casos válidos.

A classe Main continua responsável por receber os dados, validar a quantidade, criar os objetos, gerar o relatório e calcular os totais. Assim, a regra de reposição fica na classe Produto.
Testes da versão final
Os resultados abaixo foram obtidos por execução real do código com auxílio da IA. Os três casos também foram executados na versão com dois vetores e apresentaram os mesmos resultados.

Teste 1:

![alt text](image.png)

Teste 2:

![alt text](image-1.png)

Teste 3:

![alt text](image-2.png)

Teste 4:

![alt text](image-3.png)

