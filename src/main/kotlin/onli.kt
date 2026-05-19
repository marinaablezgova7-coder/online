import java.nio.charset.Charset

fun main () {
    System.setOut(java.io.PrintStream(System.out, true, "UTF-8"))
    println(agoToText(30))
    println(agoToText(120))
    println(agoToText(3600))
    println(agoToText(7200))
    println(agoToText(90000))
    println(agoToText(200000))
    println(agoToText(400000))
}

fun agoToText(sec: Int): String {
    return when {
        sec in 0..60 ->
            "был(а) только что"

        sec in 61..3600 ->
            "был(а) ${minutesAgo(sec / 60)} назад"

        sec in 3601..86400 ->
            "был(а) ${hoursAgo(sec / 3600)} назад"

        sec in 86401..172800 ->
            "был(а) вчера"

        sec in 172801..259200 ->
            "был(а) позавчера"

        else ->
            "был(а) давно"
    }
}
    fun minutesAgo(minutes: Int): String {

        return when {
            minutes % 10 == 1 && minutes % 100 != 11 ->
                "$minutes минуту"

            minutes % 10 in 2..4 &&
                    minutes % 100 !in 12..14 ->
                "$minutes минуты"

            else ->
                "$minutes минут"
        }
    }

    fun hoursAgo(hours: Int): String {

        return when {
            hours % 10 == 1 && hours % 100 != 11 ->
                "$hours час"

            hours % 10 in 2..4 &&
                    hours % 100 !in 12..14 ->
                "$hours часа"

            else ->
                "$hours часов"
        }
    }
