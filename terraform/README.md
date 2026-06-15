# Terraform — Infraestructura Franquicias API

Provisiona una instancia RDS MySQL en AWS usando Infrastructure as Code.

## Requisitos

- Terraform >= 1.0
- AWS CLI configurado (`aws configure`)
- Cuenta AWS activa

## Uso

```bash
cd terraform

# 1. Inicializar — descarga el provider de AWS
terraform init

# 2. Previsualizar qué va a crear sin crear nada
terraform plan

# 3. Crear la infraestructura
terraform apply

# Al terminar muestra el endpoint para conectarte a la DB
# Ejemplo de output:
# rds_endpoint = "franquicias-db.xxxxx.us-east-1.rds.amazonaws.com:3306"
# r2dbc_url    = "r2dbc:mysql://franquicias-db.xxxxx.us-east-1.rds.amazonaws.com:3306/franquicias_db"

# 4. Destruir la infraestructura cuando no se necesite (evita costos)
terraform destroy
```

## Recursos que crea

- **Security Group**: permite tráfico entrante al puerto 3306
- **DB Subnet Group**: subredes para la instancia RDS
- **RDS MySQL 8.0**: instancia db.t3.micro (capa gratuita de AWS el primer año)

## Conectar la app al RDS creado

Una vez ejecutado `terraform apply`, usar el `r2dbc_url` del output
en el `docker-compose.yml` o en `application.properties`:

```properties
spring.r2dbc.url=<valor del output r2dbc_url>
spring.r2dbc.username=admin
spring.r2dbc.password=Admin1234!
```
