# Problema do Transporte – Método do Canto Noroeste

Aplicação desenvolvida em **Java** para resolver o **Problema do Transporte** utilizando o **Método do Canto Noroeste**, com execução passo a passo do algoritmo por meio de uma interface gráfica e aplicação dos conceitos de Programação Orientada a Objetos (POO).

---

## Objetivo

Desenvolver uma aplicação em Java capaz de resolver o Problema do Transporte utilizando o Método do Canto Noroeste, permitindo a visualização detalhada da execução do algoritmo e aplicando os princípios da Programação Orientada a Objetos.

---

## Funcionalidades

O sistema permite:

- Ler uma planilha contendo:
  - Matriz de custos;
  - Oferta;
  - Demanda;
- Exibir os dados em uma interface gráfica (JTable);
- Executar o algoritmo passo a passo;
- Avançar e retroceder entre as etapas da execução;
- Destacar visualmente as células utilizadas durante as alocações.

---

## Exemplo Numérico

Considere o seguinte problema com três fábricas e três distribuidores.

|      | D1 | D2 | D3 | Oferta |
|------|---:|---:|---:|-------:|
| **F1** | 2 | 3 | 1 | 20 |
| **F2** | 5 | 4 | 8 | 30 |
| **F3** | 5 | 6 | 8 | 25 |
| **Demanda** | 10 | 35 | 30 | |

---

## Método do Canto Noroeste

O algoritmo inicia na célula localizada no canto superior esquerdo da matriz (canto noroeste) e segue as seguintes etapas:

1. Alocar o menor valor entre a oferta e a demanda.
2. Atualizar os valores de oferta e demanda.
3. Avançar para a direita ou para baixo, conforme a atualização realizada.
4. Repetir o processo até que toda a oferta e demanda sejam atendidas.

---

## Execução Passo a Passo

### Passo 1 — (F1, D1)

- Alocação: **x11 = 10**
- Oferta F1 = 10
- Demanda D1 = 0
- Próximo movimento: direita

> min(20, 10) = 10

### Passo 2 — (F1, D2)

- Alocação: **x12 = 10**
- Oferta F1 = 0
- Demanda D2 = 25
- Próximo movimento: baixo

> min(10, 35) = 10

### Passo 3 — (F2, D2)

- Alocação: **x22 = 25**
- Oferta F2 = 5
- Demanda D2 = 0
- Próximo movimento: direita

> min(30, 25) = 25

### Passo 4 — (F2, D3)

- Alocação: **x23 = 5**
- Oferta F2 = 0
- Demanda D3 = 25
- Próximo movimento: baixo

> min(5, 30) = 5

### Passo 5 — (F3, D3)

- Alocação: **x33 = 25**

> min(25, 25) = 25

---

## Solução Final

|      | D1 | D2 | D3 |
|------|---:|---:|---:|
| **F1** | 10 | 10 | 0 |
| **F2** | 0 | 25 | 5 |
| **F3** | 0 | 0 | 25 |

---

## Função Objetivo

O custo total da solução é calculado por:

```text
Z = (10 × 2) + (10 × 3) + (25 × 4) + (5 × 8) + (25 × 8)

Z = 20 + 30 + 100 + 40 + 200

Z = 390
```

**Custo total da solução:** **390**

---

## Tecnologias Utilizadas

- Java
- Java Swing
- JTable
- Programação Orientada a Objetos (POO)

---

## Conclusão

O Método do Canto Noroeste fornece uma solução inicial viável para o Problema do Transporte. Embora não garanta a solução ótima, ele é amplamente utilizado como ponto de partida para métodos de otimização, como o Método MODI e o Stepping Stone.

Este projeto tem como objetivo demonstrar o funcionamento do algoritmo de forma didática, permitindo acompanhar cada etapa da execução por meio de uma interface gráfica interativa.
