variable "aws_region" {
  type    = string
  default = "ap-south-1"
}
variable "aws_profile" {
  type    = string
  default = "ecommerce-new"
}
variable "project_name" {
  type    = string
  default = "ecommerce"
}
variable "ec2_instance_type" {
  type    = string
  default = "t3.micro"
}
variable "ec2_root_volume_gb" {
  type    = number
  default = 12
}
variable "rds_instance_class" {
  type    = string
  default = "db.t3.micro"
}
variable "rds_allocated_storage_gb" {
  type    = number
  default = 20
}
variable "rds_database_name" {
  type    = string
  default = "catalogdb"
}
variable "rds_master_username" {
  type    = string
  default = "ecommerceadmin"
}
variable "rds_master_password" {
  type      = string
  sensitive = true
}
variable "ssh_cidr_blocks" {
  description = "Leave empty; use SSM instead of SSH."
  type        = list(string)
  default     = []
}
variable "ecr_repositories" {
  description = "Existing ECR repositories"
  type        = set(string)

  default = [
    "catalog-service",
    "cart-service",
    "order-service",
    "payment-service",
    "nginx"
  ]
}
