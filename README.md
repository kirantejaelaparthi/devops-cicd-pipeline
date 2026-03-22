# CI/CD Pipeline with Terraform, Kubernetes & AWS

> **DevOps Portfolio Project** — Built by Elaparthi Kiran Teja  
> Demonstrates end-to-end DevOps skills: CI/CD · IaC · Containers · Kubernetes · Monitoring

---

## 🏗️ Architecture Overview

```
Developer Push → GitHub → Jenkins CI/CD Pipeline
                              ↓
                    Maven Build & Test
                              ↓
                    SonarQube Code Scan
                              ↓
                    Docker Build & Push (ECR)
                              ↓
                    Trivy Security Scan
                              ↓
                    Ansible Deploy Config
                              ↓
                 AWS EKS (Kubernetes Cluster)
                    ↙              ↘
              App Pods         Prometheus + Grafana
              (Auto-scaled)       (Monitoring)
```

---

## 🛠️ Tech Stack

| Category | Tools |
|---|---|
| Cloud | AWS (EKS, EC2, ECR, S3, VPC, IAM) |
| CI/CD | Jenkins, Maven |
| IaC | Terraform |
| Containers | Docker, Kubernetes |
| Config Mgmt | Ansible |
| Monitoring | Prometheus, Grafana |
| Security | SonarQube, Trivy |
| Language | Java (Spring Boot) |
| Database | MySQL (AWS RDS) |

---

## 📁 Project Structure

```
devops-project/
├── app/                        # Java Spring Boot application
│   ├── src/main/java/...
│   ├── pom.xml
│   └── Dockerfile
├── terraform/                  # AWS Infrastructure as Code
│   ├── main.tf
│   ├── variables.tf
│   └── outputs.tf
├── kubernetes/                 # K8s manifests
│   ├── deployment.yaml
│   ├── service.yaml
│   ├── ingress.yaml
│   └── hpa.yaml
├── ansible/                    # Configuration management
│   ├── playbook.yml
│   └── inventory/hosts.ini
├── jenkins/                    # CI/CD pipeline
│   └── Jenkinsfile
└── monitoring/                 # Observability
    └── prometheus-config.yaml
```

---

## 🚀 Quick Start

### Prerequisites
- AWS CLI configured
- Terraform >= 1.6 installed
- kubectl installed
- Ansible >= 2.15 installed
- Docker 24.x, Java 17, Maven 3.9

### 1. Provision Infrastructure
```bash
cd terraform/
terraform init && terraform plan && terraform apply
```

### 2. Connect kubectl to EKS
```bash
aws eks update-kubeconfig --name devops-cluster --region ap-south-1
kubectl get nodes
```

### 3. Configure servers with Ansible
```bash
cd ansible/
ansible-playbook -i inventory/hosts.ini playbook.yml
```

### 4. Deploy to Kubernetes
```bash
cd kubernetes/
kubectl apply -f .
kubectl get pods -w
```

### 5. Access the application
```bash
kubectl get svc devops-app-service
# Use the EXTERNAL-IP to access the app
```

---

## 📊 CI/CD Pipeline (Jenkins)

| Stage | Action |
|---|---|
| Checkout | Pull from GitHub |
| Build | `mvn clean package` |
| Test | `mvn test` |
| Code Quality | SonarQube scan |
| Docker Build | Build & tag image |
| Security Scan | Trivy image scan |
| Push | Push to AWS ECR |
| Deploy | kubectl rolling update |

---

## 📈 Monitoring

- **Prometheus** scrapes metrics via `/actuator/prometheus`
- **Grafana** dashboards for JVM, request rate, pod health
- Alerts for CPU > 80%, memory > 75%, pod restarts

---

## 🔐 Security

- Trivy image scanning before every push
- SonarQube code quality gates
- OWASP dependency check in Maven
- AWS IAM least-privilege roles
- Kubernetes RBAC configured

---

## 📬 Contact

**Elaparthi Kiran Teja** | kirantejaelaparthi55@gmail.com  
🔗 [LinkedIn](https://www.linkedin.com/in/kiran-teja-a1785b27b)
