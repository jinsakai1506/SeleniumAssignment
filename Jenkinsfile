
pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    stages {

        stage('Clean') {
            steps {
                bat 'mvn clean'
            }
        }

        stage('Compile') {
            steps {
                bat 'mvn test-compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test -Dheadless=true'
            }
        }

        stage('Package') {
            steps {
                bat 'mvn package -DskipTests'
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/TEST-*.xml'
        }

        success {
            echo 'All tests passed successfully!'
        }

        failure {
            echo 'Build failed!'
        }
    }
}
