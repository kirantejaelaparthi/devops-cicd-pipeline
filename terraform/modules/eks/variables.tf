variable "project_name"    { type = string }
variable "cluster_version" { type = string }
variable "vpc_id"          { type = string }
variable "subnet_ids"      { type = list(string) }
variable "node_group_config" {
  type = object({
    instance_type = string
    desired_size  = number
    min_size      = number
    max_size      = number
    disk_size_gb  = number
  })
}
