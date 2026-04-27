output "repository_url" {
  value = aws_ecr_repository.app.repository_url
}

output "service_url" {
  value = aws_apprunner_service.app.service_url
}

output "database_endpoint" {
  value = aws_db_instance.postgres.address
}
