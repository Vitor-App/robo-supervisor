# supervisorio-senai

projeto de monitoramento de celula robotica feito em java pra materia de automacao no senai

## como rodar

precisa ter o java instalado

windows:
compilar_e_rodar.bat

abre no navegador: http://localhost:8080

## cenarios de teste

o sistema comeca parado. clica num dos botoes em cima pra rodar com dados ficticios:

- producao normal: robo separando pecas no ritmo normal
- alta demanda: mais pecas por segundo e ciclo mais rapido
- falhas na celula: pecas rejeitadas, camera e comunicacao falhando e as vezes para sozinho por obstrucao

o botao de parada de emergencia funciona em qualquer cenario. depois e so clicar em liberar sistema que volta a rodar
