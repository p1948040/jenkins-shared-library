def call(Map messageString = [:]) {
  sh "echo ${messageString.word1} ${messageString.word2} ${messageString.word3}"
}
