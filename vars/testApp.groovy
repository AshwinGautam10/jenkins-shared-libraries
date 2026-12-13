def call() {
    echo 'Testing Docker Image'
    sh 'docker image inspect amazon-clone'
}
