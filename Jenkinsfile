pipeline {

    agent any

    tools {
        jdk 'JDK8'
        maven 'Maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out code from GitHub'
                checkout scm
            }
        }

        stage('Check Java Version') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
            }
        }

        stage('Build') {
            steps {
                echo 'Building Customer Service'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running unit tests'
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Creating executable JAR'
                bat 'mvn clean package'
            }
        }
    }

    post {

        success {
            echo 'Customer Service build successful!'
        }

        failure {
            echo 'Customer Service build failed!'
        }
    }
}
