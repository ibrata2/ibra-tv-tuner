## IBRA TV Tuner + IBRA HOME v0.1.0 (تجريبي / pre-release)

| الملف | لأي جهاز | شنو هو |
|---|---|---|
| `IbraTvTuner-win-x64-portable.zip` | 💻 الحاسبة (ويندوز 10/11) | برنامج IBRA TV Tuner — فكّ الضغط وشغّل `IbraTvTuner.exe` |
| `ibra-home-installer.apk` | 📱 الموبايل (أندرويد) | مثبّت IBRA HOME على التلفزيون عبر الواي فاي، بدون حاسبة |
| `ibra-tv-launcher.apk` | 📺 التلفزيون / البوكس | واجهة IBRA HOME نفسها (للتثبيت اليدوي) |
| `ibra-tv-testapp.apk` | 🧪 — | تطبيق فحص يستخدمه برنامج الحاسبة فقط |

**Portable:** download `IbraTvTuner-win-x64-portable.zip`, unzip, run `IbraTvTuner.exe` (Windows 10/11 x64, no install, no admin).
The launcher and self-test APKs are inside the EXE; they are attached here too.

### التحديث التلقائي / Automatic updates
- **التلفزيون (IBRA TV HOME):** يفحص مرتين باليوم؛ «تلقائي» ينزّل التحديث ويسألك «تحديث الآن» (أندرويد يطلب تأكيد). من الإعدادات ← التحديثات.
- **الموبايل (المثبّت):** يطلع كارت «تحديث جديد» أعلى الشاشة، وتحديث المثبّت يجيب معه أحدث واجهة للتلفزيون. ويبيّن نسخة الواجهة الموجودة على التلفزيون.
- **الحاسبة:** يفحص عند التشغيل؛ يسألك، ينزّل، يتأكد من البصمة (SHA-256)، يتسكر ويرجع يفتح بالنسخة الجديدة. زر «تحقق من التحديثات» وخيار «تحديث تلقائي» بالشريط الجانبي.
- كل التحديثات من صفحة الإصدارات هذه فقط (update.json)، ويتحقق التطبيق من البصمة ومفتاح التوقيع قبل التثبيت.

### النسخ / Editions (IBRA TV HOME) — جديد
اختار لمن الواجهة من **مثبّت الموبايل** (بطاقة «اختار النسخة والألوان») أو من **إعدادات التلفزيون ← النسخة**. كل نسخة تغيّر الشريط العلوي والمربعات والأقسام والألوان، والمفضلة والمدينة تبقى.

| النسخة | الشريط العلوي | المربعات |
|---|---|---|
| 🏠 عامة | مباريات اليوم بوقتها وقناتها | الطقس، الترفيه، الصلاة |
| 🕌 شيعي | «باقي على صلاة الصبح» عدّاد بالثواني، التاريخ الهجري، المناسبة القادمة (عاشوراء، الأربعين، الغدير…) | مواقيت جعفرية (الصبح، الظهرين، العشاءين) |
| 🕋 سنّي | عدّاد صلاة الفجر، التاريخ الهجري، المناسبة القادمة (المولد، الإسراء والمعراج، عرفة…) | مواقيت أهل السنة: رابطة العالم الإسلامي أو المصرية أو أم القرى، والعصر الحنفي اختياري |
| ⚽ رياضة | مباريات اليوم بالتوقيت والقناة المعتادة (beIN SPORTS، ثمانية) | المباريات أولاً |
| 🌸 بنات | مسلسلات الليلة عربي ومصري وتركي | أقسام المسلسلات التركية والمصرية والعربية |
| 🧸 أطفال | ترحيب وكارتون اليوم، وشخصية «نونو» تدخل من كل الاتجاهات وتلوّح وتحچي | عالم الأطفال، أيقونات كبيرة |

**ألوان زجاجية جديدة:** أبيض وأحمر خفيف (نهاري)، أسود وأحمر خفيف (ليلي)، أحمر كثير وأسود قليل، أحمر كثير وأبيض قليل، ألوان الأطفال، أخضر نعناعي فاتح — مع 12 لون سابق.

### الستايلات / Styles (IBRA TV HOME)
- **12 ستايل جاهز:** IBRA الزجاجي، سينما الليل، ذهبي فاخر، بسيط وواضح (للكبار)، مترو ملوّن، نيون ألعاب، أبيض هادئ، محيط، زمردي، غروب، وردي ناعم، ورقي فاتح.
- **أو ركّب ستايلك:** التخطيط (كلاسيكي / سينمائي بخلفية الفلم كاملة / بسيط بساعة كبيرة)، الحواف (دائرية / ناعمة / حادة / كبسولة)، المربعات (زجاج / صلبة / نيون / بدون خلفية)، التحديد (تكبير / توهج / إطار / رفع)، الأيقونات (بانر / دائرية / مربعة / ملوّنة بلون التطبيق)، الخط (النظام / Cairo / Tajawal / Almarai / Reem Kufi)، و12 لون.

### الجديد / What's in it
- إضافة جهاز: IP + منفذ، Wireless debugging (منفذ اقتران منفصل عن منفذ الاتصال)، USB، اكتشاف بالشبكة.
- جرد التطبيقات مع تصنيف محمية / قابلة للمراجعة / غير معروفة + توصيات لـ427 موديل (من CleanYourTV، MIT).
- تعطيل افتراضي قابل للإرجاع، مراجعة قبل التنفيذ، تحقق بعد كل خطوة، سجل محلي واسترجاع.
- واجهة IBRA للتلفزيون (Android 5+) مع معاينة بالبرنامج، و**رجوع للشكل القديم** بزر واحد.
- قياس وقت فتح الواجهة/التطبيق قبل وبعد.
- واجهة عربية RTL وإنجليزية.
- **IBRA HOME** على التلفزيون: بطاقات الطقس ومباريات اليوم والحلقات الجديدة، وصف تطبيقات عراقية.
- **`ibra-home-installer.apk` — مثبّت من الموبايل:** يثبّت IBRA HOME على التلفزيون عبر الواي فاي (ADB منفذ 5555) بدون حاسبة، يحفظ الواجهة الأصلية ويرجّعها بزر.

### Tested / ما تم اختباره
- ✅ 27 automated core tests on Linux and Windows runners (fake in-memory TV).
- ✅ Phone installer end-to-end against a fake TV adbd (RSA prompt once, byte-exact push, set Home, Google-TV-style fallback, restore + remove).
- ✅ APKs build, sign and verify; EXE builds with the icon at 16/32/256 px.
- ❌ **Not yet tested on an emulator or a real TV/box.** All Android TV features show as *Untested* in the app until a hardware run is recorded in `docs/TESTING.md`.

### Limits / القيود
- Samsung Tizen, LG webOS, VIDAA, Roku: not supported (no ADB).
- Phone installer: ADB over network (port 5555) only; Android 11+ *Wireless debugging* pairing (TLS) is not supported yet — use the Windows app for those.
- Fire TV: Home cannot be replaced (Fire OS restriction); inventory/disable only.
- ADB is not bundled (Google licence); the app finds it or downloads Google's official Platform-Tools after you accept.
- The APKs in this draft are signed with a per-build key (the release signing secret could not be set from here). If a later build refuses to update the launcher, use *Restore my old look* with *remove launcher* first, then install again.
- App labels are not available over plain ADB, so package names are shown in the Apps page.
