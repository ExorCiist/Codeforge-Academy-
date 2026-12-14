package com.example.data

object CurriculumModules4To6 {

    val module4 = AcademyModule(
        id = "mod_4",
        number = 4,
        title = "GitHub Actions & YAML Deep Dive",
        hinglishSubtitle = "CI/CD, indentation rules, on: push, jobs, ubuntu-latest & secrets",
        iconKey = "bolt",
        badgeLabel = "YAML & CI/CD",
        moduleMiniTask = ModuleCapstoneTask(
            id = "cap_mod_4",
            moduleId = "mod_4",
            title = "Module 4 Task: Write a Workflow Trigger & Runner",
            taskBriefHinglish = "Ek mini YAML workflow complete karo jo 'push' aur 'workflow_dispatch' par chale aur 'ubuntu-latest' runner use kare.",
            starterCode = "name: Build APK\non:\n  push:\n    branches: [ main ]\n  # Manual button add karo\njobs:\n  build:\n    runs-on: ",
            language = "yaml",
            requiredTokens = listOf("workflow_dispatch", "ubuntu-latest", "runs-on:"),
            hintHinglish = "`workflow_dispatch:` add karo aur `runs-on: ubuntu-latest` likho (2-space indentation dhyan rakho)!",
            solutionCode = "name: Build APK\non:\n  push:\n    branches: [ main ]\n  workflow_dispatch:\njobs:\n  build:\n    runs-on: ubuntu-latest"
        ),
        lessons = listOf(
            Lesson(
                id = "m4_l1",
                moduleId = "mod_4",
                lessonNumber = 1,
                title = "CI/CD & YAML Indentation Rules",
                durationMinutes = 4,
                summaryHinglish = "GitHub Actions ek automatic cloud factory hai. Isko instructions YAML (.yml) file mein dete hain — aur YAML ka sabse bada rule hai: exact 2 spaces ki indentation (kabhi Tab mat dabao!).",
                indianAnalogyTitle = "Automatic Roti Machine + Notebook Margin",
                indianAnalogyBody = "Jaise automatic machine mein aata daalo aur roti ready milti hai, waise hi GitHub Actions mein code push karo aur ready APK milta hai! YAML mein indentation school notebook ke margin jaisa hai — ek space bhi idhar-udhar hui toh YAML error aa jaata hai.",
                keyPoints = listOf(
                    "File path fixed hota hai: `.github/workflows/build-apk.yml`.",
                    "YAML mein parent ke neeche child lines hamesha 2 spaces aage hoti hain.",
                    "Colon (:) ke baad hamesha ek space dena zaroori hai (`runs-on: ubuntu-latest`)."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("CI/CD", "Continuous Integration/Delivery — code se automatic build banana."),
                    GlossaryTerm("Indentation", "Line ke shuru mein 2-2 spaces chhod kar hierarchy batana.")
                ),
                codeFileName = ".github/workflows/build-apk.yml",
                codeLines = listOf(
                    CodeLine(1, "name: Build CodeForge Academy APK", "GitHub ke Actions tab mein is workflow ka naam dikhega."),
                    CodeLine(2, "on:", "Parent key — iske neeche triggers 2 spaces andar honge."),
                    CodeLine(3, "  push:", "2 spaces andar: jab bhi code push hoga tab chalega."),
                    CodeLine(4, "    branches: [ main ]", "4 spaces andar: sirf 'main' branch ke liye."),
                    CodeLine(5, "  workflow_dispatch:", "2 spaces andar: GitHub par manual 'Run workflow' button dega.")
                ),
                miniTask = MiniTask(
                    title = "YAML Golden Rule",
                    promptHinglish = "YAML files mein indentation ke liye kya use karna chahiye?",
                    brokenOrBlankSnippet = "jobs:\n  build-apk:\n    runs-on: ubuntu-latest",
                    options = listOf("Spaces (2 spaces per level)", "Tab key", "Random dots", "Commas"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Bilkul sahi! YAML mein hamesha 2 spaces use karte hain, Tab key se error aa jaata hai.",
                    wrongFeedbackHinglish = "YAML Tab key ko pasand nahi karta — hamesha 2 spaces use karo!"
                ),
                readAloudScript = "Module 4, Lesson 1: CI CD and YAML Indentation. GitHub Actions ki file dot github slash workflows folder mein hoti hai aur har level par exact 2 spaces ki indentation zaroori hai."
            ),
            Lesson(
                id = "m4_l2",
                moduleId = "mod_4",
                lessonNumber = 2,
                title = "Jobs, Runners (ubuntu-latest) & Steps",
                durationMinutes = 4,
                summaryHinglish = "Har job ek fresh free Linux cloud computer (`ubuntu-latest`) par chalta hai. Uske andar `steps` line-by-line chalte hain: `uses` ready plugin chalata hai aur `run` terminal command.",
                indianAnalogyTitle = "Kiraye ka Free Cloud Computer",
                indianAnalogyBody = "Bina mehenga laptop kharide GitHub aapko free cloud computer (`ubuntu-latest`) deta hai! Aap usko steps ki list dete ho: Code download karo -> Node 20 lagao -> Java 17 lagao -> APK banao.",
                keyPoints = listOf(
                    "runs-on: ubuntu-latest — Fast, free Linux cloud machine.",
                    "uses: actions/checkout@v4 — Repo ka code machine mein laata hai.",
                    "uses: actions/setup-node@v4 (20) & setup-java@v4 (17) — Required tools install karta hai."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Runner", "GitHub ka cloud virtual machine (ubuntu-latest)."),
                    GlossaryTerm("uses vs run", "'uses' official action plugin chalata hai; 'run' shell command chalata hai.")
                ),
                codeFileName = "runner_steps.yml",
                codeLines = listOf(
                    CodeLine(1, "jobs:", "Workflow ke kaam yahan list hote hain."),
                    CodeLine(2, "  build-apk:", "Job ka naam."),
                    CodeLine(3, "    runs-on: ubuntu-latest", "Fresh Ubuntu Linux cloud runner start karo."),
                    CodeLine(4, "    steps:", "Ek ke baad ek chalne wale steps:"),
                    CodeLine(5, "      - uses: actions/checkout@v4", "Step 1: Repo code download karo."),
                    CodeLine(6, "      - uses: actions/setup-node@v4", "Step 2: Node.js 20 install karo."),
                    CodeLine(7, "        with: { node-version: '20' }", "Exact Node 20 version."),
                    CodeLine(8, "      - uses: actions/setup-java@v4", "Step 3: Android ke liye JDK 17 install karo."),
                    CodeLine(9, "        with: { distribution: 'temurin', java-version: '17' }", "Gradle builds ke liye Java 17 zaroori hai.")
                ),
                miniTask = MiniTask(
                    title = "Pick the Right Action",
                    promptHinglish = "Cloud runner par aapke repo ka code download karne ke liye pehla step kya hota hai?",
                    brokenOrBlankSnippet = "- uses: actions/________@v4",
                    options = listOf("checkout", "delete", "upload", "sleep"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Sahi! 'actions/checkout@v4' hamesha pehla step hota hai jo code download karta hai.",
                    wrongFeedbackHinglish = "Repo ka code lane ke liye 'actions/checkout@v4' use hota hai!"
                ),
                readAloudScript = "Lesson 2: Jobs, Runners and Steps. runs on ubuntu latest aapko free Linux computer deta hai. Usme checkout se code aata hai aur setup node aur setup java se tools lagte hain."
            ),
            Lesson(
                id = "m4_l3",
                moduleId = "mod_4",
                lessonNumber = 3,
                title = "Secrets & Android Manifest Permissions",
                durationMinutes = 4,
                summaryHinglish = "Passwords ya signing keys ko kabhi YAML mein direct mat likho — unhe GitHub Secrets mein lock rakho. Aur Voice Exam mic ke liye AndroidManifest.xml mein RECORD_AUDIO inject karna zaroori hai.",
                indianAnalogyTitle = "ATM PIN (Secrets) & Gate Pass (Manifest)",
                indianAnalogyBody = "Secrets aapka ATM PIN hai — Settings > Secrets mein chhupa rehta hai aur `\${{ secrets.KEY }}` se safe use hota hai. AndroidManifest.xml society ka gate pass hai — bina `RECORD_AUDIO` permission phone mic block kar deta hai!",
                keyPoints = listOf(
                    "Secrets syntax: `\${{ secrets.MY_SECRET }}` — logs mein *** ban kar chhupa rehta hai.",
                    "Voice Exam ke liye `RECORD_AUDIO` aur `INTERNET` permissions zaroori hain.",
                    "GitHub Actions mein `sed` command se permissions automatically inject ki ja sakti hain."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("GitHub Secrets", "Encrypted locker jahan API keys aur passwords safe rehte hain."),
                    GlossaryTerm("RECORD_AUDIO", "Android microphone permission Voice Exam ke liye.")
                ),
                codeFileName = "permissions_secrets.yml",
                codeLines = listOf(
                    CodeLine(1, "- name: Inject Mic & Internet Permissions", "Step jo Manifest mein zaroori permissions auto-add karega."),
                    CodeLine(2, "  run: |", "Multi-line shell commands start."),
                    CodeLine(3, "    MANIFEST=\"android/app/src/main/AndroidManifest.xml\"", "Manifest file ka exact address."),
                    CodeLine(4, "    grep -q 'RECORD_AUDIO' \"\$MANIFEST\" || \\", "Check karo kahin permission pehle se toh nahi hai?"),
                    CodeLine(5, "    sed -i 's|<manifest[^>]*>|&\\n    <uses-permission android:name=\"android.permission.RECORD_AUDIO\" />|' \"\$MANIFEST\"", "Missing hone par <manifest> ke neeche RECORD_AUDIO add kar do!"),
                    CodeLine(6, "  env: { API_TOKEN: \${{ secrets.API_TOKEN }} }", "Secrets ko safe environment variable ke roop mein pass karna.")
                ),
                miniTask = MiniTask(
                    title = "Voice Exam Permission",
                    promptHinglish = "Android phone par Microphone on karne ke liye kaunsi permission zaroori hai?",
                    brokenOrBlankSnippet = "<uses-permission android:name=\"android.permission.____________\" />",
                    options = listOf("RECORD_AUDIO", "VIBRATE", "FLASHLIGHT", "SET_ALARM"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Ekdam sahi! RECORD_AUDIO ke bina Android mic access nahi deta.",
                    wrongFeedbackHinglish = "Microphone se awaaz sunne ke liye 'RECORD_AUDIO' lagta hai!"
                ),
                readAloudScript = "Lesson 3: Secrets and Permissions. Passwords ko hamesha GitHub Secrets mein rakho. Aur Voice Exam ke liye AndroidManifest mein RECORD_AUDIO aur INTERNET permissions add karo."
            )
        )
    )

    val module5 = AcademyModule(
        id = "mod_5",
        number = 5,
        title = "Android APK Build Expert",
        hinglishSubtitle = "Capacitor + Gradle APK build, Artifacts download & debugging failures",
        iconKey = "android",
        badgeLabel = "APK Build",
        moduleMiniTask = ModuleCapstoneTask(
            id = "cap_mod_5",
            moduleId = "mod_5",
            title = "Module 5 Task: Fix the Broken APK Workflow",
            taskBriefHinglish = "Is toote hue build step ko theek karo: Node build ke baad Capacitor sync add karo, gradlew ko execute permission (`chmod +x`) do, aur `assembleDebug` chalao!",
            starterCode = "npm install\nnpm run build\n# Yahan cap sync add karo\ncd android\n# Yahan permission aur APK build command likho\n",
            language = "yaml",
            requiredTokens = listOf("npx cap sync android", "chmod +x gradlew", "./gradlew assembleDebug"),
            hintHinglish = "`npx cap sync android`, `chmod +x gradlew`, aur `./gradlew assembleDebug` teeno lines add karo!",
            solutionCode = "npm install\nnpm run build\nnpx cap sync android\ncd android\nchmod +x gradlew\n./gradlew assembleDebug"
        ),
        lessons = listOf(
            Lesson(
                id = "m5_l1",
                moduleId = "mod_5",
                lessonNumber = 1,
                title = "Capacitor + Gradle: Web to APK",
                durationMinutes = 4,
                summaryHinglish = "Web code se installable `.apk` banne ke 3 pakke steps hain: Vite se `dist/` banana, Capacitor se `android/` mein sync karna, aur Gradle se `app-debug.apk` compile karna.",
                indianAnalogyTitle = "Mixer + Mould + Baking Oven",
                indianAnalogyBody = "1) `npm run build` = Sab cheezein mix karke smooth `dist/` folder banana. 2) `npx cap sync android` = Use Android saanche mein daalna. 3) `./gradlew assembleDebug` = Oven mein bake karke installable `.apk` nikaal lena!",
                keyPoints = listOf(
                    "if [ ! -d \"android\" ]; then npx cap add android; fi — Pehli baar Android folder khud banata hai.",
                    "npx cap sync android — Latest web code ko Android assets mein copy karta hai.",
                    "./gradlew assembleDebug — Asli APK file `app-debug.apk` tayar karta hai."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("cap sync", "dist/ folder ko Android project ke saath sync karna."),
                    GlossaryTerm("assembleDebug", "Testing/install ke liye Debug APK banane ka Gradle task.")
                ),
                codeFileName = "build_apk_step.yml",
                codeLines = listOf(
                    CodeLine(1, "npm install && npm run build", "Packages download karke 'dist/' folder banata hai."),
                    CodeLine(2, "if [ ! -d \"android\" ]; then npx cap add android; fi", "Agar 'android' folder missing hai toh turant bana dega."),
                    CodeLine(3, "npx cap sync android", "'dist/' folder aur Capacitor plugins Android mein sync karta hai."),
                    CodeLine(4, "cd android && chmod +x gradlew", "android folder mein ja kar gradlew ko run permission deta hai."),
                    CodeLine(5, "./gradlew assembleDebug", "Final APK file 'android/app/build/outputs/apk/debug/app-debug.apk' banata hai!")
                ),
                miniTask = MiniTask(
                    title = "Compile the Debug APK",
                    promptHinglish = "Gradle se debug APK banane ka exact command kaunsa hai?",
                    brokenOrBlankSnippet = "./gradlew _____________",
                    options = listOf("assembleDebug", "makeHtml", "runWeb", "zipNow"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Superb! './gradlew assembleDebug' hi final APK banata hai.",
                    wrongFeedbackHinglish = "Debug APK ke liye exact task name 'assembleDebug' hota hai!"
                ),
                readAloudScript = "Module 5, Lesson 1: Capacitor and Gradle APK Build. Pehle npm run build, phir npx cap sync android, aur aakhir mein gradlew assembleDebug chala kar APK banta hai."
            ),
            Lesson(
                id = "m5_l2",
                moduleId = "mod_5",
                lessonNumber = 2,
                title = "Uploading & Downloading APK Artifacts",
                durationMinutes = 3,
                summaryHinglish = "Build khatam hote hi cloud computer delete ho jaata hai — isliye `actions/upload-artifact@v4` se APK ko GitHub ke download section mein save karna zaroori hai.",
                indianAnalogyTitle = "Takeaway Counter par Parcel Rakhna",
                indianAnalogyBody = "Kitchen mein khana ban gaya, par jab tak takeaway counter (Artifacts) par nahi rakhenge, aap ghar nahi le ja sakte! `upload-artifact@v4` aapka `CodeForge-Academy-APK` download ke liye ready rakh deta hai.",
                keyPoints = listOf(
                    "Hamesha latest `actions/upload-artifact@v4` use karo (v3 band ho chuka hai!).",
                    "name: CodeForge-Academy-APK — Download ZIP file ka naam.",
                    "Phone mein ZIP download karo, extract karo aur `.apk` tap karke install kar lo!"
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Artifact", "Workflow run ke baad GitHub par download ke liye saved output file."),
                    GlossaryTerm("upload-artifact@v4", "Official v4 action jo APK ko download link banata hai.")
                ),
                codeFileName = "upload_artifact.yml",
                codeLines = listOf(
                    CodeLine(1, "- name: Upload APK Artifact", "Workflow ka aakhiri step."),
                    CodeLine(2, "  uses: actions/upload-artifact@v4", "Official v4 uploader — purane v3 par build fail hota hai."),
                    CodeLine(3, "  with:", "Upload settings:"),
                    CodeLine(4, "    name: CodeForge-Academy-APK", "GitHub Actions summary mein isi naam se download link dikhega."),
                    CodeLine(5, "    path: android/app/build/outputs/apk/debug/app-debug.apk", "Exact APK file ka path.")
                ),
                miniTask = MiniTask(
                    title = "Artifact Version Check",
                    promptHinglish = "APK upload karne ke liye `actions/upload-artifact` ka kaunsa version use karna chahiye?",
                    brokenOrBlankSnippet = "uses: actions/upload-artifact@__",
                    options = listOf("v4", "v2", "v1", "old"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Bilkul sahi! Hamesha 'v4' use karein.",
                    wrongFeedbackHinglish = "Purane versions deprecate ho gaye hain — sahi jawab 'v4' hai!"
                ),
                readAloudScript = "Lesson 2: Uploading and Downloading Artifacts. actions slash upload artifact at v4 se aapka APK download karne ke liye GitHub Actions page par mil jaata hai."
            ),
            Lesson(
                id = "m5_l3",
                moduleId = "mod_5",
                lessonNumber = 3,
                title = "Debugging Common APK Build Failures",
                durationMinutes = 4,
                summaryHinglish = "Zyadatar APK build failures sirf 4 common galti se aate hain: galat Java version, gradlew permission denied, missing dist folder, ya wrong artifact path.",
                indianAnalogyTitle = "Mechanic ka 4-Point Check",
                indianAnalogyBody = "Scooter band ho toh mechanic pehle 4 cheezein dekhta hai (petrol, plug, battery, switch). Waise hi red APK build mein yeh 4 cheezein check karo aur 2 minute mein green kar do!",
                keyPoints = listOf(
                    "Unsupported class file / Java error -> `setup-java@v4` mein `java-version: '17'` set karo.",
                    "./gradlew: Permission denied -> `chmod +x gradlew` add karo.",
                    "Could not find web assets 'dist' -> `npx cap sync` se pehle `npm run build` chalao.",
                    "No files were found with path -> Check karo `android/app/build/...` path sahi hai ya nahi."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("chmod +x", "Linux par file ko executable permission dene ka command."),
                    GlossaryTerm("JDK 17", "Modern Android Gradle plugin ki standard Java requirement.")
                ),
                codeFileName = "common_fixes.sh",
                codeLines = listOf(
                    CodeLine(1, "# Fix 1: Java error -> java-version: '17'", "JDK 11 ya 8 par modern Gradle fail hota hai, 17 lagao."),
                    CodeLine(2, "# Fix 2: Permission denied -> chmod +x gradlew", "Linux runner par gradlew ko chalne ka haq do."),
                    CodeLine(3, "# Fix 3: Missing dist -> npm install && npm run build", "Pehle web build hoga tabhi Capacitor ko dist/ milega."),
                    CodeLine(4, "# Fix 4: Missing dependency -> check package.json", "Agar module not found aaye toh package.json mein install karo.")
                ),
                miniTask = MiniTask(
                    title = "Fix Permission Denied",
                    promptHinglish = "Error aaya: `./gradlew: Permission denied`. Kya command add karoge?",
                    brokenOrBlankSnippet = "________ gradlew && ./gradlew assembleDebug",
                    options = listOf("chmod +x", "git init", "npm start", "mkdir"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Master Fixer! 'chmod +x gradlew' is error ko turant solve karta hai.",
                    wrongFeedbackHinglish = "Execute permission dene ka Linux command 'chmod +x' hai!"
                ),
                readAloudScript = "Lesson 3: Debugging Common APK Failures. Hamesha chaar cheezein check karo: Java 17, chmod plus x gradlew, cap sync se pehle npm run build, aur sahi APK path."
            )
        )
    )

    val module6 = AcademyModule(
        id = "mod_6",
        number = 6,
        title = "AI Chat App & API Basics",
        hinglishSubtitle = "Chai-style AI apps: fetch/POST/JSON, System Prompts, Firestore & API Security",
        iconKey = "ai",
        badgeLabel = "AI Apps",
        moduleMiniTask = ModuleCapstoneTask(
            id = "cap_mod_6",
            moduleId = "mod_6",
            title = "Module 6 Task: Build an AI Chat fetch() Payload",
            taskBriefHinglish = "Ek AI chat bot ke liye `fetch()` POST request complete karo jisme `method: \"POST\"`, `JSON.stringify`, aur `systemPrompt` / `message` bheja jaye (backend proxy URL par!).",
            starterCode = "const res = await fetch(\"/api/chat\", {\n  method: \"POST\",\n  headers: { \"Content-Type\": \"application/json\" },\n  body: /* JSON.stringify mein systemPrompt aur message bhejo */\n});",
            language = "json",
            requiredTokens = listOf("POST", "JSON.stringify", "systemPrompt", "message"),
            hintHinglish = "`body: JSON.stringify({ systemPrompt: \"Friendly Hinglish tutor\", message: \"Hi\" })` likho!",
            solutionCode = "const res = await fetch(\"/api/chat\", {\n  method: \"POST\",\n  headers: { \"Content-Type\": \"application/json\" },\n  body: JSON.stringify({ systemPrompt: \"Friendly Hinglish tutor\", message: \"Hi\" })\n});"
        ),
        lessons = listOf(
            Lesson(
                id = "m6_l1",
                moduleId = "mod_6",
                lessonNumber = 1,
                title = "How AI APIs Work (fetch, POST, JSON, async/await)",
                durationMinutes = 4,
                summaryHinglish = "AI chat app mein jab aap message bhejte ho, toh app `fetch()` ke zariye ek `POST` request aur `JSON` body server ko bhejta hai, aur `async/await` se AI ke reply ka intezaar karta hai.",
                indianAnalogyTitle = "Restaurant Order Slip (POST + JSON)",
                indianAnalogyBody = "`fetch()` waiter hai jo aapka order kitchen (AI Server) tak le jaata hai! `POST` ka matlab hai aap kuch data (user ka message) bhej rahe ho. `JSON` us order slip ka saaf format hai (`{ \"message\": \"Hello\" }`). Aur `await` ka matlab hai jab tak chef reply bana raha hai, tab tak shanti se rukna (bina app hang kiye!).",
                keyPoints = listOf(
                    "fetch(url, options): Internet par server se data mangwana ya bhejna.",
                    "method: 'POST': Jab hum user ka chat message server ko bhejte hain.",
                    "JSON.stringify({...}): JavaScript object ko text packet mein badalna taaki network par ja sake.",
                    "async / await: Server ka reply aane mein 1-2 second lagte hain — await bina app freeze kiye wait karta hai."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("API", "App aur AI Server ke beech baat karne ka bridge/counter."),
                    GlossaryTerm("POST + JSON", "Structured data packet server ko bhejne ka standard tarika."),
                    GlossaryTerm("async / await", "Slow network kaam (AI reply) ka bina screen jam kiye intezaar karna.")
                ),
                codeFileName = "sendChatMessage.ts",
                codeLines = listOf(
                    CodeLine(1, "async function askAI(userText: string) {", "'async' batata hai ki is function mein wait (await) hoga."),
                    CodeLine(2, "  const response = await fetch(\"/api/chat\", {", "'fetch()' hamare safe backend proxy par request bhej raha hai."),
                    CodeLine(3, "    method: \"POST\",", "POST matlab hum naya chat message server ko bhej rahe hain."),
                    CodeLine(4, "    headers: { \"Content-Type\": \"application/json\" },", "Server ko bata rahe hain ki body JSON format mein hai."),
                    CodeLine(5, "    body: JSON.stringify({ message: userText })", "User ke text ko JSON string mein pack karke bheja."),
                    CodeLine(6, "  });", "Fetch call complete."),
                    CodeLine(7, "  const data = await response.json();", "Server se aaye reply ko wapas usable JS object mein badla."),
                    CodeLine(8, "  return data.reply;", "AI ka jawab screen par dikhane ke liye return kar diya!")
                ),
                executionTrace = ExecutionTrace(
                    title = "Trace: AI Chat Message Lifecycle",
                    codeLines = listOf(
                        "const body = JSON.stringify({ message: \"Hi\" });",
                        "const res = await fetch(\"/api/chat\", { method: \"POST\", body });",
                        "const data = await res.json();",
                        "return data.reply;"
                    ),
                    steps = listOf(
                        TraceStep(0, mapOf("body" to "{\"message\":\"Hi\"}"), "", "User message JSON packet mein pack hua."),
                        TraceStep(1, mapOf("status" to "200 OK", "loading" to "waiting..."), "Sending POST /api/chat...", "fetch() ne POST request bheji aur reply ka wait kiya."),
                        TraceStep(2, mapOf("data.reply" to "\"Namaste! Kaise ho?\""), "JSON parsed", "Server se aaya JSON reply object mein convert hua."),
                        TraceStep(3, mapOf("chatBubble" to "\"Namaste! Kaise ho?\""), "AI: Namaste! Kaise ho?", "AI ka reply chat screen par turant dikh gaya!")
                    )
                ),
                miniTask = MiniTask(
                    title = "Pack JSON for AI Server",
                    promptHinglish = "JavaScript object ko JSON text bana kar `fetch` body mein bhejne ke liye kya use karte hain?",
                    brokenOrBlankSnippet = "body: ____.stringify({ message: \"Hello\" })",
                    options = listOf("JSON", "HTML", "CSS", "APK"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Ekdam sahi! 'JSON.stringify()' data ko server ke samajhne layak text mein badalta hai.",
                    wrongFeedbackHinglish = "Data ko JSON text mein badalne ke liye 'JSON.stringify' lagta hai!"
                ),
                readAloudScript = "Module 6, Lesson 1: How AI APIs work. fetch ka kaam server se data mangwana ya bhejna hota hai. POST request aur JSON body mein hum user ka message bhejte hain aur async await se AI ke reply ka intezaar karte hain."
            ),
            Lesson(
                id = "m6_l2",
                moduleId = "mod_6",
                lessonNumber = 2,
                title = "System Prompts & Character Personality",
                durationMinutes = 4,
                summaryHinglish = "Chai-style character chat apps mein har AI dost alag style mein kyun baat karta hai? Iska raaz hota hai 'System Prompt' — jo AI ko batata hai use kaun banna hai aur kaise bolna hai!",
                indianAnalogyTitle = "Actor ko Film ki Script aur Role Dena",
                indianAnalogyBody = "Ek hi actor kabhi funny dost banta hai aur kabhi strict teacher — kyunki director use alag 'Character Brief' deta hai! System Prompt bilkul wahi director ka secret brief hai jo har chat se pehle AI ko chupchaap diya jaata hai.",
                keyPoints = listOf(
                    "System Prompt user ko nahi dikhta, par AI ka tone, bhasha (Hinglish) aur rules fix karta hai.",
                    "Messages array mein 3 roles hote hain: `system` (character rules), `user` (aap), `assistant` (AI).",
                    "Memory dene ke liye pichhle 6-10 messages bhi array mein saath bhejne padte hain!"
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("System Prompt", "AI ka hidden role, personality aur safety rules."),
                    GlossaryTerm("Context Window", "AI pichhle kitne messages yaad rakh sakta hai uski limit.")
                ),
                codeFileName = "characterPrompt.json",
                codeLines = listOf(
                    CodeLine(1, "{", "AI chat payload start."),
                    CodeLine(2, "  \"system\": \"You are Aarav, a warm Hinglish coding mentor. Keep replies short & friendly.\",", "Yeh System Prompt character ka naam, tone aur Hinglish style set karta hai!"),
                    CodeLine(3, "  \"messages\": [", "Conversation history ki list taaki AI pichhli baat yaad rakhe:"),
                    CodeLine(4, "    { \"role\": \"user\", \"content\": \"Bhai YAML kya hota hai?\" },", "User ka pichhla sawal."),
                    CodeLine(5, "    { \"role\": \"assistant\", \"content\": \"YAML ek simple recipe file hai!\" }", "AI ka pichhla jawab — isse chat natural lagti hai."),
                    CodeLine(6, "  ]", "Messages list band."),
                    CodeLine(7, "}", "Payload khatam.")
                ),
                miniTask = MiniTask(
                    title = "Set Character Behavior",
                    promptHinglish = "AI character ki personality aur Hinglish bolne ka rule kis field mein likhte hain?",
                    brokenOrBlankSnippet = "Character personality rule = ________ Prompt",
                    options = listOf("System", "Battery", "Folder", "Gradle"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Sahi pakde! 'System Prompt' hi AI character ka tone, style aur rules decide karta hai.",
                    wrongFeedbackHinglish = "Hidden character rules hamesha 'System Prompt' mein diye jaate hain!"
                ),
                readAloudScript = "Lesson 2: System Prompts and Character Personality. System Prompt film ke director ki script jaisa hota hai jo AI ko batata hai ki use kaunsa character play karna hai aur kis style mein reply dena hai."
            ),
            Lesson(
                id = "m6_l3",
                moduleId = "mod_6",
                lessonNumber = 3,
                title = "Saving Chat History (Firebase / Firestore Basics)",
                durationMinutes = 4,
                summaryHinglish = "Agar app band karne par purani chat gayab ho jaye toh maza nahi aayega! Cloud database jaise Firebase Firestore aapke chats ko Collections aur Documents mein safe save karta hai.",
                indianAnalogyTitle = "Register (Collection) aur Pages (Documents)",
                indianAnalogyBody = "Firestore ek almirah jaisa hai: `users` aur `messages` alag-alag Registers (Collections) hain. Har ek message us register ka ek Page (Document) hai jisme `text`, `sender` ('user' ya 'ai'), aur `createdAt` time likha hota hai!",
                keyPoints = listOf(
                    "Collection = Folder/Register (jaise `chats/{chatId}/messages`).",
                    "Document = Ek single JSON record (jaise ek chat message + timestamp).",
                    "Security Rules: Hamesha check lagao `request.auth.uid == userId` taaki koi doosre ki private chat na padh sake!"
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Firestore", "Google ka real-time cloud database (Collections & Documents)."),
                    GlossaryTerm("Document", "JSON object jisme ek message ya user profile save hoti hai.")
                ),
                codeFileName = "firestoreChat.ts",
                codeLines = listOf(
                    CodeLine(1, "// Path: users/{userId}/chats/{chatId}/messages", "Har user ka apna alag private folder structure."),
                    CodeLine(2, "const newMessage = {", "Save hone wala ek message document:"),
                    CodeLine(3, "  sender: \"user\",", "Batata hai message user ne bheja ya AI ne."),
                    CodeLine(4, "  text: \"Kal kya padhna hai?\",", "Asli message ka text."),
                    CodeLine(5, "  createdAt: Date.now()", "Exact time taaki messages sahi order mein dikhein."),
                    CodeLine(6, "};", "Document tayar — ise addDoc() se cloud mein save kar sakte hain.")
                ),
                miniTask = MiniTask(
                    title = "Keep Chats in Order",
                    promptHinglish = "Chat messages ko sahi time order (purane se naye) mein dikhane ke liye har message mein kya save karna zaroori hai?",
                    brokenOrBlankSnippet = "{ sender: \"ai\", text: \"Hi\", _________: Date.now() }",
                    options = listOf("createdAt", "color", "battery", "icon"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Bahut badhiya! Timestamp ('createdAt') se messages hamesha sahi order mein sort hote hain.",
                    wrongFeedbackHinglish = "Sahi order ke liye har message ka time ('createdAt') save karna zaroori hai!"
                ),
                readAloudScript = "Lesson 3: Saving Chat History with Firestore Basics. Firestore mein Collections register ki tarah aur Documents uske pages ki tarah hote hain. Har message mein sender, text aur createdAt time save karte hain."
            ),
            Lesson(
                id = "m6_l4",
                moduleId = "mod_6",
                lessonNumber = 4,
                title = "API Key Security, Backend Proxy & Daily Limits",
                durationMinutes = 4,
                summaryHinglish = "Sabse zaroori security lesson: AI API key kabhi bhi React/APK frontend code mein mat daalo! Hamesha ek backend proxy server rakho aur har user par daily message limit lagao.",
                indianAnalogyTitle = "Bank Locker + Daily ATM Withdrawal Limit",
                indianAnalogyBody = "Frontend APK har user ke phone mein hota hai — koi bhi APK khol kar (decompile karke) usme likhi API key chura sakta hai aur lakhon ka bill bana dega! Isliye API key ko Backend Proxy (Bank Locker) mein rakho, aur har user ko roz ke 30-50 messages ki limit (ATM daily limit) do!",
                keyPoints = listOf(
                    "NEVER put `sk-...` or Gemini/OpenAI API keys inside React `src/` or APK files!",
                    "Correct Architecture: Android App -> Your Backend Proxy (Cloud Function / Vercel / Firebase AI Logic) -> AI Model.",
                    "Daily Message Limit (Rate Limiting): Har user ka `dailyCount` server par check karo taaki spam aur bada bill na aaye."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Backend Proxy", "Beech ka safe server jo API key chhupa kar AI ko call karta hai."),
                    GlossaryTerm("Rate Limit", "Ek user roz kitne max messages bhej sakta hai uski suraksha limit.")
                ),
                codeFileName = "api_chat_proxy.ts",
                codeLines = listOf(
                    CodeLine(1, "// Backend Serverless Function (Safe Server - Phone par nahi!)", "Yeh code server par chalta hai, user ise dekh nahi sakta."),
                    CodeLine(2, "const apiKey = process.env.AI_API_KEY;", "Secret key server ke safe environment locker se aati hai."),
                    CodeLine(3, "if (user.todayMessages >= 30) {", "Check karo: kya user ne aaj ke 30 free messages use kar liye?"),
                    CodeLine(4, "  return res.status(429).json({ error: \"Daily limit reached!\" });", "HTTP 429 = Too Many Requests! Isse aapka bill safe rehta hai."),
                    CodeLine(5, "}", "Limit check pass!"),
                    CodeLine(6, "const reply = await callAiModel(apiKey, req.body.message);", "Ab server chupchaap API key laga kar AI se jawab laata hai."),
                    CodeLine(7, "return res.json({ reply });", "Sirf AI ka reply user ke phone par wapas bheja jaata hai!")
                ),
                miniTask = MiniTask(
                    title = "Protect Your Wallet!",
                    promptHinglish = "Paid AI API key ko kahan rakhna sabse safe hota hai?",
                    brokenOrBlankSnippet = "Safe place for AI_API_KEY = _______________",
                    options = listOf(
                        "Backend Proxy / Serverless env variable",
                        "React App.tsx file mein directly",
                        "Public GitHub README mein",
                        "App ke footer text mein"
                    ),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "100% Pro Security! API key hamesha backend proxy ke environment variables mein honi chahiye, frontend APK mein kabhi nahi!",
                    wrongFeedbackHinglish = "Dhyan do: Frontend code ya public repo se koi bhi key chura sakta hai — hamesha Backend Proxy env variable use karo!"
                ),
                readAloudScript = "Lesson 4: API Key Security and Daily Limits. Kabhi bhi apni AI API key React ya APK code mein mat likho. Hamesha ek backend proxy server use karo aur har user par daily message limit lagao taaki bill safe rahe."
            )
        )
    )

    val allModules: List<AcademyModule> = listOf(
        CurriculumModules1To3.module1,
        CurriculumModules1To3.module2,
        CurriculumModules1To3.module3,
        module4,
        module5,
        module6,
        CurriculumModules7To8.module7,
        CurriculumModules7To8.module8
    )

    val allLessons: List<Lesson> = allModules.flatMap { it.lessons }

    fun findLessonById(lessonId: String): Lesson? = allLessons.find { it.id == lessonId }

    fun findModuleById(moduleId: String): AcademyModule? = allModules.find { it.id == moduleId }

    fun findNextLesson(currentLessonId: String): Lesson? {
        val index = allLessons.indexOfFirst { it.id == currentLessonId }
        return if (index >= 0 && index + 1 < allLessons.size) allLessons[index + 1] else null
    }
}
