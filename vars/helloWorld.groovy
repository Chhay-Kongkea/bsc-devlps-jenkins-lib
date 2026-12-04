// function name = helloWorld()
// filename: helloWorld.groovy
import utils.message.Constant; 
def call(){
    sh """

    echo "Telegram Message is : ${Constant.TELEGRAM_MESSAGE}"
    echo "Email MEssage is : ${Constant.EMAIL_MESSAGE}" 
    whoami
    curl ifconfig.me
    echo "Welcome to Jenkins Shared Library "
    """
}

