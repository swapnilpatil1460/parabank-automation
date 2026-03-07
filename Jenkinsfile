pipeline {
    agent any
    
    tools {
        maven 'Maven-3.9.0'  // Assumes Maven tool named this in Jenkins
        jdk 'JDK-11'         // Or your Java version
    }
    
    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/swapnilpatil1460/parabank-automation.git'
            }
        }
        
        stage('Clean & Compile') {
            steps {
                bat 'mvn clean compile'  // Use 'sh' for Linux agents
            }
        }
        
        stage('Run Tests') {
            steps {
                bat 'mvn test -Dsuite=src/test/resources/testng.xml'  // Runs full TestNG suite; add -Dheadless=true if needed
            }
        }
        
        stage('Generate & Archive Reports') {
            steps {
                // Archive JUnit/TestNG XML results
                junit 'target/surefire-reports/*.xml'
                
                // Publish ExtentReports HTML
                publishHTML([
                    allowMissing: false,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'target/surefire-reports',  // Or 'reports/' if custom
                    reportFiles: 'extent-report.html',
                    reportName: 'ExtentReports - Parabank Automation'
                ])
            }
        }
    }
    
    post {
        always {
            archiveArtifacts artifacts: 'target/surefire-reports/**, reports/**', allowEmptyArchive: true
        }
        success {
            echo 'Parabank Pipeline Succeeded! Check ExtentReports for details.'
        }
        failure {
            echo 'Pipeline Failed - Review test logs.'
            emailext subject: "Build Failed: ${env.JOB_NAME}", body: "Check console output.", to: 'swapnilpatil1460@gmail.com'
        }
    }
}
