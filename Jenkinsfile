pipeline {
  agent { label 'java-jdk21' }

  tools { jdk 'jdk21' }

  stages {
    stage('test') {  // прогон тестов
      steps {
        sh 'gradle clean test'
      }
    }
  }

  post {  // после прогона: отчёт и артефакты
    always {
      allure([
        includeProperties: false,
        jdk: '',
        results: [[path: 'build/allure-results']]
      ])
    }
  }
}
