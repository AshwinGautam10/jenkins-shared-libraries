def call(String url, String branch) {
  echo 'Pulling code from GitHub'
  git url: "https://github.com/AshwinGautam10/Amazon-Homepage-Clone.git", branch: "main"
}
