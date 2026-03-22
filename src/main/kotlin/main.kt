import kotlin.rem

fun main() {
    agoToText(600 * 60 * 60)
}

fun agoToText(seconds: Int) {
    when (seconds) {
        in 0..60 -> println("был(а) только что")
        in 61..(60 * 60) -> {
            val minutes = seconds / 60
            val genetiveForm = getGenetiveFormMinutes(minutes)
            println("был(а) $minutes $genetiveForm назад")
        }
        in (60 * 60 + 1)..(24 * 60 * 60) -> {
            val hours = seconds / (60 * 60)
            val genetiveForm = getGenetiveFormHours(hours)
            println("был(а) $hours $genetiveForm назад")
        }
        in (24 * 60 * 60 + 1)..(2 * 24 * 60 * 60) -> println("был(а) вчера")
        in (2 * 24 * 60 * 60 + 1)..(3 * 24 * 60 * 60) -> println("был(а) позавчера")
        else -> println("был(а) давно")
    }
}

fun getGenetiveFormHours(hours: Int): String = when (hours) {
    1, 21 -> "час"
    2, 3, 4, 22, 23, 24 -> "часа"
    else -> "часов"
}

fun getGenetiveFormMinutes(minutes: Int): String = when {
    minutes in 11..14 -> "минут"
    minutes % 10 == 1 -> "минуту"
    minutes % 10 in 2..4 -> "минуты"
    else -> "минут"
}
