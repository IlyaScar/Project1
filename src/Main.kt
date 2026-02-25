//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    val invalidEmails: Array<String> = arrayOf("@mmmm", "плохоймэил","тесттттт@mail.ru")
    val test2 = invalidEmails[1]

    /**Именование val и var принято строго с маленькой буквы*/
    //поправил
    var systemErrorMessage = "Неверный формат email"
    val enteredEmail = test2
    val emailLength = test2.length

    println("$enteredEmail Email was entered")
    println("$systemErrorMessage")
    println("EmailLength : $emailLength")
    println("ErrorContainsWord 'формат' : ${systemErrorMessage.contains(other = "формат")}")

}
