pipeline {
    agent any

    stages {

        stage('Stop Old Container') {
            steps {
                bat 'docker-compose down || exit 0'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker-compose build'
            }
        }

        stage('Run Container') {
            steps {
                bat 'docker-compose up -d'
            }
        }
    }
}
