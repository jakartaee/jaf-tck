pipeline {
  agent any

  parameters {
    choice(name: 'JDK', choices: ['JDK11', 'JDK17', 'JDK21'],
           description: 'Java version used to build and run the Activation TCK')
  }

  tools {
    maven 'apache-maven-3.9.16'
    jdk "temurin-jdk${(params.JDK ?: 'JDK11').substring(3)}-latest"
  }

  options {
    buildDiscarder(logRotator(numToKeepStr: '5'))
  }

  stages {
    stage('Build TCK') {
      steps {
        sh '''
          mvn --version
          mvn -B -ntp -Dmaven.repo.local="$WORKSPACE/.m2-repository" -f tck/pom.xml clean install
        '''
        archiveArtifacts artifacts: 'tck/*/target/*.jar'
      }
    }

    stage('Run TCK') {
      steps {
        sh 'mvn -B -ntp -Dmaven.repo.local="$WORKSPACE/.m2-repository" -f tck-run/pom.xml clean verify'
      }
      post {
        always {
          junit testResults: 'tck-run/*/target/surefire-reports/TEST-*.xml'
        }
      }
    }
  }
}
