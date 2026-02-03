//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    //val test: Any =  1

    val invalidEmails: Array<String> = arrayOf("@mmmm", "плохоймэил","тесттттт@mail.ru")

    val test2 = invalidEmails[1]

    /**Именование val и var принято строго с маленькой буквы*/
    var SystemErrorMessage = "Неверный формат email"

    val EnteredEmail = test2

    val EmailLength = test2.length

    println("$EnteredEmail Email was entered")
    println("$SystemErrorMessage")
    println("EmailLength : $EmailLength")
    println("ErrorContainsWord 'формат' : ${SystemErrorMessage.contains(other = "формат")}")




}
