# Catálogo de Livros para aula de Hexagonal

# Use IntelliJ ou algum IDE com terminal ou diretamente no terminal

## Exemplos de comandos
- Cadastrar (POST /livros):
```
POST /livros titulo=Duna &autor=Frank Hebert&ano=1965
```
- Listar (GET /livros):
```
GET /livros
```
- Buscar por ID (GET /livros/{id}):
```
GET /livros/1
```
- Sair:
```
sair
```

## Configuração
Arquivo `src/main/resources/application.properties`:
```