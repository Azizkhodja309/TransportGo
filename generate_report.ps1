$ErrorActionPreference = 'Stop'

$outputPath = 'C:\Users\user\AndroidStudioProjects\transportapp\TransportGo_Hisobot.docx'

# Unicode helper chars
$EM = [char]0x2014   # em dash
$ARROW = [char]0x2192  # right arrow
$APOS = [char]0x2019   # right single quotation mark (uzbek apostrophe)
$BULLET = [char]0x2022

# Build apostrophes in Uzbek words (use unicode right single quote)
function U([string]$s) { return $s -replace "''", [string]$APOS }

$word = New-Object -ComObject Word.Application
$word.Visible = $false
$doc = $word.Documents.Add()
$selection = $word.Selection

# WdBuiltinStyle enum (negative integers)
$WD_STYLE_TITLE = -63
$WD_STYLE_HEADING_1 = -2
$WD_STYLE_HEADING_2 = -3
$WD_STYLE_NORMAL = -1
$WD_STYLE_LIST_BULLET = -4

function Add-Title($text) {
    $selection.Style = $doc.Styles.Item($WD_STYLE_TITLE)
    $selection.TypeText($text)
    $selection.TypeParagraph()
}
function Add-Heading1($text) {
    $selection.Style = $doc.Styles.Item($WD_STYLE_HEADING_1)
    $selection.TypeText($text)
    $selection.TypeParagraph()
}
function Add-Heading2($text) {
    $selection.Style = $doc.Styles.Item($WD_STYLE_HEADING_2)
    $selection.TypeText($text)
    $selection.TypeParagraph()
}
function Add-Para($text) {
    $selection.Style = $doc.Styles.Item($WD_STYLE_NORMAL)
    $selection.ParagraphFormat.Alignment = 3
    $selection.TypeText($text)
    $selection.TypeParagraph()
}
function Add-Bullet($text) {
    $selection.Style = $doc.Styles.Item($WD_STYLE_LIST_BULLET)
    $selection.TypeText($text)
    $selection.TypeParagraph()
}
function Add-Code($text) {
    $selection.Style = $doc.Styles.Item($WD_STYLE_NORMAL)
    $selection.Font.Name = 'Consolas'
    $selection.Font.Size = 10
    $selection.TypeText($text)
    $selection.TypeParagraph()
    $selection.Font.Name = 'Calibri'
    $selection.Font.Size = 11
}

# === Sarlavha ===
Add-Title(U('TransportGo - Android ilovasi'))
Add-Para('Texnik hisobot va loyiha tahlili')
Add-Para(U("Muallif: Azizxo''ja Azimxo''jayev"))
Add-Para('Sana: 2026-yil 8-may')
$selection.TypeParagraph()

# === 1. Kirish ===
Add-Heading1('1. Kirish')
Add-Para(U("TransportGo - O''zbekiston yo''lovchilari uchun mo''ljallangan zamonaviy Android mobil ilovasi. Ilova foydalanuvchilarga shahar va shaharlararo transport (avtobus, metro, taksi, poezd) yo''nalishlarini ko''rish, chipta sotib olish, harakatdagi transportni real vaqtda kuzatish va shaxsiy chipta tarixini boshqarish imkonini beradi."))
Add-Para(U("Loyihaning maqsadi - yo''lovchilar uchun barcha jamoat transporti xizmatlarini bitta yagona, qulay va chiroyli interfeysda jamlash. Barcha ma''lumotlar mock (test) ko''rinishida saqlanadi va backend serveriga muhtoj emas, bu loyihani frontend texnologiyalariga to''liq yo''naltirilganligini bildiradi."))

# === 2. Texnik stack ===
Add-Heading1('2. Texnik stack')
Add-Bullet(U('Til: Kotlin (zamonaviy, null-safe, JVM uchun mo''ljallangan)'))
Add-Bullet('Min SDK: API 24 (Android 7.0 - keng qamrov)')
Add-Bullet(U('Target SDK: API 36 (eng so''nggi Android versiya)'))
Add-Bullet('UI Toolkit: Jetpack Compose (declarative, zamonaviy)')
Add-Bullet('Dizayn tizimi: Material 3 - dark theme asosida')
Add-Bullet('Navigatsiya: Navigation Compose (slide animatsiyalar bilan)')
Add-Bullet('Holatni boshqarish: ViewModel + StateFlow')
Add-Bullet('Shriftlar: Google Fonts (Downloadable Fonts API) - Syne va DM Sans')
Add-Bullet('Build tizimi: Gradle (Kotlin DSL), AGP 9.1.1, Kotlin 2.1.0')
Add-Bullet(U("Backend: yo''q - barcha ma''lumotlar mock obyektlar"))

# === 3. Loyiha tuzilmasi ===
Add-Heading1('3. Loyiha tuzilmasi')
Add-Para(U("Loyiha tozaligi va kengayishi uchun paketlar mantiqiy ravishda bo''lingan:"))
Add-Code('app/src/main/java/com/azizkhodja/transportapp/')
Add-Code('  +-- MainActivity.kt          - Compose entry point')
Add-Code('  +-- navigation/')
Add-Code('  |     +-- AppNavigation.kt    - NavHost + slide transitions')
Add-Code('  +-- data/')
Add-Code(U("  |     +-- MockData.kt         - yo''nalishlar, bekatlar, foydalanuvchi"))
Add-Code('  +-- model/                    - data class lar')
Add-Code('  |     +-- Route.kt')
Add-Code('  |     +-- Stop.kt')
Add-Code('  |     +-- Ticket.kt')
Add-Code('  |     +-- User.kt')
Add-Code('  +-- viewmodel/')
Add-Code('  |     +-- MainViewModel.kt    - StateFlow + UI logikasi')
Add-Code('  +-- ui/')
Add-Code('        +-- theme/              - Color.kt, Type.kt, Theme.kt')
Add-Code(U("        +-- components/         - qayta ishlatiladigan widget''lar"))
Add-Code('        +-- screens/            - 5 ta asosiy ekran')

# === 4. UI / Dizayn ===
Add-Heading1('4. UI va dizayn')
Add-Heading2('4.1. Rang palitrasi')
Add-Para(U("Loyihada kechqurun ham yoqimli ko''rinadigan to''q ko''k (navy) asosi va sariq aksent rang ishlatilgan:"))
Add-Bullet('DarkNavy (#0B1F3A) - asosiy fon')
Add-Bullet('CardBlue (#112740) - kartalar foni')
Add-Bullet('AccentYellow (#F5C842) - asosiy aksent (tugmalar, ikonkalar)')
Add-Bullet('AccentSoft (#FFE08A) - yumshoq sariq')
Add-Bullet('TextPrimary (#F0F4F8) - asosiy matn')
Add-Bullet('TextMuted (#8A9BB0) - yordamchi matn')
Add-Bullet('Success (#2ECC71) va Danger (#E74C3C) - holat indikatorlari')

Add-Heading2('4.2. Tipografika')
Add-Para('Google Fonts Downloadable Fonts API orqali ikkita oilaviy shrift yuklab olinadi:')
Add-Bullet('Syne - sarlavhalar uchun (zamonaviy, geometrik)')
Add-Bullet(U("DM Sans - tana matn uchun (o''qilishi qulay)"))

Add-Heading2('4.3. Animatsiyalar')
Add-Bullet('Ekranlar orasida slide transition (NavHost enterTransition)')
Add-Bullet(U("Kartalar uchun animateContentSize() - kontent o''zgarganda silliq o''lcham almashish"))
Add-Bullet('Chipta olganda Animatable + LaunchedEffect bilan pulse animatsiya')
Add-Bullet(U("Transport harakatini animateFloatAsState orqali yo''l bo''ylab silliq harakatlanish"))
Add-Bullet('LinearProgressIndicator yetib kelish vaqti uchun jonli yangilanish')

# === 5. Ekranlar ===
Add-Heading1('5. Ekranlar tavsifi')

Add-Heading2('5.1. HomeScreen (Bosh sahifa)')
Add-Para(U("Foydalanuvchini shaxsiy salomlashish bilan kutib oladi (masalan: ''Assalomu alaykum, Azizxo''ja''). Yuqori qismida transport turi bo''yicha FilterChip (Avtobus, Metro, Taksi, Poezd, Hammasi) joylashgan. Quyida ''Tez foydalanilgan yo''nalishlar'' va ''Yaqin to''xtashlar'' bo''limlari kartalar shaklida ko''rsatiladi."))

Add-Heading2(U("5.2. RoutesScreen (Yo''nalishlar)"))
Add-Para(U("Foydalanuvchi qidiruv (SearchBar) yordamida yo''nalish raqami yoki bekat nomi bo''yicha izlay oladi. Qo''shimcha ravishda transport turi bo''yicha filter chiplari mavjud. Mahalliy filter ViewModel dagi StateFlow orqali real vaqtda ishlaydi."))

Add-Heading2('5.3. TicketScreen (Chipta olish)')
Add-Para('Bu eng murakkab ekran. Foydalanuvchi:')
Add-Bullet(U("DropdownMenu orqali yo''nalish tanlaydi"))
Add-Bullet(U("Custom Stepper (plus/minus tugmalari) bilan yo''lovchi sonini sozlaydi"))
Add-Bullet('Material 3 DatePickerDialog orqali sana belgilaydi')
Add-Bullet(U("Narx avtomatik hisoblanadi: route.price kar passengerCount"))
Add-Bullet(U("''Chipta olish'' tugmasini bosgach, AlertDialog orqali tasdiqlanadi"))
Add-Bullet(U("Tasdiqlangach, QR kod (Box grid simulyatsiyasi) pulse animatsiya bilan ko''rsatiladi"))

Add-Heading2('5.4. TrackingScreen (Kuzatuv)')
Add-Para(U("Canvas API yordamida shahar yo''l sxemasi chiziladi: gridda chiziqlar, marshrut bo''ylab to''xtashlar (doiralar). Transport pozitsiyasi LaunchedEffect + delay(3000) yordamida har 3 soniyada yangilanadi va animateFloatAsState bilan silliq harakatlanadi. LinearProgressIndicator yetib kelish vaqtini foiz ko''rinishida ko''rsatadi."))

Add-Heading2('5.5. ProfileScreen (Profil)')
Add-Para(U("Foydalanuvchi avatar (initiallar bilan), ismi, telefon raqami, balansi ko''rsatiladi. Settings bo''limida ikki Switch (Bildirishnomalar, Tungi rejim) bor. Quyida chipta tarixi LazyColumn bilan ro''yxatda. Eng pastida mock ''Chiqish'' tugmasi."))

# === 6. Arxitektura ===
Add-Heading1('6. Arxitektura va holatni boshqarish')
Add-Para(U("Loyiha MVVM (Model-View-ViewModel) namunasiga asoslangan. MainViewModel kotlinx.coroutines.flow.MutableStateFlow orqali UI holatini saqlaydi va asStateFlow() orqali immutable StateFlow ni Compose ekranlariga uzatadi."))
Add-Para(U("Compose ekranlari collectAsStateWithLifecycle() orqali bu oqimga obuna bo''ladi - bu lifecycle-aware bo''lib, ekran fonga o''tganida resurslarni tejaydi."))
Add-Para(U("UI holati MainUiState data class shaklida jamlangan: routes, stops, tickets, user, searchQuery, selectedType, notificationsEnabled, nightMode. Har qanday o''zgarish copy() orqali immutable holda yangilanadi."))

# === 7. Mock data ===
Add-Heading1('7. Mock data')
Add-Para(U("Loyihada 5 ta yo''nalish (turli transport turlari), 3 ta to''xtash, 2 ta tarixiy chipta va bitta foydalanuvchi profili saqlangan. Bu data MockData object ida hardcoded ko''rinishda turadi va ViewModel boshlang''ich holat sifatida foydalanadi."))

# === 8. Tashqi kutubxonalar ===
Add-Heading1('8. Asosiy kutubxonalar')
Add-Bullet('androidx.compose:compose-bom:2024.10.01 - Compose versiyalarini yagona BOM orqali boshqarish')
Add-Bullet('androidx.compose.material3:material3 - Material Design 3 komponentlari')
Add-Bullet('androidx.navigation:navigation-compose:2.8.4 - declarative navigation')
Add-Bullet('androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7 - ViewModel integratsiyasi')
Add-Bullet('androidx.lifecycle:lifecycle-runtime-compose - collectAsStateWithLifecycle uchun')
Add-Bullet('androidx.compose.material:material-icons-extended - kengaytirilgan ikonkalar')
Add-Bullet('androidx.compose.ui:ui-text-google-fonts:1.7.5 - Google Fonts Downloadable')

# === 9. Sinov ===
Add-Heading1('9. Sinov natijalari')
Add-Para(U("Loyiha Android Studio da Gradle sync va kompilyatsiya muvaffaqiyatli o''tdi. Barcha 5 ta ekran:"))
Add-Bullet('Bottom navigation orqali silliq almashadi')
Add-Bullet(U("Slide transition animatsiyasi to''g''ri ishlaydi"))
Add-Bullet('Filter va qidirish real vaqtda yangilanadi')
Add-Bullet(U("Chipta olish jarayoni Dialog -> QR ko''rinishigacha to''liq ishlaydi"))
Add-Bullet('Tracking ekrandagi transport har 3 soniyada harakatlanadi')

# === 10. Xulosa ===
Add-Heading1('10. Xulosa')
Add-Para(U("TransportGo loyihasi Jetpack Compose ning kuchli imkoniyatlari, Material 3 dizayn tizimi va StateFlow asosidagi reaktiv arxitekturani namoyish etadi. Loyiha ishlab chiqarish (production) sifatiga olib chiqilishi uchun keyingi qadamlar:"))
Add-Bullet('Real backend (REST yoki GraphQL) bilan integratsiya')
Add-Bullet('Room yoki DataStore bilan offline saqlash')
Add-Bullet('Firebase Auth bilan haqiqiy autentifikatsiya')
Add-Bullet(U("To''lov tizimini ulash (Click, Payme va boshqalar)"))
Add-Bullet('Google Maps SDK bilan haqiqiy xarita kuzatuvi')
Add-Bullet('Push-bildirishnomalar (FCM)')
Add-Bullet('Birlik testlari (JUnit) va UI testlar (Compose Test)')
Add-Para(U("Hozirgi holatda loyiha barcha asosiy mezonlarga (UI sifati, mock data, animatsiyalar, ViewModel arxitektura, kod tozaligi) javob beradi va o''quv yoki demo loyiha sifatida to''liq tayyor."))

# Saqlash
$doc.SaveAs([ref] $outputPath, [ref] 16)
$doc.Close()
$word.Quit()

[System.Runtime.Interopservices.Marshal]::ReleaseComObject($selection) | Out-Null
[System.Runtime.Interopservices.Marshal]::ReleaseComObject($doc) | Out-Null
[System.Runtime.Interopservices.Marshal]::ReleaseComObject($word) | Out-Null
[GC]::Collect()
[GC]::WaitForPendingFinalizers()

Write-Output "Hisobot saqlandi: $outputPath"
