# Cost-conscious E-commerce AWS Terraform starter

Uses the account's default VPC to avoid NAT gateways and VPC endpoints.
Creates one EC2 instance and one private, single-AZ MySQL RDS instance.

## IMPORTANT COST WARNING
This does NOT guarantee a zero bill. EC2, RDS, EBS storage, and the EC2 public IPv4 address can incur charges.
Promotional credits may offset eligible charges; confirm eligibility and remaining balance in AWS Billing.
`t3.micro` / `db.t3.micro` are minimal sizes; Kafka plus four Spring services may not fit on a t3.micro.

No NAT Gateway, load balancer, Elastic IP, VPC endpoints, Multi-AZ, Performance Insights, or paid monitoring is created.
RDS is private. SSH is closed by default; use SSM Session Manager.
RDS has one day of backups. `skip_final_snapshot = true` means deleting RDS deletes its data.

## Setup
1. Back up the existing `infrastructure/terraform` directory and state before copying these files.
2. Create `terraform.tfvars` from `terraform.tfvars.example`; set a strong unique password.
3. Never commit `terraform.tfvars` or state files.
4. Run:

```bash
terraform fmt -recursive
terraform init
terraform validate
terraform plan
```

Do NOT apply until reviewing the plan. Confirm it does not replace/destroy the five existing ECR repositories.

Only `catalogdb` is created automatically. Create the remaining service databases later after confirming exact names.
