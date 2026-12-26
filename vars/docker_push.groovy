def call(String credentialId, String usernameVariable, String passwordVariable) {
    withCredentials([
        usernamePassword(
            credentialsId: credentialId,
            usernameVariable: usernameVariable,
            passwordVariable: passwordVariable
        )
    ]) {
        sh """
            echo "\$${passwordVariable}" | docker login -u "\$${usernameVariable}" --password-stdin
            docker tag node-app:latest "\$${usernameVariable}/node-app:latest"
            docker push "\$${usernameVariable}/node-app:latest"
        """
    }
}
