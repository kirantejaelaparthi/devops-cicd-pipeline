variable "aws_region" {
  description = "AWS region to deploy resources"
  type        = string
  default     = "ap-south-1"
}

variable "project_name" {
  description = "Project name used as prefix for all resources"
  type        = string
  default     = "devops-kiran"
}

variable "node_instance_type" {
  description = "EC2 instance type for EKS worker nodes"
  type        = string
  default     = "t3.medium"
}

variable "db_username" {
  description = "RDS MySQL master username"
  type        = string
  sensitive   = true
}

variable "db_password" {
  description = "RDS MySQL master password"
  type        = string
  sensitive   = true
}
