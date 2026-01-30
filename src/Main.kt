//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    //val test: Any =  1

    val invalidEmails: Array<String> = arrayOf("@mmmm", "плохоймэил")

    val test2 = invalidEmails[1]

    var SystemErrorMessage = "Неверный формат email"

    val EnteredEmail = test2

    val EmailLength = test2.length

    println("$EnteredEmail Email was entered")
    println("$SystemErrorMessage")
    println("EmailLength $EmailLength")
    println("ErrorContainsWord 'формат'? ${SystemErrorMessage.contains(other = "формат")}")





    //println("$errorMessage  $test2")

    var correctUsername = "testuser"
    val correctPassword = "secret123"

    //println(correctPassword)

    val  expectWelcomeMessage = "Hi, $correctUsername!"
    var actualWelcomeMessage = "Hi, $correctUsername"

    println("Expected: $expectWelcomeMessage")
    println("Actual: $actualWelcomeMessage")

    val weakPassword: List<String> = listOf("123", "password", "qwerty", "admin")
    val currentPassword = weakPassword[1]

    val systemErrorMessage = "Pass is to easy"


    println("PasswordToCheck: '$currentPassword'")
    println("Length: ${currentPassword.length} letters")


}