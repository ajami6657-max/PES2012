package com.ajami.pes2012

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ImageView
import android.graphics.BitmapFactory
import android.util.Base64
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private external fun nativeBuildInfo(): String

    companion object {
        private const val AFC_LOGO_BASE64 = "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"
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
        addMenuButton(root, "لیگ‌های معتبر جهان ۲۰۲۷", null) {
            showWorldLeagues()
        }
        addMenuButton(root, "نقل‌وانتقالات ۲۰۲۷", null) {
            showTransfers()
        }
        addMenuButton(root, "ورزشگاه‌های مدرن ۲۰۲۷", null) {
            showStadiums()
        }
        addMenuButton(root, "چهره بازیکنان واقعی", null) { showPlayerFaces() }
        addMenuButton(root, "سیستم VAR", null) { showVarSystem() }
        addMenuButton(root, "مربیان کنار زمین", null) { showCoaches() }
        addImageMenuItem(root, "AFC Champions League Elite") { showAfcElite() }
        addMenuButton(root, "مسابقه آزمایشی", null) { showMatchPrototype() }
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

    private fun addImageMenuItem(parent: LinearLayout, label: String, action: () -> Unit) {
        val bytes = Base64.decode(AFC_LOGO_BASE64, Base64.DEFAULT)
        val bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
        val image = ImageView(this).apply {
            setImageBitmap(bitmap)
            contentDescription = label
            scaleType = ImageView.ScaleType.FIT_CENTER
            setPadding(8, 8, 8, 8)
            setBackgroundColor(Color.WHITE)
            setOnClickListener { action() }
        }
        parent.addView(image, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 190
        ).apply { bottomMargin = 8 })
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



    private fun showGamePlan() {
        val formations = arrayOf("4-3-3", "4-4-2", "4-2-3-1", "4-1-2-3", "4-3-1-2", "3-5-2", "3-4-3", "4-5-1", "5-3-2", "4-2-2-2")
        val tactics = arrayOf("متعادل", "مالکیت توپ", "ضدحمله سریع", "بازی از جناحین", "پرس شدید", "دفاع فشرده")
        val positions = arrayOf("دروازه‌بان", "مدافع چپ", "مدافع میانی", "مدافع میانی", "مدافع راست", "هافبک دفاعی", "هافبک میانی", "هافبک میانی", "وینگر چپ", "مهاجم", "وینگر راست")
        val prefs = getSharedPreferences("game_plan_2027", MODE_PRIVATE)
        var formationIndex = formations.indexOf(prefs.getString("formation", "4-2-3-1")).coerceAtLeast(0)
        var tacticIndex = prefs.getInt("tactic", 0).coerceIn(tactics.indices)
        var captain = prefs.getString("captain", "انتخاب نشده") ?: "انتخاب نشده"
        var penalty = prefs.getString("penalty", "انتخاب نشده") ?: "انتخاب نشده"
        val summary = TextView(this).apply {
            setTextColor(Color.WHITE)
            textSize = 15f
            setPadding(12, 12, 12, 12)
            text = "فصل ۲۰۲۶/۲۷ • ترکیب اصلی: ۱۱ بازیکن\nآرایش: ${formations[formationIndex]}\nتاکتیک: ${tactics[tacticIndex]}"
        }
        val board = GamePlanBoardView(this)
        board.setFormation(formations[formationIndex])
        board.restorePositions(prefs.getString("positions", null))
        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 12, 20, 8)
            setBackgroundColor(Color.rgb(12, 35, 29))
            addView(summary)
            addView(board, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 360))
        }
        fun refresh() {
            summary.text = "فصل ۲۰۲۶/۲۷ • ترکیب اصلی: ۱۱ بازیکن\nآرایش: ${formations[formationIndex]}\nتاکتیک: ${tactics[tacticIndex]}\nکاپیتان: $captain • پنالتی‌زن: $penalty"
        }
        fun choiceButton(label: String, values: Array<String>, selected: () -> Int, changed: (Int) -> Unit) {
            val b = Button(this).apply {
                text = label
                isAllCaps = false
                setOnClickListener {
                    AlertDialog.Builder(this@MainActivity)
                        .setTitle(label)
                        .setSingleChoiceItems(values, selected()) { dialog, which ->
                            changed(which)
                            refresh()
                            dialog.dismiss()
                        }
                        .setNegativeButton("بازگشت", null)
                        .show()
                }
            }
            panel.addView(b)
        }
        choiceButton("انتخاب آرایش", formations, { formationIndex }, { formationIndex = it; board.setFormation(formations[it]) })
        choiceButton("تاکتیک تیم", tactics, { tacticIndex }, { tacticIndex = it })
        choiceButton("تعیین کاپیتان", arrayOf("بازیکن ۱ تا ۱۱"), { 0 }) { captain = "بازیکن منتخب (نیازمند فهرست واقعی)" }
        choiceButton("تعیین پنالتی‌زن", arrayOf("بازیکن ۱ تا ۱۱"), { 0 }) { penalty = "بازیکن منتخب (نیازمند فهرست واقعی)" }
        val rosterNote = TextView(this).apply {
            text = "\nفهرست بازیکنان و نیمکت ۲۰۲۷ پس از تأیید ترکیب رسمی باشگاه‌ها فعال می‌شود. در این نسخه هنوز بازیکن واقعی برای انتخاب بارگذاری نشده است."
            setTextColor(Color.rgb(210, 235, 220))
            textSize = 13f
        }
        panel.addView(rosterNote)
        val dialog = AlertDialog.Builder(this)
            .setTitle("Game Plan | فصل ۲۰۲۶/۲۷")
            .setView(panel)
            .setPositiveButton("ذخیره تنظیمات", null)
            .setNegativeButton("بستن", null)
            .create()
        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                prefs.edit()
                    .putString("formation", formations[formationIndex])
                    .putInt("tactic", tacticIndex)
                    .putString("captain", captain)
                    .putString("penalty", penalty)
                    .putString("positions", board.positionsString())
                    .apply()
                Toast.makeText(this, "ترکیب و تاکتیک ذخیره شد", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            }
        }
        dialog.show()
    }

    private fun showMatchPrototype() {
        val screen = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 16, 16, 16)
            setBackgroundColor(Color.rgb(12, 35, 29))
        }
        val pitch = MatchPitchView(this)
        screen.addView(pitch, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        ))
        val controls = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }
        val pass = Button(this).apply {
            text = "پاس"
            setOnClickListener { pitch.kick(0.055f) }
        }
        val shot = Button(this).apply {
            text = "شوت"
            setOnClickListener { pitch.kick(0.13f) }
        }
        val reset = Button(this).apply {
            text = "شروع مجدد"
            setOnClickListener { pitch.resetBall() }
        }
        controls.addView(pass, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
        controls.addView(shot, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
        controls.addView(reset, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
        screen.addView(controls)
        AlertDialog.Builder(this)
            .setTitle("نمونه اولیه مسابقه")
            .setView(screen)
            .setPositiveButton("بستن", null)
            .show()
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


/**
 * Lightweight 2D match-play prototype. This is not the final 3D renderer.
 * Tap the pitch to move the ball; use Pass and Shot to test ball movement.
 */

/** Draggable 11-player tactical formation board. */
private class GamePlanBoardView(context: android.content.Context) : android.view.View(context) {
    private val pitch = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply { color = Color.rgb(32,112,62) }
    private val lines = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply { color=Color.WHITE; style=android.graphics.Paint.Style.STROKE; strokeWidth=2.5f }
    private val marker = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply { color=Color.WHITE }
    private val number = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply { color=Color.BLACK; textAlign=android.graphics.Paint.Align.CENTER; textSize=23f; isFakeBoldText=true }
    private val points = Array(11) { FloatArray(2) }
    private var selected = -1
    private val radius get() = (width.coerceAtMost(height)*.045f).coerceAtLeast(18f)
    init { setFormation("4-2-3-1") }
    fun positionsString(): String = points.joinToString(";") { p -> p[0].toString() + "," + p[1].toString() }
    fun restorePositions(value: String?) {
        if (value.isNullOrBlank()) return
        val parsed = value.split(";")
        if (parsed.size != points.size) return
        parsed.forEachIndexed { index, pair ->
            val xy = pair.split(",")
            if (xy.size == 2) {
                val x = xy[0].toFloatOrNull(); val y = xy[1].toFloatOrNull()
                if (x != null && y != null) { points[index][0] = x.coerceIn(.06f,.94f); points[index][1] = y.coerceIn(.06f,.94f) }
            }
        }
        invalidate()
    }
    fun setFormation(value:String) {
        val p = when(value) {
            "4-3-3" -> arrayOf(floatArrayOf(.5f,.91f),floatArrayOf(.18f,.72f),floatArrayOf(.39f,.72f),floatArrayOf(.61f,.72f),floatArrayOf(.82f,.72f),floatArrayOf(.5f,.52f),floatArrayOf(.3f,.39f),floatArrayOf(.7f,.39f),floatArrayOf(.15f,.17f),floatArrayOf(.5f,.12f),floatArrayOf(.85f,.17f))
            "4-4-2" -> arrayOf(floatArrayOf(.5f,.91f),floatArrayOf(.18f,.72f),floatArrayOf(.39f,.72f),floatArrayOf(.61f,.72f),floatArrayOf(.82f,.72f),floatArrayOf(.15f,.48f),floatArrayOf(.39f,.48f),floatArrayOf(.61f,.48f),floatArrayOf(.85f,.48f),floatArrayOf(.35f,.16f),floatArrayOf(.65f,.16f))
            "3-5-2" -> arrayOf(floatArrayOf(.5f,.91f),floatArrayOf(.25f,.72f),floatArrayOf(.5f,.72f),floatArrayOf(.75f,.72f),floatArrayOf(.12f,.48f),floatArrayOf(.32f,.48f),floatArrayOf(.5f,.48f),floatArrayOf(.68f,.48f),floatArrayOf(.88f,.48f),floatArrayOf(.35f,.16f),floatArrayOf(.65f,.16f))
            else -> arrayOf(floatArrayOf(.5f,.91f),floatArrayOf(.18f,.72f),floatArrayOf(.39f,.72f),floatArrayOf(.61f,.72f),floatArrayOf(.82f,.72f),floatArrayOf(.38f,.51f),floatArrayOf(.62f,.51f),floatArrayOf(.2f,.3f),floatArrayOf(.5f,.3f),floatArrayOf(.8f,.3f),floatArrayOf(.5f,.12f))
        }
        for(i in points.indices){points[i][0]=p[i][0];points[i][1]=p[i][1]}
        invalidate()
    }
    override fun onDraw(canvas:android.graphics.Canvas){
        super.onDraw(canvas); val w=width.toFloat(); val h=height.toFloat()
        canvas.drawRoundRect(0f,0f,w,h,16f,16f,pitch)
        canvas.drawRect(w*.04f,h*.04f,w*.96f,h*.96f,lines)
        canvas.drawLine(w*.04f,h*.5f,w*.96f,h*.5f,lines); canvas.drawCircle(w*.5f,h*.5f,h*.1f,lines)
        canvas.drawRect(w*.28f,h*.04f,w*.72f,h*.2f,lines); canvas.drawRect(w*.28f,h*.8f,w*.72f,h*.96f,lines)
        for(i in points.indices){val x=points[i][0]*w;val y=points[i][1]*h;canvas.drawCircle(x,y,radius,marker);canvas.drawText((i+1).toString(),x,y+number.textSize*.34f,number)}
    }
    override fun onTouchEvent(event:android.view.MotionEvent):Boolean{
        val w=width.coerceAtLeast(1).toFloat();val h=height.coerceAtLeast(1).toFloat()
        when(event.action){
            android.view.MotionEvent.ACTION_DOWN->{selected=points.indices.minByOrNull{i->val dx=points[i][0]*w-event.x;val dy=points[i][1]*h-event.y;dx*dx+dy*dy}?:-1;return selected>=0}
            android.view.MotionEvent.ACTION_MOVE->if(selected>=0){points[selected][0]=(event.x/w).coerceIn(.06f,.94f);points[selected][1]=(event.y/h).coerceIn(.06f,.94f);invalidate();return true}
            android.view.MotionEvent.ACTION_UP,android.view.MotionEvent.ACTION_CANCEL->{val ok=selected>=0;selected=-1;return ok}
        };return true
    }
}

private class MatchPitchView(context: android.content.Context) : android.view.View(context) {
    private val grass = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(35, 115, 65)
    }
    private val line = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        style = android.graphics.Paint.Style.STROKE
        strokeWidth = 3f
    }
    private val home = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(245, 245, 245)
    }
    private val away = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(220, 55, 55)
    }
    private val ballPaint = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.YELLOW
    }
    private var ballX = 0.5f
    private var ballY = 0.5f
    private var targetX = 0.5f
    private var targetY = 0.5f

    fun kick(power: Float) {
        targetX = (ballX + power).coerceIn(0.04f, 0.96f)
        targetY = (ballY + (if (ballY < 0.5f) power * 0.35f else -power * 0.35f))
            .coerceIn(0.06f, 0.94f)
        invalidate()
    }

    fun resetBall() {
        ballX = 0.5f
        ballY = 0.5f
        targetX = ballX
        targetY = ballY
        invalidate()
    }

    override fun onDraw(canvas: android.graphics.Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        if (w <= 0f || h <= 0f) return
        canvas.drawRect(0f, 0f, w, h, grass)
        canvas.drawRect(w * 0.04f, h * 0.05f, w * 0.96f, h * 0.95f, line)
        canvas.drawLine(w * 0.5f, h * 0.05f, w * 0.5f, h * 0.95f, line)
        canvas.drawCircle(w * 0.5f, h * 0.5f, h * 0.12f, line)
        canvas.drawRect(w * 0.04f, h * 0.30f, w * 0.18f, h * 0.70f, line)
        canvas.drawRect(w * 0.82f, h * 0.30f, w * 0.96f, h * 0.70f, line)
        val homePlayers = arrayOf(
            floatArrayOf(.12f,.25f), floatArrayOf(.12f,.5f), floatArrayOf(.12f,.75f),
            floatArrayOf(.30f,.18f), floatArrayOf(.30f,.38f), floatArrayOf(.30f,.62f),
            floatArrayOf(.30f,.82f), floatArrayOf(.43f,.35f), floatArrayOf(.43f,.65f),
            floatArrayOf(.47f,.46f), floatArrayOf(.47f,.54f)
        )
        val awayPlayers = arrayOf(
            floatArrayOf(.88f,.25f), floatArrayOf(.88f,.5f), floatArrayOf(.88f,.75f),
            floatArrayOf(.70f,.18f), floatArrayOf(.70f,.38f), floatArrayOf(.70f,.62f),
            floatArrayOf(.70f,.82f), floatArrayOf(.57f,.35f), floatArrayOf(.57f,.65f),
            floatArrayOf(.53f,.46f), floatArrayOf(.53f,.54f)
        )
        val radius = (w.coerceAtMost(h) * 0.018f).coerceAtLeast(6f)
        homePlayers.forEach { canvas.drawCircle(w * it[0], h * it[1], radius, home) }
        awayPlayers.forEach { canvas.drawCircle(w * it[0], h * it[1], radius, away) }
        ballX += (targetX - ballX) * 0.12f
        ballY += (targetY - ballY) * 0.12f
        canvas.drawCircle(w * ballX, h * ballY, radius * 0.48f, ballPaint)
        if (kotlin.math.abs(targetX - ballX) > 0.002f ||
            kotlin.math.abs(targetY - ballY) > 0.002f) {
            postInvalidateDelayed(16)
        }
    }

    override fun onTouchEvent(event: android.view.MotionEvent): Boolean {
        if (event.action == android.view.MotionEvent.ACTION_DOWN ||
            event.action == android.view.MotionEvent.ACTION_MOVE) {
            targetX = (event.x / width.coerceAtLeast(1)).coerceIn(0.04f, 0.96f)
            targetY = (event.y / height.coerceAtLeast(1)).coerceIn(0.06f, 0.94f)
            invalidate()
            return true
        }
        return true
    }
}
