def call(String url, String branch) {
  echo 'Pulling code from GitHub'
  git url: "${url}", branch: "${branch}"
}
