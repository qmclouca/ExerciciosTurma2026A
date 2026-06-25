Atue como um engenheiro de software java e programe em um aplicativo de console usando java 21 

Problema Real: Cálculo de Conta de Energia com Energia Solar

Contexto

Uma residência possui um sistema de energia solar.

Dados:

Consumo mensal (kWh)
Geração solar mensal (kWh)
Tarifa da energia (R$/kWh)
Taxa fixa (iluminação pública)

Regras:

O consumo líquido é:

consumo_liquido=consumo−geracao
Se o consumo líquido for negativo:
O valor a pagar será apenas a taxa fixa
Se for positivo:
paga-se o consumo líquido × tarifa + taxa fixa
Objetivo

Calcular o valor final da conta de energia.



COM BANDEIRAS, regras de negócio

Bandeira Verde
Condições favoráveis de produção de energia.
O valor da sua conta de energia terá a média que você está acostumado a pagar.

Bandeira Amarela
Condições de produção estão um pouco mais caras.
O valor da sua conta de energia terá um acréscimo de R$ 1,885 a cada 100 kWh consumidos. Fique atento ao seu consumo.

Vermelha - Patamar 01
Condições mais custosas de geração de energia.
O valor da sua conta de energia terá um acréscimo de R$ 4,463 a cada 100 kWh consumidos. Fique atento ao seu consumo.

Vermelha - Patamar 02
Condições menos favoráveis de geração de energia.
O valor da sua conta de energia terá um acréscimo de R$ 7,877 a cada 100 kWh consumidos. Fique atento ao seu consumo.
