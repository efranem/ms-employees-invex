# MS Emplooyes INVEX

---
Aplicacion de gestion (simulacion) de empleados (CRUD) de la compañia INVEX 

## Coleccion postman
Se puede consultar la [coleccion de postman](Invex-employees.postman_collection.json) adjunta en el mismo proyecto

![img.png](src/main/resources/imgs/img-4.png)

![img_1.png](src/main/resources/imgs/img_5.png)

## Swager
http://localhost:8081/invex/swagger-ui/index.html#/

![img_2.png](src/main/resources/imgs/img_6.png)

## Estructura
Este projecto esta creado con arquitectutra `Hexagonal`, spring-boot 2.8.17 y otras dependencias que pueden verse en el `pom.xml`

![img.png](src/main/resources/imgs/img.png)

### Adicionales

### .git-hooks 
- Contiene los hooks necesarios para evaluar el correcto mensage del commit, basado en las buenas practicas de los [convetional commits](https://www.conventionalcommits.org/en/v1.0.0/)  
- Ejecuta los test `pre-commit` para garantizar que estos funcionen, en caso de alguno falla, el commit no se efectuara

![img.png](src/main/resources/imgs/img-2.png)

### .github
contiene un pipeline de CI-CD que apunta a la rama main, al detectar el push sobre esta ejecuta un CI-CD completo, 
este se ejecuta en 2 etapas

NOTA: en un ambiente  
1. Compilacion. 
   - Crea la imagen basado en el Dockerfile del proyecto, omite los test para ahorrar tiempo y en base a que se evauan en los pre-commits, pero pueden reacivarse en caso de ser requerido
   - tagea la imagen creada en el repositorio
   
2. Intalacion
   - Instala la aplicacion en un servidor remoto, por medio de ssh, levantando la imagen a travez de un docker-compose que debe estar alojado en ese servidor
   - Inyecta variables requeridas a la imagen apra su funcionamiendo, como usuarios, contraseñas, etc, estos tomandolos de los secrets de github, pero puede usarse otra estrategia dependiendo del plan CD 
   

![img_1.png](src/main/resources/imgs/img_1.png)


## Como correrlo en local

se puede usar el IDE de `Intellij IDEA` o en su defectro correrlo con imagenes docker apoyandose del [docker-compose.yml](docker-compose.yml) con el comando `docker compose up`
```shell
docker compose up
```
- Esto levantara la base de datos mysql y la aplicacion, lista para testearse

Nota: Para correrlo en local, asegurarse de ejecutar `mvn install` para segurarse de que los hooks de git se instalen 



## Pruebas
Se crearon un par de pruebas a manera ilustrativa para mostrar el correcto funcionamiento de estos, asi como el reporte de `jacoco`.


![img_3.png](src/main/resources/imgs/img_7.png)

Nota: No se abarco mucho (por tiempo) el tema de cumplir con la cobertura, pero la idea general esta demostrada

## Notas Adicionales
- Notese que el pipeline del github falla en el CD, esto debido a que no esta configurado un servidor destino para esta demo, en caso de requerirse se puede realizar
- Los endpoins estan protegidos por una `autenticacion basica` de spring security, el usuario esta en memorio por temas de la demo, pero puede ser ajustada a una estrategia ams robusta
  - Los datos del login los endpoints son: 
    - user: `admin`, pass: `1234` para un usuario ADMIN que puede consumir todos los servicios
    - user: `user`, pass: `1234` para un usuario USER que solo puede consumir los metodos `GET`
  - La coleccion de postamn ya esta configuirada para la autenticacion

