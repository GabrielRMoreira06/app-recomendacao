# Projeto Final do Módulo Avançado - APP Recomendação

**Aluno:** Gabriel Rodrigues Moreira  
**Design inicial do projeto:** [Figma - Wireframe Projeto Final](https://www.figma.com/design/LdV1IAj92gqmRYkTjiDbHh/Wireframe-Projeto-Final?t=9B1lhUlnFJ3icVs0-0)

---

## DESCRIÇÃO

O aplicativo funciona com recomendações por referência. O usuário entra na sua conta, seleciona pelo menos 3 obras que gosta e então o algoritmo irá analisar as características das obras e apresentar uma lista compatível de recomendações.

---

## FUNCIONAMENTO

* **Autenticação e Armazenamento Local:**  
  O sistema de login utiliza Room para armazenamento local e verificar os dados salvos. Quando um novo usuário é cadastrado, os campos `"name"` e `"password"` são salvos localmente. Também existe o campo `"selectedIdList"` dentro da tabela que guarda as obras selecionadas para que o processo não precise ser repetido quando o usuário fizer login.

* **Seleção de Obras:**  
  Na segunda parte uma lista é exibida por uma chamada de API para que o usuário selecione as obras que gosta. Na parte superior existe uma barra de busca para que possa pesquisar as obras e na parte inferior as obras selecionadas ficam à mostra para que possam ser removidas da lista caso desejado.

* **Algoritmo de Recomendação:**  
  Quando o botão "continuar" é apertado a lista selecionada é enviada para a ViewModel. Lá, os dados como estúdio, tema, gênero, classificação indicativa, popularidade e nota são extraídos e usados para classificar a lista de recomendação.  
  1. Primeiro uma nova busca na API é feita filtrando os gêneros extraídos das obras selecionadas.  
  2. Depois cada uma das obras recebidas passa por um loop para somar pontos baseado na similaridade de dados com as obras selecionadas, cada aspecto com um peso diferente.  
  3. No fim as obras são ordenadas pelos pontos e exibidas aos usuários.

---

## PONTOS EXTRAS

* O campo de senha exige e mostra alguns requisitos como ter no mínimo 1 número.
* Antes de cadastrar um usuário o código verifica se já existe um usuário com o mesmo nome cadastrado e não permite.
* A seta de retornar não permite voltar para a tela de login.
* Na tela com a lista de recomendação cada card tem um botão "trailer" com uma intent externa.
* Enquanto as telas carregam existe uma animação de loading.
