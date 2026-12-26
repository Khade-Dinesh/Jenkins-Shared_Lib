def call(String credId, String goldencat-bank, String latest){
    withCredentials([usernamePassword(
        credentialsId:credId,
        usernameVariable:"dockerHubUser",
        passwordVariable:"dockerHubPass"
    )]){
        sh 'echo $dockerHubPass | docker login -u $dockerHubUser --password-stdin'
        sh "docker image tag ${imageName}:${imageTag} ${env.dockerHubUser}/${imageName}:${imageTag}"
        sh "docker push ${env.dockerHubUser}/${imageName}:${imageTag}"
    }
}
