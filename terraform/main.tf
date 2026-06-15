terraform {
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 5.0"
    }
  }
}

provider "aws" {
  region = var.aws_region
}

data "aws_vpc" "default" {
  default = true
}

data "aws_subnets" "default" {
  filter {
    name   = "vpc-id"
    values = [data.aws_vpc.default.id]
  }
}

resource "aws_security_group" "rds_sg" {
  name        = "franquicias-rds-sg"
  description = "Security group para RDS MySQL de franquicias"
  vpc_id      = data.aws_vpc.default.id

  ingress {
    from_port   = 3306
    to_port     = 3306
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }

  tags = {
    Name        = "franquicias-rds-sg"
    Environment = "dev"
    Project     = "franquicias"
  }
}

resource "aws_db_subnet_group" "franquicias" {
  name       = "franquicias-subnet-group"
  subnet_ids = data.aws_subnets.default.ids

  tags = {
    Name    = "franquicias-subnet-group"
    Project = "franquicias"
  }
}

resource "aws_db_instance" "franquicias_mysql" {
  identifier        = "franquicias-db"
  engine            = "mysql"
  engine_version    = "8.0"
  instance_class    = var.db_instance_class
  allocated_storage = 20

  db_name  = var.db_name
  username = var.db_username
  password = var.db_password

  db_subnet_group_name   = aws_db_subnet_group.franquicias.name
  vpc_security_group_ids = [aws_security_group.rds_sg.id]

  publicly_accessible        = true
  skip_final_snapshot        = true
  auto_minor_version_upgrade = true

  tags = {
    Name        = "franquicias-mysql"
    Environment = "dev"
    Project     = "franquicias"
  }
}