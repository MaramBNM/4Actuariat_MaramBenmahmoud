pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
        disableConcurrentBuilds()
    }

    triggers {
        pollSCM('H/5 * * * *')
    }

    tools {
        jdk 'JAVA_17'
        maven 'MAVEN_HOME'
    }

    environment {
        BACKEND_IMAGE  = 'marambnm/benmahmoudmaram_4actuariat_gestionprojets-backend'
        FRONTEND_IMAGE = 'marambnm/benmahmoudmaram_4actuariat_gestionprojets-frontend'
        NOTIFY_EMAIL   = 'maram.benmahmoud@esprit.tn'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build and Test Backend') {
            steps {
                dir('backend') {
                    sh 'mvn -version'
                    sh 'mvn clean verify'
                }
            }
        }

        stage('Archive JaCoCo Report') {
            steps {
                archiveArtifacts artifacts: 'backend/target/site/jacoco/**',
                                 fingerprint: true
            }
        }

        stage('SonarQube Analysis') {
            steps {
                dir('backend') {
                    script {
                        def scannerHome = tool 'SonarScanner'

                        withSonarQubeEnv('SonarQube') {
                            sh """
                                "${scannerHome}/bin/sonar-scanner" \
                                -Dsonar.projectKey=DevOps-AppGestionDesProjets \
                                -Dsonar.projectName=DevOps-AppGestionDesProjets \
                                -Dsonar.sources=src/main/java \
                                -Dsonar.tests=src/test/java \
                                -Dsonar.java.binaries=target/classes \
                                -Dsonar.java.test.binaries=target/test-classes \
                                -Dsonar.junit.reportPaths=target/surefire-reports \
                                -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                            """
                        }
                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Docker Verification') {
            steps {
                sh 'docker --version'
                sh 'docker info'
            }
        }

        stage('Build Docker Images') {
            steps {
                sh '''
                    docker build -t ${BACKEND_IMAGE}:${BUILD_NUMBER} ./backend
                    docker build -t ${FRONTEND_IMAGE}:${BUILD_NUMBER} ./frontend
                '''
            }
        }

        stage('Push Docker Hub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    retry(3) {
                        sh '''
                            set +x
                            echo "$DOCKER_PASS" | docker login --username "$DOCKER_USER" --password-stdin
                            docker push ${BACKEND_IMAGE}:${BUILD_NUMBER}
                            docker push ${FRONTEND_IMAGE}:${BUILD_NUMBER}
                            docker logout
                        '''
                    }
                }
            }
        }

        stage('Deploy to Kubernetes') {
            steps {
                sh '''
                    kubectl apply -f k8s/mysql.yaml
                    kubectl rollout status deployment/mysql -n devops --timeout=300s

                    sed "s|image: .*|image: ${BACKEND_IMAGE}:${BUILD_NUMBER}|" k8s/backend.yaml | kubectl apply -f -
                    sed "s|image: .*|image: ${FRONTEND_IMAGE}:${BUILD_NUMBER}|" k8s/frontend.yaml | kubectl apply -f -

                    if ! kubectl rollout status deployment/backend -n devops --timeout=600s ||
                       ! kubectl rollout status deployment/frontend -n devops --timeout=300s
                    then
                        echo "Echec du deploiement : retour a la version precedente"
                        kubectl rollout undo deployment/backend -n devops
                        kubectl rollout undo deployment/frontend -n devops
                        exit 1
                    fi

                    kubectl apply -f k8s/monitoring.yaml
                    kubectl rollout status deployment/monitoring -n devops --timeout=600s
                    kubectl get pods,svc -n devops
                '''
            }
        }
    }

    post {
        success {
            mail to: "${NOTIFY_EMAIL}",
                 subject: "SUCCES - ${env.JOB_NAME} build ${env.BUILD_NUMBER}",
                 body: "Le build a reussi et l'application est deployee.\n\nDetails : ${env.BUILD_URL}"
        }
        failure {
            mail to: "${NOTIFY_EMAIL}",
                 subject: "ECHEC - ${env.JOB_NAME} build ${env.BUILD_NUMBER}",
                 body: "Le build a echoue. Consultez la console pour trouver l'erreur.\n\nConsole : ${env.BUILD_URL}console"
        }
    }
}