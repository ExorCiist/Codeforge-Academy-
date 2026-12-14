package com.example.data

object CurriculumModules7To8 {

    val module7 = AcademyModule(
        id = "mod_7",
        number = 7,
        title = "Production Ready Apps",
        hinglishSubtitle = "Multi-screen navigation, crash debugging, Keystore signing & Release APK/AAB",
        iconKey = "release",
        badgeLabel = "Release APK",
        moduleMiniTask = ModuleCapstoneTask(
            id = "cap_mod_7",
            moduleId = "mod_7",
            title = "Module 7 Task: Fix Release Signing Secrets in YAML",
            taskBriefHinglish = "Is broken Release APK workflow ko theek karo: hardcoded password hata kar GitHub Secrets (`secrets.KEYSTORE_BASE64` aur `secrets.KEYSTORE_PASSWORD`) use karo aur `./gradlew assembleRelease` chalao!",
            starterCode = "- name: Decode Keystore & Build Release APK\n  env:\n    KEYSTORE_BASE64: \"PASTE_HERE\"\n    KEYSTORE_PASSWORD: \"123456\"\n  run: |\n    echo \"\$KEYSTORE_BASE64\" | base64 -d > android/app/release.jks\n    cd android && ./gradlew assembleDebug",
            language = "yaml",
            requiredTokens = listOf("secrets.KEYSTORE_BASE64", "secrets.KEYSTORE_PASSWORD", "assembleRelease"),
            hintHinglish = "Hardcoded strings ki jagah `\${{ secrets.KEYSTORE_BASE64 }}`, `\${{ secrets.KEYSTORE_PASSWORD }}` lagao aur `assembleDebug` ko `assembleRelease` banao!",
            solutionCode = "- name: Decode Keystore & Build Release APK\n  env:\n    KEYSTORE_BASE64: \${{ secrets.KEYSTORE_BASE64 }}\n    KEYSTORE_PASSWORD: \${{ secrets.KEYSTORE_PASSWORD }}\n  run: |\n    echo \"\$KEYSTORE_BASE64\" | base64 -d > android/app/release.jks\n    cd android && ./gradlew assembleRelease"
        ),
        lessons = listOf(
            Lesson(
                id = "m7_l1",
                moduleId = "mod_7",
                lessonNumber = 1,
                title = "Multi-Screen Navigation (React Router)",
                durationMinutes = 4,
                summaryHinglish = "Asli apps mein sirf ek screen nahi hoti — user Home se Chat par aur Chat se Profile par jaata hai. React Router (`<Routes>`, `<Route>`, `useNavigate`) bina page reload kiye smooth screen switching karta hai.",
                indianAnalogyTitle = "Mall ke Alag-Alag Rooms & Signboards",
                indianAnalogyBody = "`<Routes>` ek shopping mall ka directory board hai: `/` par Home Screen, `/chat/:charId` par Chat Screen, aur `/profile` par Profile Screen! Jab user kisi character card par tap karta hai, toh `navigate(\"/chat/aarav\")` use seedha us room mein le jaata hai — aur `useParams()` bata deta hai ki kaunsa character (`aarav`) khola gaya hai!",
                keyPoints = listOf(
                    "<Routes> & <Route path=\"...\" element={...} /> — Har URL path ko ek screen component se jodta hai.",
                    "useNavigate() — Button click par code se doosri screen par jaane ka hook (`navigate('/profile')`).",
                    "Dynamic Params (`/chat/:charId`) — Ek hi Chat screen ko alag-alag characters ke liye reuse karne ka pro tarika!"
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("React Router", "Web & Capacitor apps mein multi-screen navigation sambhalne wali library."),
                    GlossaryTerm("useNavigate", "Code ke zariye ek screen se doosri screen par jump karne ka function."),
                    GlossaryTerm("useParams", "URL se data (jaise character ID) nikaal kar screen mein padhne ka hook.")
                ),
                codeFileName = "AppRoutes.tsx",
                codeLines = listOf(
                    CodeLine(1, "import { Routes, Route, useNavigate } from 'react-router-dom';", "React Router se zaroori navigation tools import kiye."),
                    CodeLine(2, "<Routes>", "Saari app screens ki master list yahan se shuru hoti hai."),
                    CodeLine(3, "  <Route path=\"/\" element={<HomeScreen />} />", "App khulte hi ('/') sabse pehle HomeScreen dikhegi."),
                    CodeLine(4, "  <Route path=\"/chat/:charId\" element={<ChatScreen />} />", "':charId' ek variable slot hai — '/chat/aarav' ya '/chat/meera' dono chalenge!"),
                    CodeLine(5, "  <Route path=\"/profile\" element={<ProfileScreen />} />", "Profile tab ya button par ProfileScreen khulegi."),
                    CodeLine(6, "</Routes>", "Routes list band."),
                    CodeLine(7, "// Inside HomeScreen card tap:", "Screen badalne ka code:"),
                    CodeLine(8, "const navigate = useNavigate();", "Navigation trigger tayar kiya."),
                    CodeLine(9, "navigate(\"/chat/aarav\");", "User ko turant 'aarav' ki ChatScreen par bhej diya!")
                ),
                executionTrace = ExecutionTrace(
                    title = "Trace: Home -> Chat Screen with charId",
                    codeLines = listOf(
                        "const navigate = useNavigate();",
                        "navigate(\"/chat/aarav\");",
                        "// Router matches <Route path=\"/chat/:charId\" />",
                        "const { charId } = useParams();"
                    ),
                    steps = listOf(
                        TraceStep(0, mapOf("currentRoute" to "\"/\""), "Screen: HomeScreen", "User abhi Home screen par hai aur Character cards dekh raha hai."),
                        TraceStep(1, mapOf("currentRoute" to "\"/chat/aarav\""), "Navigating...", "User ne Aarav card tap kiya -> navigate() ne route badal diya!"),
                        TraceStep(2, mapOf("matchedRoute" to "\"/chat/:charId\""), "Loading ChatScreen...", "React Router ne ':charId' slot ko 'aarav' se match kar liya."),
                        TraceStep(3, mapOf("charId" to "\"aarav\""), "Screen: Chat with Aarav", "ChatScreen ko useParams() se 'aarav' mil gaya aur uski chat khul gayi!")
                    )
                ),
                miniTask = MiniTask(
                    title = "Pass Character ID in Route",
                    promptHinglish = "Home screen se 'meera' ki chat screen par jaane ke liye kaunsa React Router hook call karte hain?",
                    brokenOrBlankSnippet = "const navigate = ____________();\nnavigate(\"/chat/meera\");",
                    options = listOf("useNavigate", "useState", "console.log", "gitPush"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Bilkul sahi! 'useNavigate()' se hum button click par kisi bhi screen aur ID par jump kar sakte hain.",
                    wrongFeedbackHinglish = "Screen badalne (navigate karne) ke liye React Router ka 'useNavigate' hook lagta hai!"
                ),
                readAloudScript = "Module 7, Lesson 1: Multi-Screen Navigation with React Router. Routes aur Route se hum Home, Chat aur Profile screens set karte hain. useNavigate se screen switch hoti hai aur colon charId se hum character ID doosre page par bhej sakte hain."
            ),
            Lesson(
                id = "m7_l2",
                moduleId = "mod_7",
                lessonNumber = 2,
                title = "App Crash & White Screen Debugging",
                durationMinutes = 4,
                summaryHinglish = "Kai baar GitHub Actions green pass ho jaata hai, APK install bhi ho jaata hai, par app kholte hi sirf White Screen dikhti hai! Iska reason runtime JavaScript crash ya galat asset path hota hai.",
                indianAnalogyTitle = "Bijli ka Fuse Udna (Build Pass vs Runtime Crash)",
                indianAnalogyBody = "Ghar ki wiring pass ho gayi (GitHub build green), par TV chalate hi fuse ud gaya (White Screen)! Browser DevTools ka **Console Tab** red runtime error dikhata hai (`Cannot read properties of undefined`), aur **Network Tab** batata hai kaunsi image/JS file 404 (not found) hui!",
                keyPoints = listOf(
                    "White Screen #1 Cause: `user.name` padhna jab `user` abhi `null` ya `undefined` ho! Fix: Optional chaining `user?.name` use karo.",
                    "White Screen #2 Cause: Vite mein galat absolute path (`/assets/index.js`). Fix: `vite.config.ts` mein `base: './'` set karo Capacitor ke liye!",
                    "Browser DevTools -> Console tab (JS crashes dekhne ke liye) aur Network tab (404 / failed API calls dekhne ke liye)."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Optional Chaining (?.)", "Safe check: agar object null/undefined ho toh crash hone ke bajaye chupchaap undefined dega."),
                    GlossaryTerm("DevTools Console", "Browser/WebView ka X-ray panel jahan runtime red errors dikhte hain."),
                    GlossaryTerm("base: './'", "Vite config setting jisse Android WebView mein JS/CSS files bina 404 ke load hoti hain.")
                ),
                codeFileName = "safeDebug.tsx",
                codeLines = listOf(
                    CodeLine(1, "// CRASH! Agar user abhi load nahi hua toh white screen:", "Agar user null hai toh user.name padhne par app turant crash hoga."),
                    CodeLine(2, "// const title = user.name;", "Unsafe line — kabhi bina check kiye nested property mat padho."),
                    CodeLine(3, "const title = user?.name ?? \"Guest\";", "SAFE FIX! '?.' crash rokta hai aur '??' null hone par \"Guest\" dikhata hai."),
                    CodeLine(4, "// vite.config.ts fix for Capacitor White Screen:", "Broken asset paths ka pakka ilaj:"),
                    CodeLine(5, "export default defineConfig({ base: './' });", "'./' relative path se Android APK ke andar saari CSS/JS files properly load hoti hain!")
                ),
                miniTask = MiniTask(
                    title = "Stop the White Screen Crash!",
                    promptHinglish = "Agar `profile` kabhi `null` ho sakta hai, toh `profile.name` ko bina crash kiye safe tarike se kaise likhoge?",
                    brokenOrBlankSnippet = "const name = profile___name ?? \"Learner\";",
                    options = listOf("?.", "++", "==", "=>"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Shabaash! Optional chaining (`profile?.name`) white-screen TypeErrors ko jad se khatam kar deti hai.",
                    wrongFeedbackHinglish = "Null-safe access ke liye question mark + dot (`?.`) lagate hain!"
                ),
                readAloudScript = "Lesson 2: App Crash and White Screen Debugging. Agar APK install ho kar white screen dikhaye, toh Browser DevTools ke Console aur Network tabs check karo. Null crashes rokne ke liye optional chaining question mark dot lagao aur Vite mein base dot slash set karo."
            ),
            Lesson(
                id = "m7_l3",
                moduleId = "mod_7",
                lessonNumber = 3,
                title = "Keystore (.jks) & App Signing Security",
                durationMinutes = 4,
                summaryHinglish = "Google Play Store par app upload karne ke liye Android ko saboot chahiye ki yeh app asli developer ne banaya hai. Is digital signature file ko `.jks` Keystore kehte hain — aur ise hamesha GitHub Secrets mein chhupana chahiye!",
                indianAnalogyTitle = "Company ki Official Stamp + Bank Locker",
                indianAnalogyBody = "Debug APK bina stamp ka rough paper hai. Play Store par jaane ke liye aapko apni unique `.jks` stamp (Keystore) lagani padti hai! Lekin `.jks` file aur uska password kabhi GitHub repo mein push mat karo — use **Base64 text** mein badal kar GitHub Secrets (Bank Locker) mein rakho!",
                keyPoints = listOf(
                    "`.jks` (Java KeyStore): Aapke app ka digital signature — kho gaya toh aap Play Store par kabhi update nahi bhej paoge!",
                    "Binary `.jks` file ko Base64 text mein badlo: `base64 -w 0 my-release.jks`.",
                    "GitHub Repo -> Settings -> Secrets -> Actions mein 4 secrets save karo: `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Keystore (.jks)", "App ko digitally sign karne wali private certificate file."),
                    GlossaryTerm("Base64", "Binary file (.jks) ko safe text string mein badalne ka tarika taaki GitHub Secret mein save ho sake."),
                    GlossaryTerm("App Signing", "Play Store ko verify karana ki app update asli developer ki taraf se hai.")
                ),
                codeFileName = "keystore_secrets.sh",
                codeLines = listOf(
                    CodeLine(1, "# 1. Apne PC par .jks ko Base64 text mein badlo:", "GitHub Secrets sirf text lete hain, isliye Base64 convert karte hain."),
                    CodeLine(2, "base64 -w 0 release.jks > keystore_base64.txt", "Is text ko copy karke GitHub Secret 'KEYSTORE_BASE64' mein paste karo."),
                    CodeLine(3, "# 2. .gitignore mein .jks zaroor add karo!", "Galti se bhi release.jks kabhi git push na ho jaye:"),
                    CodeLine(4, "*.jks", "Git ab kisi bhi .jks file ko repo mein upload nahi hone dega!"),
                    CodeLine(5, "# 3. GitHub Actions mein build ke waqt wapas decode karo:", "Cloud runner par temporarily file banana:"),
                    CodeLine(6, "echo \"\$KEYSTORE_BASE64\" | base64 -d > android/app/release.jks", "Build khatam hote hi cloud machine delete ho jaati hai — key 100% safe!")
                ),
                miniTask = MiniTask(
                    title = "Never Leak Your Keystore!",
                    promptHinglish = "Release `.jks` keystore file aur uske passwords ko GitHub Actions ke liye kahan save karna chahiye?",
                    brokenOrBlankSnippet = "Safe storage for .jks Base64 & passwords = ____________",
                    options = listOf(
                        "GitHub Secrets (Base64 encoded)",
                        "Public README.md file mein",
                        "src/App.tsx ke andar",
                        "Commit message mein"
                    ),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "100% Pro Security! Keystore ko Base64 bana kar GitHub Secrets mein rakhna industry standard hai.",
                    wrongFeedbackHinglish = "Kabhi bhi `.jks` ya password repo mein mat daalo — hamesha GitHub Secrets use karo!"
                ),
                readAloudScript = "Lesson 3: Keystore and App Signing. Play Store ko signed app chahiye jo dot jks keystore se banta hai. Keystore ko kabhi repo mein mat push karo, use Base64 mein badal kar GitHub Secrets mein save karo."
            ),
            Lesson(
                id = "m7_l4",
                moduleId = "mod_7",
                lessonNumber = 4,
                title = "Release APK & AAB Build for Play Store",
                durationMinutes = 4,
                summaryHinglish = "Testing ke liye `assembleDebug` best hai, direct phone share ke liye `assembleRelease`, aur Google Play Store upload ke liye `bundleRelease` (`.aab` file) zaroori hota hai!",
                indianAnalogyTitle = "Trial Piece vs Gift Box vs Factory Carton",
                indianAnalogyBody = "1) `assembleDebug` = Apne phone par check karne ka trial piece. 2) `assembleRelease` = Signed, fast aur chhote size ka APK doston ko share karne ke liye. 3) `bundleRelease` (`.aab` — Android App Bundle) = Google Play Store ka smart carton, jisse Play Store har user ke phone ke hisaab se sabse chhota APK khud bhejta hai!",
                keyPoints = listOf(
                    "`./gradlew assembleDebug` -> `app-debug.apk` (fast testing, auto debug-signed).",
                    "`./gradlew assembleRelease` -> `app-release.apk` (production optimized, needs `.jks` signing).",
                    "`./gradlew bundleRelease` -> `app-release.aab` (Google Play Store upload ke liye mandatory!)."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("assembleRelease", "Signed production APK file banane ka Gradle command."),
                    GlossaryTerm("bundleRelease (.aab)", "Play Store ke liye Android App Bundle file banane ka command."),
                    GlossaryTerm("AAB", "Android App Bundle — Play Store ka modern upload format jo download size kam karta hai.")
                ),
                codeFileName = "release-build.yml",
                codeLines = listOf(
                    CodeLine(1, "- name: Decode Release Keystore", "GitHub Secret se Base64 decode karke temporary .jks file banayi."),
                    CodeLine(2, "  run: echo \"\${{ secrets.KEYSTORE_BASE64 }}\" | base64 -d > android/app/release.jks", "Secrets kabhi logs mein print nahi hote."),
                    CodeLine(3, "- name: Build Signed Release APK & Play Store AAB", "Dono production files ek saath compile kar sakte ho!"),
                    CodeLine(4, "  env:", "Gradle ko signing passwords safe env variables mein diye:"),
                    CodeLine(5, "    STORE_PASSWORD: \${{ secrets.KEYSTORE_PASSWORD }}", "Keystore password secret."),
                    CodeLine(6, "    KEY_PASSWORD: \${{ secrets.KEY_PASSWORD }}", "Alias key password secret."),
                    CodeLine(7, "  run: cd android && chmod +x gradlew && ./gradlew assembleRelease bundleRelease", "Signed APK + Play Store .aab dono ban jayenge!"),
                    CodeLine(8, "- uses: actions/upload-artifact@v4", "Output `.aab` ko download karne ke liye artifact upload karo."),
                    CodeLine(9, "  with: { name: PlayStore-AAB, path: android/app/build/outputs/bundle/release/app-release.aab }", "Play Console par seedha upload karne layak `.aab` file!")
                ),
                miniTask = MiniTask(
                    title = "Play Store Upload Format",
                    promptHinglish = "Google Play Store par app publish karne ke liye kaunsa Gradle command `.aab` bundle banata hai?",
                    brokenOrBlankSnippet = "./gradlew _____________",
                    options = listOf("bundleRelease", "assembleDebug", "npmStart", "gitInit"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Badhai ho! `./gradlew bundleRelease` Play Store ke liye official `.aab` bundle banata hai.",
                    wrongFeedbackHinglish = "Play Store ko `.aab` (App Bundle) chahiye jo `bundleRelease` se banta hai!"
                ),
                readAloudScript = "Lesson 4: Release APK and AAB Build. Testing ke liye assembleDebug, direct share ke liye assembleRelease, aur Google Play Store upload ke liye bundleRelease se dot aab file banayi jaati hai."
            )
        )
    )

    val module8 = AcademyModule(
        id = "mod_8",
        number = 8,
        title = "Real-World App Power",
        hinglishSubtitle = "Capacitor hardware plugins, Firebase Auth, Security Rules & AdMob/Billing",
        iconKey = "power",
        badgeLabel = "Pro Power",
        moduleMiniTask = ModuleCapstoneTask(
            id = "cap_mod_8",
            moduleId = "mod_8",
            title = "Module 8 Task: Secure an Open Firestore Rule",
            taskBriefHinglish = "Yeh Firestore rule abhi Test Mode (`if true`) mein hai — koi bhi hacker saari chats padh sakta hai! Ise fix karo taaki sirf logged-in owner (`request.auth != null && request.auth.uid == userId`) apna chat document read/write kar sake.",
            starterCode = "match /users/{userId}/chats/{chatId} {\n  // DANGER: Test Mode! Ise owner-only banao:\n  allow read, write: if true;\n}",
            language = "js",
            requiredTokens = listOf("request.auth != null", "request.auth.uid == userId"),
            hintHinglish = "`if true;` hata kar `if request.auth != null && request.auth.uid == userId;` likho!",
            solutionCode = "match /users/{userId}/chats/{chatId} {\n  allow read, write: if request.auth != null && request.auth.uid == userId;\n}"
        ),
        lessons = listOf(
            Lesson(
                id = "m8_l1",
                moduleId = "mod_8",
                lessonNumber = 1,
                title = "Phone Hardware via Capacitor Plugins",
                durationMinutes = 4,
                summaryHinglish = "Capacitor plugins aapke web app ko phone ke asli hardware (Camera, Filesystem, Share sheet, Push Notifications) ki shakti dete hain. Par har naya plugin install karne ke baad `npx cap sync android` chalana zaroori hota hai!",
                indianAnalogyTitle = "Mobile Accessories + Adapter Sync",
                indianAnalogyBody = "Naya plugin (`@capacitor/camera`) install karna matlab naya camera lens kharidna — par jab tak aap `npx cap sync android` nahi chalaoge, tab tak Android folder ko pata hi nahi chalega ki naya lens aaya hai! Saath hi `AndroidManifest.xml` mein permission (jaise `CAMERA` ya `POST_NOTIFICATIONS`) deni padti hai.",
                keyPoints = listOf(
                    "Official Plugins: `@capacitor/camera` (photo), `@capacitor/filesystem` (files), `@capacitor/share` (WhatsApp/share), `@capacitor/push-notifications` (alerts).",
                    "Golden Rule: Har `npm install @capacitor/...` ke baad `npx cap sync android` chalao warna 'Plugin not implemented on android' error aayega!",
                    "Hardware permissions (CAMERA, POST_NOTIFICATIONS) `AndroidManifest.xml` mein declare karni hoti hain."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Capacitor Plugin", "Bridge package jo JS code se native Android hardware (Camera/Share) chalata hai."),
                    GlossaryTerm("npx cap sync android", "Naye plugins ko Android Gradle project ke saath link karne ka zaroori command.")
                ),
                codeFileName = "cameraPlugin.ts",
                codeLines = listOf(
                    CodeLine(1, "// Terminal: npm install @capacitor/camera && npx cap sync android", "Install ke turant baad sync zaroor chalao taaki Android native code jud jaye!"),
                    CodeLine(2, "import { Camera, CameraResultType } from '@capacitor/camera';", "Official Camera plugin import kiya."),
                    CodeLine(3, "import { Share } from '@capacitor/share';", "Native Android Share sheet (WhatsApp, Telegram) ke liye Share plugin."),
                    CodeLine(4, "const photo = await Camera.getPhoto({", "Phone ka camera ya gallery khol kar photo lega."),
                    CodeLine(5, "  quality: 80, resultType: CameraResultType.Uri", "Balanced size (80%) aur safe file URI return karega."),
                    CodeLine(6, "});", "Photo mil gayi — ab profile avatar mein dikha sakte ho!"),
                    CodeLine(7, "await Share.share({ title: 'CodeForge', text: 'Check my APK!' });", "Native Android Share popup kholega!")
                ),
                miniTask = MiniTask(
                    title = "Never Forget Plugin Sync!",
                    promptHinglish = "`npm install @capacitor/camera` chalane ke baad Android mein plugin jodne ke liye kaunsa command zaroori hai?",
                    brokenOrBlankSnippet = "npm install @capacitor/camera\n___ ___ ____ android",
                    options = listOf("npx cap sync android", "git status", "npm test", "mkdir camera"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Ekdam correct! `npx cap sync android` bina chalaye Android ko naya plugin nahi milta.",
                    wrongFeedbackHinglish = "Naye Capacitor plugin ko Android se link karne ke liye `npx cap sync android` lagta hai!"
                ),
                readAloudScript = "Module 8, Lesson 1: Phone Hardware via Capacitor Plugins. Camera, Filesystem, Share aur Push Notifications plugins se web app asli phone features use karta hai. Har plugin install karne ke baad npx cap sync android chalana zaroori hota hai."
            ),
            Lesson(
                id = "m8_l2",
                moduleId = "mod_8",
                lessonNumber = 2,
                title = "User Login & Auth Basics (Firebase Auth)",
                durationMinutes = 4,
                summaryHinglish = "Asli apps mein user apna account Google Sign-In ya Email/Phone OTP se kholta hai. Firebase Auth user ko verify karke ek unique `uid` deta hai aur `onAuthStateChanged` humein live batata hai ki user logged in hai ya nahi.",
                indianAnalogyTitle = "Hotel Room Keycard (UID) & Guard Check",
                indianAnalogyBody = "Google Sign-In / OTP hotel ke reception par ID check karne jaisa hai. Verify hote hi reception aapko unique Room Keycard (`user.uid`) deta hai! `onAuthStateChanged` gate ka security guard hai — agar keycard hai toh Private Chat Screen kholo, warna Login Screen par bhej do!",
                keyPoints = listOf(
                    "Google Sign-In & Email/Phone OTP: User ko bina password yaad rakhe fast login deta hai.",
                    "`onAuthStateChanged(auth, (user) => ...)`: App khulte hi check karta hai ki user pehle se logged in hai ya nahi.",
                    "Protected Route: Agar `user == null`, toh private screen (Chats/Profile) ki jagah `<LoginScreen />` dikhao!"
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("UID (User ID)", "Har logged-in user ka Firebase dwara diya gaya unique permanent ID."),
                    GlossaryTerm("onAuthStateChanged", "Live listener jo login ya logout hote hi app state update karta hai.")
                ),
                codeFileName = "authGuard.tsx",
                codeLines = listOf(
                    CodeLine(1, "import { onAuthStateChanged } from 'firebase/auth';", "Firebase Auth ka live login-status listener import kiya."),
                    CodeLine(2, "onAuthStateChanged(auth, (currentUser) => {", "Jab bhi user login/logout karega, yeh function khud chalega."),
                    CodeLine(3, "  setUser(currentUser);", "Logged-in user ka data (email, uid) React state mein save kiya."),
                    CodeLine(4, "});", "Auth listener set."),
                    CodeLine(5, "if (!user) return <LoginScreen />;", "Route Protection: Agar user logged in nahi hai toh private chats chhupa do!"),
                    CodeLine(6, "return <PrivateChatScreen uid={user.uid} />;", "Login verified! Ab user ke unique uid ki chats load karo.")
                ),
                executionTrace = ExecutionTrace(
                    title = "Trace: Auth Guard & Private Screen",
                    codeLines = listOf(
                        "onAuthStateChanged(auth, (u) => setUser(u));",
                        "if (!user) return <LoginScreen />;",
                        "// User completes Google Sign-In -> uid = 'u_948'",
                        "return <PrivateChatScreen uid={user.uid} />;"
                    ),
                    steps = listOf(
                        TraceStep(0, mapOf("user" to "null"), "Checking login...", "App start hua — Firebase check kar raha hai koi logged in hai ya nahi."),
                        TraceStep(1, mapOf("user" to "null"), "UI: <LoginScreen />", "Kyunki user null hai, private screen block hui aur LoginScreen dikhi!"),
                        TraceStep(2, mapOf("user.uid" to "\"u_948\""), "Google Sign-In Success!", "User ne Google Sign-In kiya -> onAuthStateChanged ne uid set kiya."),
                        TraceStep(3, mapOf("user.uid" to "\"u_948\""), "UI: <PrivateChatScreen />", "Guard pass! Ab sirf user u_948 ki private chats khul gayi!")
                    )
                ),
                miniTask = MiniTask(
                    title = "Track Login State Live",
                    promptHinglish = "Firebase Auth mein user ke login/logout status ko live sunne ke liye kaunsa function use hota hai?",
                    brokenOrBlankSnippet = "__________________(auth, (user) => setUser(user));",
                    options = listOf("onAuthStateChanged", "npmInstall", "assembleDebug", "setTimeout"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Perfect! `onAuthStateChanged` user ka login session hamesha live track karta hai.",
                    wrongFeedbackHinglish = "Auth state change sunne wale function ka naam `onAuthStateChanged` hai!"
                ),
                readAloudScript = "Lesson 2: User Login and Auth Basics. Firebase Auth Google Sign In ya OTP se user ko verify karke ek unique UID deta hai. onAuthStateChanged live check karta hai ki user logged in hai ya nahi taaki private screens safe rahein."
            ),
            Lesson(
                id = "m8_l3",
                moduleId = "mod_8",
                lessonNumber = 3,
                title = "Firebase Security Rules (Data Protection)",
                durationMinutes = 4,
                summaryHinglish = "Naye developers sabse badi galti yeh karte hain ki Firestore ko 'Test Mode' (`allow read, write: if true;`) mein chhod dete hain! Isse koi bhi internet par aapke saare users ki private chats padh ya delete kar sakta hai.",
                indianAnalogyTitle = "Hostel ke Kamre ka Tala (Owner-Only Rule)",
                indianAnalogyBody = "`allow read, write: if true;` ka matlab hai poore hostel ke saare kamre khule chhod dena! Asli security rule hai: pehle dekho banda hostel ka member hai (`request.auth != null`), aur phir dekho kya uski chabi usi kamre ki hai (`request.auth.uid == userId`)!",
                keyPoints = listOf(
                    "DANGER: `allow read, write: if true;` — Public Test Mode kabhi production mein mat rakho!",
                    "Step 1 Check: `request.auth != null` — User ka logged in hona zaroori hai.",
                    "Step 2 Check: `request.auth.uid == userId` — User sirf APNA document padh/likh sakta hai, doosre ka nahi!"
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Test Mode", "Unsafe default rule (`if true`) jo har kisi ko database access de deta hai."),
                    GlossaryTerm("request.auth.uid", "Currently logged-in user ka verified ID jo server khud check karta hai.")
                ),
                codeFileName = "firestore.rules",
                codeLines = listOf(
                    CodeLine(1, "rules_version = '2';", "Modern Firestore Rules version 2."),
                    CodeLine(2, "service cloud.firestore {", "Firestore database security block start."),
                    CodeLine(3, "  match /databases/{database}/documents {", "Saare collections ke rules iske andar likhte hain."),
                    CodeLine(4, "    match /users/{userId}/chats/{chatId} {", "Har user ke private chats folder ka path."),
                    CodeLine(5, "      allow read, write: if request.auth != null", "Rule 1: Sirf logged-in user hi andar aa sakta hai."),
                    CodeLine(6, "                         && request.auth.uid == userId;", "Rule 2: Sirf wahi user jiska uid path ke userId se match kare!"),
                    CodeLine(7, "    }", "Chats rule band."),
                    CodeLine(8, "  }", "Database block band."),
                    CodeLine(9, "}", "Rules file khatam — 100% Zero-Trust Protection!")
                ),
                miniTask = MiniTask(
                    title = "Lock Down Firestore!",
                    promptHinglish = "Kaunsa Firestore rule ensure karta hai ki user sirf APNA hi data access kar sake?",
                    brokenOrBlankSnippet = "allow read, write: if _______________________________;",
                    options = listOf(
                        "request.auth != null && request.auth.uid == userId",
                        "true",
                        "userId == 'admin'",
                        "false == false"
                    ),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Shabaash Security Pro! Owner-only rule aapke users ka data 100% safe rakhta hai.",
                    wrongFeedbackHinglish = "Logged-in check (`request.auth != null`) + owner check (`request.auth.uid == userId`) dono zaroori hain!"
                ),
                readAloudScript = "Lesson 3: Firebase Security Rules. Kabhi bhi Firestore ko test mode if true par mat chhodo. Hamesha check lagao ki request auth not null ho aur request auth uid userId ke barabar ho taaki user sirf apna data dekh sake."
            ),
            Lesson(
                id = "m8_l4",
                moduleId = "mod_8",
                lessonNumber = 4,
                title = "App Monetization (AdMob & Billing Basics)",
                durationMinutes = 4,
                summaryHinglish = "Apne Android app se paise kamane ke 2 main tarike hain: Google AdMob ads aur Subscriptions/Purchases. Sabse bada rule: development mein hamesha Google ke **Test Ad Unit IDs** use karo warna AdMob account ban ho sakta hai!",
                indianAnalogyTitle = "TV Ads (Banner/Interstitial/Rewarded) & Recharge Packs",
                indianAnalogyBody = "1) **Banner Ad**: Screen ke neeche chhoti patti. 2) **Interstitial Ad**: Level khatam hone par full-screen ad. 3) **Rewarded Ad**: 'Video dekho aur 10 free AI messages pao!' — users ko sabse zyada pasand aata hai! Aur Digital items (Pro Plan/Coins) ke liye Google Play Store par **Play Billing** mandatory hai, jabki physical goods (kapde/food delivery) ke liye **UPI / Razorpay** use hota hai!",
                keyPoints = listOf(
                    "Capacitor Plugin: `@capacitor-community/admob` se Banner, Interstitial aur Rewarded ads chalte hain.",
                    "BAN PROTECTION: Testing ke waqt kabhi apni real Ad Unit ID par khud click mat karo — hamesha Google ke Test IDs (`ca-app-pub-3940256099942544/...`) use karo!",
                    "Play Billing vs UPI/Razorpay: App ke andar digital subscription/coins ke liye Play Billing zaroori hai (Google Play Policy); physical services/goods ke liye UPI/Razorpay chal sakta hai."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Rewarded Ad", "Optional video ad jise poora dekhne par user ko reward (XP/extra chats) milta hai."),
                    GlossaryTerm("Test Ad Unit ID", "Google ka special testing ID jisse dev testing mein AdMob account kabhi ban nahi hota."),
                    GlossaryTerm("Play Billing", "Google Play ka official payment system digital subscriptions aur in-app items ke liye.")
                ),
                codeFileName = "admobSetup.ts",
                codeLines = listOf(
                    CodeLine(1, "import { AdMob, BannerAdSize, BannerAdPosition } from '@capacitor-community/admob';", "Capacitor AdMob plugin import kiya."),
                    CodeLine(2, "await AdMob.initialize({ initializeForTesting: true });", "Testing mode ON rakho jab tak app Play Store par live na ho!"),
                    CodeLine(3, "const TEST_BANNER_ID = 'ca-app-pub-3940256099942544/6300978111';", "Google ka official Test Banner ID — isse account kabhi ban nahi hoga!"),
                    CodeLine(4, "await AdMob.showBanner({", "Screen ke neeche clean Banner Ad dikhao:"),
                    CodeLine(5, "  adId: TEST_BANNER_ID, adSize: BannerAdSize.ADAPTIVE_BANNER,", "Har screen width par fit hone wala adaptive banner."),
                    CodeLine(6, "  position: BannerAdPosition.BOTTOM_CENTER, isTesting: true", "Bottom par rakho aur 'isTesting: true' dev builds mein zaroor rakho!"),
                    CodeLine(7, "});", "Banner live! Release ke waqt real Ad Unit ID env/config se daalo.")
                ),
                miniTask = MiniTask(
                    title = "Avoid AdMob Account Ban!",
                    promptHinglish = "App develop aur test karte waqt AdMob account ban hone se bachane ke liye kya use karna chahiye?",
                    brokenOrBlankSnippet = "Development testing mein hamesha _______________ use karo!",
                    options = listOf(
                        "Google ke official Test Ad Unit IDs (isTesting: true)",
                        "Apne live Ad par roz 50 baar khud click karna",
                        "AdMob ID ko delete kar dena",
                        "Sirf debug APK mein live clicks karwana"
                    ),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Ekdam smart developer! Official Test Ad Unit IDs use karne se aapka AdMob account 100% safe rehta hai.",
                    wrongFeedbackHinglish = "Apne live ads par khud click karne se account suspend hota hai — hamesha Test Ad Unit IDs use karo!"
                ),
                readAloudScript = "Lesson 4: App Monetization with AdMob and Billing. Banner, Interstitial aur Rewarded teen main ad types hote hain. Development ke dauran hamesha Google ke Test Ad Unit IDs use karo taaki account ban na ho. Digital subscriptions ke liye Play Billing aur physical goods ke liye UPI ya Razorpay use hota hai."
            )
        )
    )
}
