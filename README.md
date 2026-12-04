# BlackBattleship

Testes de aceitação (caixa-preta) ao jogo [Battleship Online do papergames.io](https://papergames.io/en/battleship) — Engenharia de Software, ficha laboratorial n.º 5 (ISCTE, 2026/2027).

## Grupo
| Número | Nome |
| --- | --- |
| 129865 | Alexandra Cardoso |
| 129867 | Joana Cardoso |
| 129888 | Rúben Carvalho |

---

# Product Backlog

Product backlog em Scrum do jogo de Batalha Naval online do papergames.io. Foi construído a partir da consulta direta das páginas do site a 27/11/2026.

## Como ler este backlog

- **Formato das user stories:** *Como* &lt;papel&gt;, *quero* &lt;objetivo&gt;, *para* &lt;benefício&gt;.
- **Critérios de aceitação:** em formato **Dado / Quando / Então**. Cada critério descreve um resultado observável no browser (texto, URL, título, elemento visível), para poder ser verificado diretamente num teste de caixa-preta com Selenium.
- **Rótulos da interface:** aparecem entre aspas e em inglês, exatamente como estão no site (`/en/`), para servirem de base aos localizadores.
- **Prioridade:** MoSCoW (Must, Should, Could, Won't).
- **Estimativa:** story points (SP), escala de Fibonacci.
- **Automatizável** (com Selenium WebDriver, sem acesso ao código): ✅ sim, de forma determinística.
- **Âmbito:** só constam funcionalidades que podem ser testadas por automação de caixa-preta. Ficaram de fora o registo e início de sessão (verificação anti-robô), a penalização por abandono e o torneio diário (efeitos só visíveis em dados internos ou ao fim de 24 horas) e o pagamento de subscrições (pagamento real). Também ficaram de fora as funcionalidades cujo resultado depende de aleatoriedade, de outros jogadores ou de tempo (adversário aleatório, fim de partida, temporizador, revanche, presentes, emojis, chat e simulação de ecrã de telemóvel), por não poderem ser testadas de forma determinística.
- **¹ A confirmar na gravação:** comportamento dentro da partida que não é visível no conteúdo estático das páginas. Deve ser confirmado ao gravar o cenário no Selenium IDE.

## Resumo

| ID            | User Story | Épico | Prioridade | Estimativa | Automatizável |
|---------------| --- | --- | --- | --- | --- |
| [US01](#us01) | Abrir a página do jogo | E1 Página do jogo e navegação | Must | 1 | ✅ |
| [US02](#us02) | Navegar para o jogo a partir do menu | E1 Página do jogo e navegação | Must | 2 | ✅ |
| [US03](#us03) | Ver jogos semelhantes | E1 Página do jogo e navegação | Could | 1 | ✅ |
| [US04](#us04) | Convidar um amigo por ligação | E2 Modos de jogo e acesso | Must | 5 | ✅ |
| [US05](#us05) | Ver a classificação diária | E6 Classificações e torneios | Should | 2 | ✅ |
| [US06](#us06) | Criar um torneio privado | E6 Classificações e torneios | Should | 5 | ✅ |
| [US07](#us07) | Ler as regras do jogo | E7 Ajuda e regras | Must | 1 | ✅ |
| [US08](#us08) | Explorar a loja | E10 Loja | Could | 2 | ✅ |
| [US09](#us09) | Jogar contra o robô | E2 Modos de jogo e acesso | Must | 5 | ✅ |
| [US10](#us10) | Escolher um nickname como convidado | E2 Modos de jogo e acesso | Must | 3 | ✅ |
| [US11](#us11) | Consultar o arsenal | E5 Armas | Should | 3 | ✅ |
| [US12](#us12) | Conhecer o ranking RANKA | E6 Classificações e torneios | Should | 2 | ✅ |
| [US13](#us13) | Consultar "Os meus torneios" | E6 Classificações e torneios | Could | 2 | ✅ |
| [US14](#us14) | Ler dicas de estratégia | E7 Ajuda e regras | Could | 1 | ✅ |
| [US15](#us15) | Abrir os guias de jogo | E7 Ajuda e regras | Could | 1 | ✅ |
| [US16](#us16) | Seguir o papergames nas redes sociais | E9 Comunidade e informação legal | Could | 1 | ✅ |
| [US17](#us17) | Ver as grelhas e a frota | E3 Tabuleiro e frota | Must | 3 | ✅ |
| [US18](#us18) | Disparar e ver o resultado do tiro | E4 Combate | Must | 5 | ✅ |
| [US19](#us19) | Usar o grande míssil | E5 Armas | Should | 3 | ✅ |
| [US20](#us20) | Consultar as perguntas frequentes | E7 Ajuda e regras | Should | 2 | ✅ |
| [US21](#us21) | Instalar a app móvel | E8 Plataformas e integração | Could | 1 | ✅ |
| [US22](#us22) | Integrar o jogo num site | E8 Plataformas e integração | Could | 2 | ✅ |
| [US23](#us23) | Consultar as políticas do site | E9 Comunidade e informação legal | Must | 1 | ✅ |
| [US24](#us24) | Consultar o changelog | E9 Comunidade e informação legal | Could | 1 | ✅ |

---

## E1 — Página do jogo e navegação

<a id="us01"></a>
### US01 — Abrir a página do jogo

**Como** visitante, **quero** abrir a página da Batalha Naval, **para** conhecer o jogo e começar a jogar.

Prioridade: Must · Estimativa: 1 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que abro `https://papergames.io/en/battleship`, **então** o título do separador é "Battleships: Battleship Online, Free Online Battleship Game".
2. **Dado** que a página carregou, **então** o cabeçalho principal mostra "Battleship Online" e o subtítulo "First to sink all opponent ships wins".
3. **Dado** que a página carregou, **então** estão visíveis os botões "Play with a friend", "Play vs robot", "Create tournament" e "Play online with a random player".

<a id="us02"></a>
### US02 — Navegar para o jogo a partir do menu

**Como** visitante, **quero** chegar à Batalha Naval pelo menu do site, **para** encontrar o jogo sem conhecer o endereço.

Prioridade: Must · Estimativa: 2 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que estou em `https://papergames.io/en/`, **quando** abro o menu e escolho "Battleship" na secção "Games", **então** o URL passa a ser `https://papergames.io/en/battleship`.
2. **Dado** que estou na página da Batalha Naval, **quando** escolho "Home" no menu, **então** volto à página inicial, com o título "2 Player Games, IO Games and Paper Games - papergames.io".

<a id="us03"></a>
### US03 — Ver jogos semelhantes

**Como** jogador, **quero** ver jogos parecidos com a Batalha Naval, **para** experimentar outros jogos do site.

Prioridade: Could · Estimativa: 1 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que estou na página da Batalha Naval, **então** existe a secção "Similar games" com Connect 4, Gomoku e Tic Tac Toe.
2. **Quando** clico em "Connect 4" nessa secção, **então** o URL passa a ser `https://papergames.io/en/connect4`.

---

## E2 — Modos de jogo e acesso

<a id="us04"></a>
### US04 — Convidar um amigo por ligação

**Como** jogador, **quero** criar uma partida e enviar a ligação a um amigo, **para** jogarmos os dois.

Prioridade: Must · Estimativa: 5 SP · Automatizável: ✅ (com duas sessões do WebDriver)

**Critérios de aceitação**
1. **Dado** que estou na página da Batalha Naval, **quando** clico em "Play with a friend", **então** é apresentada uma ligação única de convite, que posso copiar.
2. **Dado** que tenho a ligação, **quando** um segundo jogador a abre noutro browser, **então** entra na mesma partida sem ser preciso criar conta.
3. **Dado** que os dois jogadores estão na partida, **então** o jogo começa e é indicado de quem é a vez.

---

## E6 — Classificações e torneios

<a id="us05"></a>
### US05 — Ver a classificação diária

**Como** jogador, **quero** ver a classificação do dia e o tempo que falta para terminar, **para** saber a minha posição.

Prioridade: Should · Estimativa: 2 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que estou na página da Batalha Naval, **então** é visível "Daily leaderboard, ends in" seguido de uma contagem decrescente no formato hh:mm:ss.
2. **Quando** clico em "See all", **então** abre a classificação completa do torneio diário.

<a id="us06"></a>
### US06 — Criar um torneio privado

**Como** organizador, **quero** criar um torneio privado e partilhá-lo, **para** competir só com o meu grupo.

Prioridade: Should · Estimativa: 5 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que estou na página da Batalha Naval, **quando** clico em "Create tournament", **então** abre `https://papergames.io/en/t/create-tournament`.
2. **Dado** que estou nessa página, **então** existe um campo para o nome do torneio, com a indicação "This is what your friends will see".
3. **Dado** que preenchi o nome e confirmei, **então** é gerada uma ligação única para partilhar o torneio.

> Nota (28/11/2026): ao confirmar a criação do torneio sem sessão iniciada, o site apresenta a janela de início de sessão ("Welcome back!") em vez de gerar a ligação de partilha, fazendo o teste ao critério 3 falhar por bloqueio de autenticação.

---

## E7 — Ajuda e regras

<a id="us07"></a>
### US07 — Ler as regras do jogo

**Como** visitante, **quero** ler as regras na página do jogo, **para** saber jogar antes de começar.

Prioridade: Must · Estimativa: 1 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que estou na página da Batalha Naval, **então** existe a secção "Rules of Battleship game online".
2. **Dado** que estou nessa secção, **então** existem as subsecções "Gifts" e "Weapons".

---

## E10 — Loja

<a id="us08"></a>
### US08 — Explorar a loja

**Como** jogador, **quero** ver a loja, **para** saber o que posso desbloquear com moedas.

Prioridade: Could · Estimativa: 2 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Quando** escolho "Shop" no menu, **então** abre `https://papergames.io/en/shop`.
2. **Dado** que estou na loja, **então** existem as categorias "Coins", "Monsters", "Emojis" e "Boosters".

---

## E2 — Modos de jogo e acesso

<a id="us09"></a>
### US09 — Jogar contra o robô

**Como** jogador, **quero** jogar contra o computador, **para** jogar a qualquer hora, mesmo sem adversários disponíveis.

Prioridade: Must · Estimativa: 5 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que estou na página da Batalha Naval, **quando** clico em "Play vs robot", **então** começa uma partida contra o robô, sem ser preciso criar conta.¹
2. **Dado** que a partida começou, **então** são apresentadas a minha grelha e a grelha do robô.¹
3. **Dado** que a partida começou, **então** o robô joga automaticamente na vez dele, sem intervenção do utilizador.¹

<a id="us10"></a>
### US10 — Escolher um nickname como convidado

**Como** visitante, **quero** escolher um nickname sem criar conta, **para** ser identificado pelos adversários.

Prioridade: Must · Estimativa: 3 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que ainda não defini um nickname, **quando** inicio uma partida, **então** é-me pedido um nickname.¹
2. **Dado** que introduzi um nickname e confirmei, **então** a janela fecha e o nickname aparece associado ao meu lado da partida.¹
3. **Dado** que já defini um nickname, **quando** inicio outra partida na mesma sessão, **então** o nickname não volta a ser pedido.¹

---

## E5 — Armas

<a id="us11"></a>
### US11 — Consultar o arsenal

**Como** jogador, **quero** ver as armas que tenho e escolher qual usar, **para** decidir o tipo de tiro.

Prioridade: Should · Estimativa: 3 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que a partida começou, **então** o míssil simples (1 casa) está disponível sem limite de utilizações.
2. **Dado** que a partida começou, **então** tenho 2 grandes mísseis disponíveis.
3. **Dado** que escolho uma arma, **então** fica assinalada como a arma ativa para o próximo tiro.¹

---

## E6 — Classificações e torneios

<a id="us12"></a>
### US12 — Conhecer o ranking RANKA

**Como** jogador, **quero** perceber como funciona o ranking geral, **para** saber como subir na classificação.

Prioridade: Should · Estimativa: 2 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que estou na página da Batalha Naval, **então** é visível a secção "RANKA" com o texto "General ranking since 30 days.".
2. **Quando** clico em "Learn more", **então** abre `https://papergames.io/en/blog/ranka`.
3. **Dado** que estou nessa página, **então** é explicado que cada jogador começa com 1000 pontos e que o ranking cobre os últimos 30 dias.

<a id="us13"></a>
### US13 — Consultar "Os meus torneios"

**Como** organizador, **quero** ver a lista dos torneios que criei, **para** os gerir.

Prioridade: Could · Estimativa: 2 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que abro "My tournaments" no menu, **então** o URL é `https://papergames.io/en/t/my-tournaments` e o cabeçalho é "My tournaments".
2. **Dado** que estou nessa página, **então** a tabela tem as colunas "Tournament name", "Mode", "Game", "Number of participants", "Status" e "Created at".
3. **Dado** que ainda não criei torneios, **então** a tabela não tem linhas e a paginação mostra "0 of 0", com "Items per page:" igual a 10.
4. **Quando** clico em "Create tournament" nessa página, **então** abre a página de criação de torneios.

---

## E7 — Ajuda e regras

<a id="us14"></a>
### US14 — Ler dicas de estratégia

**Como** jogador, **quero** ler dicas de estratégia, **para** ganhar mais partidas.

Prioridade: Could · Estimativa: 1 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que estou na página da Batalha Naval, **então** existe a secção "Battleships strategy: tactics to win".
2. **Dado** que estou nessa secção, **então** existem as subsecções "Maximizing your chances of a hit when starting a game" e "Targeting effectively".

<a id="us15"></a>
### US15 — Abrir os guias de jogo

**Como** jogador, **quero** aceder aos guias de jogo, **para** aprender as regras dos vários jogos.

Prioridade: Could · Estimativa: 1 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que abro o menu, **quando** escolho "Game guides", **então** abre `https://papergames.io/docs/game-guides/`.

---

## E9 — Comunidade e informação legal

<a id="us16"></a>
### US16 — Seguir o papergames nas redes sociais

**Como** jogador, **quero** encontrar as redes sociais do site, **para** acompanhar novidades e falar com outros jogadores.

Prioridade: Could · Estimativa: 1 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que estou em qualquer página, **então** o rodapé tem a secção "Follow us" com Discord, 𝕏, Facebook, YouTube e Instagram.
2. **Dado** que inspeciono a ligação do Discord, **então** aponta para `discord.gg`.

---

## E3 — Tabuleiro e frota

<a id="us17"></a>
### US17 — Ver as grelhas e a frota

**Como** jogador, **quero** ver a minha grelha com a frota e a grelha do adversário, **para** saber o que defendo e onde posso disparar.

Prioridade: Must · Estimativa: 3 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que a partida começou, **então** cada grelha tem 10 × 10 casas (100 no total).¹
2. **Dado** que a partida começou, **então** a minha frota já está colocada aleatoriamente: 5 navios com 5, 4, 3, 3 e 2 casas, ou seja, 17 casas ocupadas.
3. **Dado** que a partida começou, **então** os navios do adversário não estão visíveis na grelha dele.¹

---

## E4 — Combate

<a id="us18"></a>
### US18 — Disparar e ver o resultado do tiro

**Como** jogador, **quero** disparar sobre uma casa da grelha adversária, **para** tentar atingir os navios inimigos.

Prioridade: Must · Estimativa: 5 SP · Automatizável: ✅ (contra o robô)

**Critérios de aceitação**
1. **Dado** que é a minha vez, **quando** clico numa casa da grelha adversária ainda não atingida, **então** o tiro é registado nessa casa.¹
2. **Dado** que o tiro acertou num navio, **então** a casa mostra fogo; **se** falhou, mostra um salpico de água.
3. **Dado** que uma casa já foi atingida, **quando** clico nela outra vez, **então** não é efetuado um novo tiro.¹
4. **Dado** que não é a minha vez, **quando** clico na grelha adversária, **então** não é efetuado nenhum tiro.¹

---

## E5 — Armas

<a id="us19"></a>
### US19 — Usar o grande míssil

**Como** jogador, **quero** usar o grande míssil, **para** atingir várias casas de uma só vez.

Prioridade: Should · Estimativa: 3 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que tenho grandes mísseis, **quando** disparo um sobre uma casa que não esteja na borda da grelha, **então** são atingidas 5 casas em forma de cruz: a escolhida e as 4 adjacentes.
2. **Dado** que disparei um grande míssil, **então** o número de grandes mísseis disponíveis diminui em 1.¹
3. **Dado** que gastei os 2 grandes mísseis iniciais e não obtive outros através de presentes, **então** a arma deixa de poder ser escolhida.¹

---

## E7 — Ajuda e regras

<a id="us20"></a>
### US20 — Consultar as perguntas frequentes

**Como** visitante, **quero** consultar as perguntas frequentes, **para** esclarecer dúvidas sem contactar ninguém.

Prioridade: Should · Estimativa: 2 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que estou na página da Batalha Naval, **então** existe a secção "Frequently asked questions" com 7 perguntas:
   - "How do you win at Battleship?"
   - "How many ships are in Battleship?"
   - "What is the best Battleship strategy?"
   - "What weapons can I use in Battleship?"
   - "Can I play Battleship against the computer?"
   - "How big is the Battleship board?"
   - "Is Battleship free on papergames.io?"
2. **Quando** seleciono uma pergunta, **então** a respetiva resposta fica visível.¹

---

## E8 — Plataformas e integração

<a id="us21"></a>
### US21 — Instalar a app móvel

**Como** jogador, **quero** encontrar as apps oficiais, **para** jogar no telemóvel.

Prioridade: Could · Estimativa: 1 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que estou na página da Batalha Naval, **então** são visíveis os emblemas "Get it on Playstore" e "Get it on the AppStore".
2. **Dado** que inspeciono esses emblemas, **então** apontam, respetivamente, para `play.google.com` (app `io.papergames.app`) e para `apps.apple.com`.

<a id="us22"></a>
### US22 — Integrar o jogo num site

**Como** programador parceiro, **quero** saber como integrar o jogo no meu site, **para** o oferecer aos meus utilizadores.

Prioridade: Could · Estimativa: 2 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que estou na página da Batalha Naval, **então** existe a ligação "Integrate this game".
2. **Quando** escolho "Developers" no menu "Resources", **então** abre `https://developers.papergames.io`.

---

## E9 — Comunidade e informação legal

<a id="us23"></a>
### US23 — Consultar as políticas do site

**Como** utilizador, **quero** consultar a política de privacidade, os termos e a política de moderação, **para** saber como os meus dados e conteúdos são tratados.

Prioridade: Must · Estimativa: 1 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que estou em qualquer página, **então** o rodapé tem as ligações "Privacy", "Terms & conditions" e "Content moderation".
2. **Quando** clico em "Privacy", **então** abre `https://papergames.io/en/blog/privacy-policy`.
3. **Quando** clico em "Terms & conditions", **então** abre `https://papergames.io/en/blog/terms-conditions`.
4. **Quando** clico em "Content moderation", **então** abre `https://papergames.io/en/blog/content-moderation-policy`.

<a id="us24"></a>
### US24 — Consultar o changelog

**Como** jogador, **quero** ver as alterações recentes ao site, **para** conhecer as novidades e correções.

Prioridade: Could · Estimativa: 1 SP · Automatizável: ✅

**Critérios de aceitação**
1. **Dado** que abro o menu, **quando** escolho "Changelog", **então** abre `https://papergames.io/en/changelog`, com entradas identificadas por número de versão e data.

---

## Fontes consultadas (27/11/2026)

- [Battleship Online](https://papergames.io/en/battleship)
- [Página inicial](https://papergames.io/en/)
- [RANKA](https://papergames.io/en/blog/ranka)
- [Create tournament](https://papergames.io/en/t/create-tournament)
- [My tournaments](https://papergames.io/en/t/my-tournaments)
- [Shop](https://papergames.io/en/shop)
- [Changelog](https://papergames.io/en/changelog)
- [Game guides](https://papergames.io/docs/game-guides/)
