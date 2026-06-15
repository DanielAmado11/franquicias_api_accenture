output "rds_endpoint" {
  description = "Endpoint de conexión a la base de datos"
  value       = aws_db_instance.franquicias_mysql.endpoint
}

output "rds_port" {
  description = "Puerto de la base de datos"
  value       = aws_db_instance.franquicias_mysql.port
}

output "r2dbc_url" {
  description = "URL de conexión R2DBC para Spring Boot"
  value       = "r2dbc:mysql://${aws_db_instance.franquicias_mysql.endpoint}/${var.db_name}"
}