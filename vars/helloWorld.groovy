// function name = helloWorld()
// filename: helloWorld.groovy
def call(){
    sh """
    whoami
    curl ifconfig.me
    echo "Welcome to Jenkins Shared Library "
    """
}

