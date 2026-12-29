

pipeline {
    agent any

    parameters {
        choice(
            name: 'SUITE',
            choices: ['testng.xml', 'testng-smoke.xml', 'testng-parallel.xml'],
            description: 'Select TestNG suite'
        )

        choice(
            name: 'BROWSER',
            choices: ['chrome', 'edge'],
            description: 'Select browser'
        )

        booleanParam(
            name: 'HEADLESS',
            defaultValue: true,
            description: 'Run browser in headless mode'
        )
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean test-compile'
            }
        }

        stage('Test') {
            steps {
                bat """
                    mvn test ^
                    -DsuiteXmlFile=${params.SUITE} ^
                    -Dbrowser=${params.BROWSER} ^
                    -Dheadless=${params.HEADLESS} ^
                    -Dallure.results.directory=target/allure-results
                """
            }
        }

        stage('Report') {
            steps {
                echo 'Allure results are ready for publishing.'
            }
        }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/TEST-*.xml',
                  allowEmptyResults: true

            allure([
                includeProperties: false,
                jdk: '',
                results: [[path: 'target/allure-results']]
            ])
        }
    }
}
