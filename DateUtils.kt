import saman.zamani.persiandate.PersianDate
import saman.zamani.persiandate.PersianDateFormat
import java.util.Date

// تبدیل میلی‌ثانیه به متن تاریخ شمسی (مثلاً: ۱۱ دی ۱۴۰۳)
fun Long.toShamsiDateString(): String {
    val pDate = PersianDate(this)
    val formatter = PersianDateFormat("Y/m/d")
    return formatter.format(pDate)
}

// اگر نام ماه را با فرمت فارسی بخواهید (مثلاً: پنج‌شنبه، ۱۲ مهر)
fun Long.toDetailedShamsiString(): String {
    val pDate = PersianDate(this)
    val formatter = PersianDateFormat("l، j F")
    return formatter.format(pDate)
}
