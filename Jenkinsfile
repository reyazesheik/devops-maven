
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code'
            }
        }

        stage('Build and Test') {
            steps {
                sh 'mvn clean test package'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t devops-demo:v3 .'
            }
        }

        stage('Deploy') {
            steps {
                sh 'docker stop devops-app-v3 || true'
                sh 'docker rm devops-app-v3 || true'
                sh 'docker run -d --name devops-app-v3 -p 8081:8080 devops-demo:v3'
            }
        }
    }

    post {
        success {
            echo 'CI/CD Pipeline completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Check console output.'
        }
    }
}
