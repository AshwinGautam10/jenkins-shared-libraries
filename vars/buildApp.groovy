def call() {
    echo 'Building Docker Image'
    sh 'docker compose build'
}
