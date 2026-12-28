# Laboratório de Segurança Web - Nginx como WAF 

Uso do Nginx integrado ao ModSecurity e ao OWASP CRS (Core Rule Set)

![Screenshot](src/main/resources/static/sec-conceito.excalidraw.png)

# Ambiente Conteinerizado

Uso do docker compose para criação de redes, foram criadas:

edge: entrada de requisições pelo WAF

backend: comunicação entre WAF e API

data: comunicação entre API e PostgreSQL, configurada como rede interna

O código fonte da API está em [Mini-Blog API](https://github.com/airtonbbarbosa/api-sec)

# Configuração do WAF
O Nginx padrão foi substituído pela imagem [owasp/modsecurity-crs](https://hub.docker.com/r/owasp/modsecurity-crs) que integra Nginx, ModSecurity e OWASP CRS.

Métodos HTTP permitidos: GET, HEAD, POST, PUT e DELETE.

![Screenshot](src/main/resources/static/modsec.png)

# Testes de Segurança

Uso de scripts básicos para validar regras de bloqueio

## Cross-Site Scripting (XSS)

payload: <script>alert(1)</script>

![Screenshot](src/main/resources/static/xss.png)

## SQL injection

payload: 1' OR '1'='1' --

![Screenshot](src/main/resources/static/sqli.png)

# Tráfego normal

Também foi testado o uso normal com o Insomnia para verificar se o WAF não bloqueava o funcionamento da API.

![Screenshot](src/main/resources/static/captura.png)

As respostas HTTP 401 e 403 são intencionais, são testes de autenticação e autorização.

# Tecnologias e Conceitos

 - Web Application Firewall (WAF)
 - ModSecurity
 - OWASP Core Rule Set
 - Detecção de XSS e SQL Injection
 - Comunicação HTTP/HTTPS
 - Auditoria e análise de logs

Links Úteis: 
https://coreruleset.org/docs/1-getting-started/1-3-using-containers/
https://hunting.owasp.org/payloads/xss/
https://portswigger.net/web-security/sql-injection