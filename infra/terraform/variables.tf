variable "aws_region" {
  type    = string
  default = "us-east-1"
}

variable "project_name" {
  type    = string
  default = "btg-funds"
}

variable "container_image" {
  type        = string
  description = "Image URI pushed to ECR"
}

variable "db_username" {
  type    = string
  default = "btg"
}

variable "db_password" {
  type      = string
  sensitive = true
}

variable "jwt_secret" {
  type      = string
  sensitive = true
}
