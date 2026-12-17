output "ec2_instance_id" { value = aws_instance.app.id }
output "ec2_public_ip" { value = aws_instance.app.public_ip }
output "rds_endpoint" { value = aws_db_instance.mysql.address }
output "rds_port" { value = aws_db_instance.mysql.port }
output "rds_database_name" { value = aws_db_instance.mysql.db_name }
output "github_actions_role_arn" {
  value = aws_iam_role.github_actions.arn
}