pipeline {
  agent any
  stages {
    stage('Checkout') {
      steps { checkout scm }
    }
    stage('Build Backend') {
      steps {
        dir('backend') {
          sh 'mvn -B -DskipTests package'
        }
      }
    }
    stage('Build Frontend') {
      steps {
        dir('frontend') {
          sh 'npm install'
          sh 'npm run build'
        }
      }
    }
    stage('Docker Build') {
      steps {
        sh 'docker compose -f docker-compose.yml build'
      }
    }
    stage('Push/Deploy') {
      steps {
        echo 'Push images to registry or deploy to AWS (setup credentials first)'
      }
    }
  }
}
