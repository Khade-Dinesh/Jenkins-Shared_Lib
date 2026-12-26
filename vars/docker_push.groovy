def call(String credentialId, String usernameVariable, String passwordVariable){
  withCredentials([
        usernamePassword(
            credentialsId: credentialId,
            usernameVariable: usernameVariable,
            passwordVariable: passwordVariable
        )
    ]){
    
  sh """ 
    echo ${passwordVariable} | docker login -u ${usernameVariable} --password-stdin"
    sh "docker image tag node-app:latest ${usernameVariable}/node-app:latest"
    sh "docker push ${udernameVariable}/node-app:latest"
  """
  }

}
