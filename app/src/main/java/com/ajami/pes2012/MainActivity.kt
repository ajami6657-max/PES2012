package com.ajami.pes2012

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private external fun nativeBuildInfo(): String

    companion object {
        init { System.loadLibrary("pes2012_native") }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 36, 24, 24)
            setBackgroundColor(Color.rgb(12, 35, 29))
        }

        val title = TextView(this).apply {
            text = "PES 2012 Native"
            textSize = 28f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "فصل ۲۰۲۶–۲۰۲۷"
            textSize = 17f
            setTextColor(Color.rgb(210, 235, 220))
            gravity = Gravity.CENTER
            setPadding(0, 10, 0, 28)
        }

        root.addView(title)
        root.addView(subtitle)

        addMenuButton(root, "لیگ برتر ایران", "لیگ برتر خلیج فارس\n۱۸ تیم | فصل ۲۰۲۶–۲۰۲۷")
        addMenuButton(root, "جام حذفی ایران", "جام حذفی ایران\nفهرست تیم‌ها پس از اعلام رسمی تکمیل می‌شود.")
        addMenuButton(root, "لیگ نخبگان آسیا", null) {
            showAfcElite()
        }
        addMenuButton(root, "لیگ‌های معتبر جهان ۲۰۲۷", null) {
            showWorldLeagues()
        }
        addMenuButton(root, "نقل‌وانتقالات ۲۰۲۷", null) {
            showTransfers()
        }
        addMenuButton(root, "ورزشگاه‌های مدرن ۲۰۲۷", null) {
            showStadiums()
        }
        addMenuButton(root, "لیگ قهرمانان آسیا ۲", "نماینده ثبت‌شده ایران: گل‌گهر سیرجان")

        val status = TextView(this).apply {
            text = nativeBuildInfo()
            textSize = 13f
            setTextColor(Color.rgb(180, 205, 190))
            gravity = Gravity.CENTER
            setPadding(0, 28, 0, 0)
        }
        root.addView(status)
        setContentView(root)
    }

    private fun addMenuButton(
        parent: LinearLayout,
        label: String,
        message: String?,
        action: (() -> Unit)? = null
    ) {
        val button = Button(this).apply {
            text = label
            textSize = 16f
            isAllCaps = false
            setOnClickListener {
                if (action != null) action()
                else AlertDialog.Builder(this@MainActivity)
                    .setTitle(label)
                    .setMessage(message ?: "")
                    .setPositiveButton("باشه", null)
                    .show()
            }
        }
        parent.addView(
            button,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = 8 }
        )
    }



    private fun showStadiums() {
        AlertDialog.Builder(this)
            .setTitle("ورزشگاه‌های فصل ۲۰۲۶–۲۰۲۷")
            .setMessage(
                "مدل‌های هدف نسل ۲۰۲۷:\\n" +
                "• ورزشگاه مدرن ایرانی با سکوهای چندطبقه\\n" +
                "• آزادی بازطراحی‌شده و امام رضا (پس از تأیید مرجع تصویری)\\n" +
                "• طرح الهام‌گرفته از برنابئو با سقف جمع‌شونده و نمایشگر ۳۶۰ درجه\\n" +
                "• ورزشگاه با نمای نورپردازی‌شونده\\n" +
                "• ورزشگاه کلاسیک انگلیسی مدرن\\n" +
                "• ورزشگاه نخبگان آسیا و ورزشگاه آینده خاورمیانه\\n\\n" +
                "ویژگی‌ها: چمن و خطوط دقیق، سکوهای سه‌بعدی، تماشاگران چندسطحی، تابلوهای LED، نورافکن و حالت روز/شب. کیفیت مدل‌ها با توجه به توان Mali در Galaxy A53 تنظیم می‌شود.\\n\\n" +
                "این فهرست مشخصات طراحی است؛ مدل سه‌بعدی نهایی هنوز باید ساخته و به بازی اضافه شود. نسخه‌های دقیق باشگاه‌ها فقط با مرجع و مجوز مناسب استفاده می‌شوند."
            )
            .setPositiveButton("باشه", null)
            .show()
    }


    private fun showPlayerFaces() {
        AlertDialog.Builder(this)
            .setTitle("چهره بازیکنان | فصل ۲۰۲۶–۲۰۲۷")
            .setMessage(
                "هدف کیفیت: چهره‌های سه‌بعدی واقع‌گرایانه و قابل‌شناسایی\\n\\n" +
                "• تناسبات چهره، رنگ پوست، مو و ریش مطابق مرجع مجاز\\n" +
                "• بافت پوست و جزئیات چهره با کیفیت تطبیقی\\n" +
                "• انیمیشن چشم، دهان و حالت‌های احساسی\\n" +
                "• سطح جزئیات چندگانه برای اجرای روان روی Mali\\n\\n" +
                "وضعیت: زیرساخت و مشخصات طراحی؛ مدل‌های واقعی هنوز وارد بازی نشده‌اند. برای شباهت دقیق، تصاویر و مدل‌های دارای مجوز لازم است."
            )
            .setPositiveButton("باشه", null)
            .show()
    }

    private fun showVarSystem() {
        AlertDialog.Builder(this)
            .setTitle("سیستم کمک‌داور ویدئویی VAR")
            .setMessage(
                "قابلیت‌های برنامه‌ریزی‌شده:\\n\\n" +
                "• بررسی گل و احتمال آفساید\\n" +
                "• بررسی پنالتی و خطای داخل محوطه\\n" +
                "• بررسی کارت قرمز مستقیم و اشتباه در هویت بازیکن\\n" +
                "• بازپخش صحنه آهسته از چند زاویه\\n" +
                "• نمایش تصمیم نهایی داور و اعلان داخل مسابقه\\n\\n" +
                "وضعیت: طراحی قابلیت؛ داوری مسابقه و بازپخش VAR هنوز پیاده‌سازی نشده است."
            )
            .setPositiveButton("باشه", null)
            .show()
    }

    private fun showCoaches() {
        AlertDialog.Builder(this)
            .setTitle("مربیان کنار زمین")
            .setMessage(
                "ویژگی‌های برنامه‌ریزی‌شده:\\n\\n" +
                "• مدل سه‌بعدی مربی در محدوده فنی\\n" +
                "• واکنش به گل، موقعیت خطرناک و تصمیم داور\\n" +
                "• انیمیشن صحبت، اشاره و دستور تاکتیکی\\n" +
                "• حضور مربی و کادر فنی روی نیمکت\\n" +
                "• چهره و لباس مطابق مرجع مجاز هر تیم\\n\\n" +
                "وضعیت: مشخصات طراحی؛ مدل‌ها و انیمیشن‌های مربیان هنوز ساخته نشده‌اند."
            )
            .setPositiveButton("باشه", null)
            .show()
    }

    private fun showTransfers() {
        AlertDialog.Builder(this)
            .setTitle("نقل‌وانتقالات فصل ۲۰۲۶–۲۰۲۷")
            .setMessage(
                "پنجره تابستانی ۲۰۲۶ و پنجره زمستانی ۲۰۲۷\\n\\n" +
                "• انتقال دائمی\\n" +
                "• انتقال قرضی و قرضی با بند خرید\\n" +
                "• بازیکنان آزاد و پیش‌قرارداد\\n" +
                "• مبلغ انتقال و مدت قرارداد\\n" +
                "• باشگاه مبدأ و مقصد\\n\\n" +
                "فقط انتقال‌های تأییدشده رسمی در فهرست قطعی ثبت می‌شوند. شایعات و انتقال‌های در انتظار ثبت جداگانه نمایش داده خواهند شد. تاریخ پنجره‌ها برای هر لیگ باید از مرجع رسمی همان کشور تأیید شود."
            )
            .setPositiveButton("باشه", null)
            .show()
    }

    private fun showWorldLeagues() {
        AlertDialog.Builder(this)
            .setTitle("لیگ‌های جهان | فصل ۲۰۲۶–۲۰۲۷")
            .setMessage(
                "اروپا:\n" +
                "• لیگ برتر انگلیس (Premier League)\n" +
                "• لالیگا اسپانیا (LaLiga)\n" +
                "• بوندس‌لیگا آلمان\n" +
                "• سری‌آ ایتالیا\n" +
                "• لیگ ۱ فرانسه\n" +
                "• اردیویسه هلند\n" +
                "• لیگ پرتغال\n" +
                "• سوپرلیگ ترکیه\n\n" +
                "آسیا و خاورمیانه:\n" +
                "• لیگ برتر ایران\n" +
                "• لیگ حرفه‌ای عربستان\n" +
                "• لیگ نخبگان آسیا و ACL Two\n" +
                "• J1 ژاپن و K League کره جنوبی\n\n" +
                "آمریکا:\n" +
                "• MLS آمریکا\n" +
                "• سری‌آ برزیل و لیگ برتر آرژانتین\n\n" +
                "توجه: این‌ها در کاتالوگ فصل ثبت شده‌اند؛ فهرست باشگاه‌ها و ترکیب بازیکنان ۲۰۲۶/۲۷ باید از منابع رسمی تأیید شود."
            )
            .setPositiveButton("باشه", null)
            .show()
    }

    private fun showAfcElite() {
        AlertDialog.Builder(this)
            .setTitle("لیگ نخبگان آسیا ۲۰۲۶–۲۰۲۷")
            .setMessage(
                "AFC Champions League Elite\n\n" +
                "نمایندگان ایران در مرحله لیگ:\n" +
                "• استقلال\n" +
                "• تراکتور\n\n" +
                "منطقه: غرب آسیا\n" +
                "فرمت: ۳۲ تیم (۱۶ تیم غرب و ۱۶ تیم شرق)\n\n" +
                "برنامه مسابقات و ترکیب بازیکنان پس از تأیید رسمی اضافه می‌شود."
            )
            .setPositiveButton("باشه", null)
            .show()
    }
}
