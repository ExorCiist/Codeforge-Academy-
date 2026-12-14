package com.example.data

object PracticeLabData {

    val quickSymbols: List<String> = listOf("{", "}", "(", ")", "=>", ":", "-", ";", "\"", "  ")

    val predictChallenges: List<PredictChallenge> = listOf(
        PredictChallenge(
            id = "pred_1",
            category = "JavaScript",
            title = "Variable Update & Condition",
            codeSnippet = """
let xp = 40;
xp = xp + 25;
if (xp >= 60) {
  console.log("Level Up!");
} else {
  console.log("Keep Going");
}
            """.trimIndent(),
            questionHinglish = "Run hone par console mein kya print hoga? Pehle guess karo!",
            options = listOf("Level Up!", "Keep Going", "40", "Error aayega"),
            correctOptionIndex = 0,
            actualOutput = "Level Up!",
            explanationHinglish = "xp pehle 40 tha, phir 40 + 25 = 65 ho gaya. Kyunki 65 >= 60 TRUE hai, isliye 'Level Up!' print hua!"
        ),
        PredictChallenge(
            id = "pred_2",
            category = "GitHub YAML",
            title = "Will This Workflow Pass or Fail?",
            codeSnippet = """
jobs:
  build-apk:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - run: npx cap sync android
      - run: npm run build
            """.trimIndent(),
            questionHinglish = "Kya yeh GitHub Actions workflow PASS hoga ya FAIL?",
            options = listOf(
                "FAIL — 'npm run build' pehle chalna chahiye tha!",
                "PASS — bilkul perfect chalega",
                "PASS — APK upload ho jayega",
                "FAIL — ubuntu-latest galat hai"
            ),
            correctOptionIndex = 0,
            actualOutput = "FAIL: Could not find web assets directory 'dist'",
            explanationHinglish = "'npx cap sync android' ko 'dist/' folder chahiye hota hai, jo 'npm run build' ke baad banta hai! Isliye 'npm install && npm run build' hamesha sync se PEHLE aata hai."
        ),
        PredictChallenge(
            id = "pred_3",
            category = "JavaScript",
            title = "For Loop Total Sum",
            codeSnippet = """
let total = 0;
for (let i = 1; i <= 3; i++) {
  total = total + i;
}
console.log(total);
            """.trimIndent(),
            questionHinglish = "Loop 3 baar chalne ke baad 'total' ki final value kya hogi?",
            options = listOf("6", "3", "123", "0"),
            correctOptionIndex = 0,
            actualOutput = "6",
            explanationHinglish = "Step 1: 0+1 = 1. Step 2: 1+2 = 3. Step 3: 3+3 = 6! Loop khatam hone par 6 print hoga."
        ),
        PredictChallenge(
            id = "pred_4",
            category = "GitHub YAML",
            title = "Java Version Compatibility Check",
            codeSnippet = """
- name: Setup Java
  uses: actions/setup-java@v4
  with:
    distribution: 'temurin'
    java-version: '11'
- run: cd android && ./gradlew assembleDebug
            """.trimIndent(),
            questionHinglish = "Capacitor 6 / Android Gradle 8 ke saath yeh build PASS hoga ya FAIL?",
            options = listOf(
                "FAIL — Modern Android Gradle ko Java 17 chahiye!",
                "PASS — Java 11 kaafi hai",
                "PASS — Gradle khud Java skip kar dega",
                "FAIL — temurin galat naam hai"
            ),
            correctOptionIndex = 0,
            actualOutput = "FAIL: Android Gradle plugin requires Java 17 to run.",
            explanationHinglish = "Modern Android builds ke liye JDK 17 zaroori hai! Bas `java-version: '17'` karte hi build green ho jayega."
        ),
        PredictChallenge(
            id = "pred_5",
            category = "AI & APIs",
            title = "Daily Rate Limit Proxy Check",
            codeSnippet = """
const dailyLimit = 30;
let userMsgs = 30;
if (userMsgs >= dailyLimit) {
  console.log("429: Limit Reached");
} else {
  console.log("200: AI Reply Sent");
}
            """.trimIndent(),
            questionHinglish = "Jab user 30 messages bhej chuka ho, toh 31st request par kya output aayega?",
            options = listOf("429: Limit Reached", "200: AI Reply Sent", "30", "Nothing"),
            correctOptionIndex = 0,
            actualOutput = "429: Limit Reached",
            explanationHinglish = "30 >= 30 TRUE hai! Backend proxy HTTP 429 bhej kar spam aur aapka AI API bill bacha leta hai."
        )
    )

    val playgroundStarters: List<PlaygroundStarter> = listOf(
        PlaygroundStarter(
            id = "pg_js",
            title = "JS Logic",
            mode = "js",
            descriptionHinglish = "Variables, math aur console.log edit karke Run dabao!",
            starterCode = """
let name = "CodeForge";
let xp = 120;
let bonus = 50;
let total = xp + bonus;
console.log("Welcome " + name);
console.log("Total XP: " + total);
            """.trimIndent()
        ),
        PlaygroundStarter(
            id = "pg_yaml",
            title = "YAML APK",
            mode = "yaml",
            descriptionHinglish = "YAML workflow syntax, 2-space indentation aur required keys validate karo!",
            starterCode = """
name: Build CodeForge APK
on:
  push:
    branches: [ main ]
  workflow_dispatch:
jobs:
  build-apk:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - run: npm install && npm run build
      - run: npx cap sync android
      - run: cd android && chmod +x gradlew && ./gradlew assembleDebug
            """.trimIndent()
        ),
        PlaygroundStarter(
            id = "pg_html",
            title = "HTML UI",
            mode = "html",
            descriptionHinglish = "HTML tags edit karo aur check karo sab tags sahi se band (close) hain ya nahi!",
            starterCode = """
<div class="card">
  <h1>CodeForge Academy</h1>
  <p>Zero se APK & AI Apps seekho!</p>
  <button>Start Learning</button>
</div>
            """.trimIndent()
        ),
        PlaygroundStarter(
            id = "pg_json",
            title = "AI Payload",
            mode = "json",
            descriptionHinglish = "Chai-style AI chat bot ke liye valid JSON request body likho aur validate karo!",
            starterCode = """
{
  "model": "gemini-chat",
  "systemPrompt": "You are a friendly Hinglish coding tutor.",
  "message": "Bhai GitHub Actions kaise kaam karta hai?",
  "maxTokens": 250
}
            """.trimIndent()
        )
    )

    val labExecutionTraces: List<ExecutionTrace> = listOf(
        ExecutionTrace(
            title = "JS Loop Tracer: 3 Lessons ka XP",
            codeLines = listOf(
                "let xp = 0;",
                "for (let lesson = 1; lesson <= 3; lesson++) {",
                "  xp = xp + 50;",
                "  console.log(\"Lesson \" + lesson + \": \" + xp);",
                "}"
            ),
            steps = listOf(
                TraceStep(0, mapOf("xp" to "0"), "", "Shuruat mein xp = 0 set hua."),
                TraceStep(1, mapOf("xp" to "0", "lesson" to "1"), "", "Loop Round 1: lesson = 1 (1 <= 3 true hai)."),
                TraceStep(2, mapOf("xp" to "50", "lesson" to "1"), "", "xp mein 50 joda -> ab xp = 50."),
                TraceStep(3, mapOf("xp" to "50", "lesson" to "1"), "Lesson 1: 50", "Console par Lesson 1 print hua."),
                TraceStep(1, mapOf("xp" to "50", "lesson" to "2"), "Lesson 1: 50", "Loop Round 2: lesson badh kar 2 hua."),
                TraceStep(2, mapOf("xp" to "100", "lesson" to "2"), "Lesson 1: 50", "xp = 50 + 50 = 100!"),
                TraceStep(3, mapOf("xp" to "100", "lesson" to "2"), "Lesson 1: 50\nLesson 2: 100", "Round 2 print hua."),
                TraceStep(1, mapOf("xp" to "100", "lesson" to "3"), "Lesson 1: 50\nLesson 2: 100", "Loop Round 3: lesson = 3 (aakhiri round!)."),
                TraceStep(2, mapOf("xp" to "150", "lesson" to "3"), "Lesson 1: 50\nLesson 2: 100", "xp = 100 + 50 = 150!"),
                TraceStep(3, mapOf("xp" to "150", "lesson" to "3"), "Lesson 1: 50\nLesson 2: 100\nLesson 3: 150", "All 3 rounds done! Total XP = 150.")
            )
        ),
        ExecutionTrace(
            title = "AI Proxy Tracer: Safe Chat Request",
            codeLines = listOf(
                "const key = process.env.AI_KEY;",
                "if (todayMsgs >= 30) return 429;",
                "const aiRes = await callModel(key, prompt);",
                "todayMsgs = todayMsgs + 1;",
                "return { status: 200, reply: aiRes };"
            ),
            steps = listOf(
                TraceStep(0, mapOf("key" to "\"***HIDDEN***\"", "todayMsgs" to "12"), "", "Backend proxy ne secret key safely env se padhi."),
                TraceStep(1, mapOf("todayMsgs" to "12", "limitCheck" to "PASS (12 < 30)"), "", "Daily limit check pass hua!"),
                TraceStep(2, mapOf("aiRes" to "\"Namaste! Main ready hoon\""), "Calling AI server...", "Server ne AI model ko call karke jawab mangwaya."),
                TraceStep(3, mapOf("todayMsgs" to "13", "aiRes" to "\"Namaste! Main ready hoon\""), "Usage saved", "User ka aaj ka counter 12 se 13 update hua."),
                TraceStep(4, mapOf("status" to "200 OK"), "Reply sent to Android App!", "Sirf reply phone par bheja — API key 100% safe rahi!")
            )
        )
    )

    val errorLogChallenges: List<ErrorLogChallenge> = listOf(
        ErrorLogChallenge(
            id = "err_1",
            title = "Case #1: Gradle Permission Failure",
            contextHinglish = "GitHub Actions par Android APK build achanak fail ho gaya. Neeche log mein exact error line par TAP karo!",
            logLines = listOf(
                "Run cd android && ./gradlew assembleDebug",
                "shell: /usr/bin/bash -e {0}",
                "env: JAVA_HOME: /opt/hostedtoolcache/Java_Temurin-Hotspot_jdk/17",
                "/home/runner/work/_temp/run.sh: line 1: ./gradlew: Permission denied",
                "Error: Process completed with exit code 126."
            ),
            errorLineIndex = 3,
            reasonOptions = listOf(
                "gradlew file ko Linux par execute permission nahi mili -> 'chmod +x gradlew' add karo",
                "Java 17 galat version hai",
                "Internet band ho gaya tha",
                "package.json file delete ho gayi"
            ),
            correctReasonIndex = 0,
            fixExplanationHinglish = "Bilkul sahi pakda! Line 4 mein './gradlew: Permission denied' likha hai. Bas './gradlew' se pehle 'chmod +x gradlew' add karte hi yeh error gayab ho jayega!"
        ),
        ErrorLogChallenge(
            id = "err_2",
            title = "Case #2: Missing Capacitor Web Build",
            contextHinglish = "Capacitor sync step red ho gaya! Exact galat line par TAP karo aur wajah chuno.",
            logLines = listOf(
                "Run npx cap sync android",
                "✔ Copying web assets from dist to android/app/src/main/assets/public",
                "[error] Could not find the web assets directory: ./dist",
                "Please create it and make sure it has an index.html file.",
                "Error: Process completed with exit code 1."
            ),
            errorLineIndex = 2,
            reasonOptions = listOf(
                "cap sync se pehle 'npm run build' nahi chala, isliye 'dist' folder nahi bana",
                "Android phone connect nahi hai",
                "RECORD_AUDIO permission missing hai",
                "GitHub Secrets galat hai"
            ),
            correctReasonIndex = 0,
            fixExplanationHinglish = "Shabaash! Line 3 saaf bol rahi hai './dist' nahi mila — kyunki Vite build ('npm run build') cap sync se pehle chalna zaroori hai!"
        ),
        ErrorLogChallenge(
            id = "err_3",
            title = "Case #3: Java Version Mismatch",
            contextHinglish = "Gradle compile fail ho gaya. Log padho aur exact error line par TAP karo!",
            logLines = listOf(
                "> Configure project :app",
                "FAILURE: Build failed with an exception.",
                "* What went wrong:",
                "Android Gradle plugin requires Java 17 to run. You are currently using Java 11.",
                "BUILD FAILED in 6s"
            ),
            errorLineIndex = 3,
            reasonOptions = listOf(
                "Workflow mein Java 11 set hai — actions/setup-java@v4 mein java-version: '17' karo",
                "Node.js 20 install nahi hai",
                "YAML file mein comment galat hai",
                "APK ka naam galat hai"
            ),
            correctReasonIndex = 0,
            fixExplanationHinglish = "Superb! Line 4 mein seedha likha hai 'requires Java 17 ... currently using Java 11'. Setup-java mein '17' lagate hi build pass!"
        ),
        ErrorLogChallenge(
            id = "err_4",
            title = "Case #4: AI API Unauthorized Error",
            contextHinglish = "AI Chat Bot ka backend proxy error de raha hai. Asli error line par TAP karo!",
            logLines = listOf(
                "POST /api/chat -> Forwarding to AI Model...",
                "Headers: Content-Type: application/json",
                "Response Status: 401 Unauthorized - Invalid or missing API key",
                "Proxy returning fallback error to client",
                "Request finished in 320ms"
            ),
            errorLineIndex = 2,
            reasonOptions = listOf(
                "Backend server ke environment variable (AI_API_KEY) mein key missing ya galat hai",
                "HTML tag close nahi hua",
                "AndroidManifest mein INTERNET missing hai",
                "User ka battery low hai"
            ),
            correctReasonIndex = 0,
            fixExplanationHinglish = "Ekdam pro! HTTP 401 Unauthorized ka matlab hota hai API key missing ya galat hai — apne backend server ke Secrets/env panel mein key check karo!"
        ),
        ErrorLogChallenge(
            id = "err_5",
            title = "Case #5: React White-Screen Crash (Mod 7)",
            contextHinglish = "APK install ho gaya par phone par open karte hi White Screen aa rahi hai! Browser DevTools Console log mein exact crash line par TAP karo.",
            logLines = listOf(
                "[Capacitor] WebView loaded index.html in 140ms",
                "GET https://localhost/assets/index.js 200 OK",
                "Uncaught TypeError: Cannot read properties of undefined (reading 'name')",
                "    at ProfileCard (ProfileScreen.tsx:19:28)",
                "React will try to recreate this component tree from scratch..."
            ),
            errorLineIndex = 2,
            reasonOptions = listOf(
                "user/profile abhi undefined tha par code ne direct '.name' padha -> 'user?.name' optional chaining lagao",
                "Java JDK 17 missing hai",
                "Play Store account ban ho gaya",
                "APK debug signed nahi hai"
            ),
            correctReasonIndex = 0,
            fixExplanationHinglish = "Bilkul sahi pakda! Line 3 ka `TypeError` white screen ki sabse common wajah hai. `profile?.name ?? \"Guest\"` lagate hi crash hamesha ke liye ruk jayega!"
        ),
        ErrorLogChallenge(
            id = "err_6",
            title = "Case #6: Gradle Keystore Signing Error (Mod 7)",
            contextHinglish = "Release APK build GitHub Actions par fail ho gaya! Exact signing error line par TAP karo aur fix chuno.",
            logLines = listOf(
                "> Task :app:assembleRelease",
                "> Task :app:validateSigningRelease FAILED",
                "FAILURE: Build failed with an exception.",
                "Execution failed for task ':app:validateSigningRelease': Keystore file 'android/app/release.jks' not found for signing config 'release'.",
                "BUILD FAILED in 14s"
            ),
            errorLineIndex = 3,
            reasonOptions = listOf(
                "Workflow mein Base64 Secret ('KEYSTORE_BASE64') ko decode karke 'release.jks' file nahi banayi gayi",
                "React Router install nahi hua",
                "CSS mein overflow-x missing hai",
                "Node.js version 20 galat hai"
            ),
            correctReasonIndex = 0,
            fixExplanationHinglish = "Shabaash! Release signing ke liye GitHub Secret `KEYSTORE_BASE64` ko `base64 -d > android/app/release.jks` se decode karna zaroori hota hai!"
        ),
        ErrorLogChallenge(
            id = "err_7",
            title = "Case #7: Capacitor Plugin Not Synced (Mod 8)",
            contextHinglish = "Aapne `@capacitor/camera` install kiya par Android phone par button dabate hi error aa gaya! Exact error line par TAP karo.",
            logLines = listOf(
                "[App] User tapped 'Upload Profile Photo'",
                "Calling Camera.getPhoto({ quality: 80 })",
                "CapacitorException: Error: \"Camera\" plugin is not implemented on android",
                "    at CameraWeb.getPhoto (index.js:44)",
                "Tip: Check native Android project setup"
            ),
            errorLineIndex = 2,
            reasonOptions = listOf(
                "Plugin install karne ke baad 'npx cap sync android' nahi chalaya (ya AndroidManifest permission missing hai)",
                "Firestore Test Mode band ho gaya",
                "Keystore password galat hai",
                "Banner Ad ID galat hai"
            ),
            correctReasonIndex = 0,
            fixExplanationHinglish = "Ekdam sahi! Har naya Capacitor plugin install karne ke baad `npx cap sync android` chalana mandatory hai taaki native Android bridge jud sake!"
        ),
        ErrorLogChallenge(
            id = "err_8",
            title = "Case #8: Firestore Permission Denied (Mod 8)",
            contextHinglish = "User ne chat message save karne ki koshish ki par database ne block kar diya! Asli error line par TAP karo.",
            logLines = listOf(
                "[ChatScreen] Sending message to /users/u_101/chats/c_1",
                "Firestore SDK: Writing document payload...",
                "FirebaseError: [code=permission-denied]: Missing or insufficient permissions.",
                "Write operation rolled back locally",
                "Auth state: currentUser = null"
            ),
            errorLineIndex = 2,
            reasonOptions = listOf(
                "User logged-in nahi hai (currentUser = null) ya Firestore Security Rules mein 'request.auth.uid == userId' fail ho gaya",
                "Vite base path './' galat hai",
                "gradlew ko chmod +x nahi mila",
                "AdMob test banner load nahi hua"
            ),
            correctReasonIndex = 0,
            fixExplanationHinglish = "Superb! Line 3 ka `permission-denied` + Line 5 ka `currentUser = null` bata raha hai ki user bina login kiye protected Firestore folder mein write kar raha tha!"
        )
    )

    val indentationExercises: List<IndentationExercise> = listOf(
        IndentationExercise(
            id = "indent_1",
            title = "Fix YAML Indentation (2-Space Rule)",
            instructionHinglish = "Har line ke aage +2 / -2 buttons dabao taaki GitHub Actions YAML ki 2-space hierarchy bilkul sahi ho jaye!",
            lines = listOf(
                IndentationLine("on:", initialSpaces = 0, expectedSpaces = 0),
                IndentationLine("push:", initialSpaces = 0, expectedSpaces = 2),
                IndentationLine("branches: [ main ]", initialSpaces = 2, expectedSpaces = 4),
                IndentationLine("workflow_dispatch:", initialSpaces = 4, expectedSpaces = 2)
            ),
            explanationHinglish = "Perfect! 'on:' 0 spaces par, uske children 'push:' aur 'workflow_dispatch:' 2 spaces par, aur 'push:' ka child 'branches:' 4 spaces par hota hai!"
        ),
        IndentationExercise(
            id = "indent_2",
            title = "Fix Jobs & Runner Indentation",
            instructionHinglish = "'jobs:', 'build-apk:', 'runs-on:' aur 'steps:' ko sahi 2-space level par set karo!",
            lines = listOf(
                IndentationLine("jobs:", initialSpaces = 0, expectedSpaces = 0),
                IndentationLine("build-apk:", initialSpaces = 4, expectedSpaces = 2),
                IndentationLine("runs-on: ubuntu-latest", initialSpaces = 2, expectedSpaces = 4),
                IndentationLine("steps:", initialSpaces = 0, expectedSpaces = 4)
            ),
            explanationHinglish = "Zabardast! jobs (0) -> build-apk (2) -> runs-on & steps (4). Ab YAML parser bina kisi syntax error ke chalega!"
        )
    )

    val sequenceExercises: List<SequenceExercise> = listOf(
        SequenceExercise(
            id = "seq_1",
            title = "Reorder Android Capacitor APK Steps",
            instructionHinglish = "Up / Down arrows se in 5 steps ko sahi order mein lagao jisse bina fail hue APK ban sake!",
            initialSteps = listOf(
                "5. Upload app-debug.apk Artifact",
                "2. npm install && npm run build",
                "4. cd android && ./gradlew assembleDebug",
                "1. actions/checkout@v4 (Code download)",
                "3. npx cap sync android"
            ),
            correctOrder = listOf(
                "1. actions/checkout@v4 (Code download)",
                "2. npm install && npm run build",
                "3. npx cap sync android",
                "4. cd android && ./gradlew assembleDebug",
                "5. Upload app-debug.apk Artifact"
            ),
            explanationHinglish = "Ekdam sahi pipeline! Pehle code checkout -> web build (dist/) -> Capacitor sync -> Gradle APK compile -> Artifact upload!"
        ),
        SequenceExercise(
            id = "seq_2",
            title = "Reorder AI Chat Request Flow",
            instructionHinglish = "Ek secure Chai-style AI Chat app mein message bhejne ka sahi sequence set karo!",
            initialSteps = listOf(
                "3. Backend Proxy checks Daily Limit & adds Secret API Key",
                "1. User types message in Android App",
                "4. AI reply comes back & saves to Firestore",
                "2. App sends fetch() POST JSON to /api/chat"
            ),
            correctOrder = listOf(
                "1. User types message in Android App",
                "2. App sends fetch() POST JSON to /api/chat",
                "3. Backend Proxy checks Daily Limit & adds Secret API Key",
                "4. AI reply comes back & saves to Firestore"
            ),
            explanationHinglish = "100% Architecture Pro! App kabhi seedha AI key nahi rakhta — request pehle aapke Backend Proxy par jaati hai, limit check hoti hai, aur reply Firestore mein save hota hai!"
        )
    )

    fun runPlaygroundCode(mode: String, code: String): PlaygroundRunResult {
        val trimmed = code.trim()
        if (trimmed.isEmpty()) {
            return PlaygroundRunResult(
                isSuccess = false,
                title = "Empty Code",
                outputLines = listOf("Kuch code likho aur phir Run dabao!"),
                hinglishFeedback = "Editor khali hai — upar se koi starter load karo ya apna code likho."
            )
        }

        return when (mode) {
            "js" -> evaluateSimpleJs(trimmed)
            "yaml" -> validateYamlSnippet(trimmed)
            "html" -> validateHtmlSnippet(trimmed)
            "json" -> validateJsonSnippet(trimmed)
            else -> evaluateSimpleJs(trimmed)
        }
    }

    private fun evaluateSimpleJs(code: String): PlaygroundRunResult {
        val vars = mutableMapOf<String, String>()
        val outputs = mutableListOf<String>()
        val errors = mutableListOf<String>()

        val lines = code.lines()
        val declRegex = Regex("""^(?:let|const|var)\s+([a-zA-Z_]\w*)\s*=\s*(.+?);?$""")
        val assignRegex = Regex("""^([a-zA-Z_]\w*)\s*=\s*(.+?);?$""")
        val logRegex = Regex("""^console\.log\((.+)\);?$""")

        var openBraces = 0
        var openParens = 0
        var braceOrderBroken = false
        var parenOrderBroken = false
        code.forEach { ch ->
            when (ch) {
                '{' -> openBraces++
                '}' -> {
                    openBraces--
                    if (openBraces < 0) braceOrderBroken = true
                }
                '(' -> openParens++
                ')' -> {
                    openParens--
                    if (openParens < 0) parenOrderBroken = true
                }
            }
        }
        if (openBraces != 0 || braceOrderBroken) {
            errors.add("Syntax Error: Curly brackets '{' aur '}' sahi order ya barabar nahi hain!")
        }
        if (openParens != 0 || parenOrderBroken) {
            errors.add("Syntax Error: Round brackets '(' aur ')' sahi order ya barabar nahi hain!")
        }

        if (errors.isEmpty()) {
            lines.forEach { raw ->
                val line = raw.trim()
                if (line.isEmpty() || line.startsWith("//") || line == "{" || line == "}") return@forEach

                val declMatch = declRegex.find(line)
                val logMatch = logRegex.find(line)
                val assignMatch = if (declMatch == null && logMatch == null) assignRegex.find(line) else null

                when {
                    declMatch != null -> {
                        val name = declMatch.groupValues[1]
                        val expr = declMatch.groupValues[2]
                        vars[name] = evalJsExpr(expr, vars)
                    }
                    assignMatch != null -> {
                        val name = assignMatch.groupValues[1]
                        val expr = assignMatch.groupValues[2]
                        vars[name] = evalJsExpr(expr, vars)
                    }
                    logMatch != null -> {
                        val expr = logMatch.groupValues[1]
                        outputs.add("> " + evalJsExpr(expr, vars))
                    }
                }
            }
        }

        return if (errors.isNotEmpty()) {
            PlaygroundRunResult(
                isSuccess = false,
                title = "JS Syntax Error",
                outputLines = errors,
                hinglishFeedback = "Quick-Symbol Bar se missing bracket add karo aur dobara Run dabao!"
            )
        } else {
            val finalOut = if (outputs.isNotEmpty()) outputs else listOf("> Code valid hai! Output dekhne ke liye console.log(...) add karo.")
            PlaygroundRunResult(
                isSuccess = true,
                title = "JS Executed Successfully",
                outputLines = finalOut + if (vars.isNotEmpty()) listOf("Memory: ${vars.entries.joinToString { "${it.key}=${it.value}" }}") else emptyList(),
                hinglishFeedback = "Badiya! Aapka JavaScript code bina error ke run ho gaya!"
            )
        }
    }

    private fun splitTopLevelPlus(rawExpr: String): List<String> {
        val result = mutableListOf<String>()
        val current = StringBuilder()
        var activeQuote: Char? = null
        rawExpr.forEach { ch ->
            when {
                activeQuote != null -> {
                    current.append(ch)
                    if (ch == activeQuote) activeQuote = null
                }
                ch == '"' || ch == '\'' -> {
                    activeQuote = ch
                    current.append(ch)
                }
                ch == '+' -> {
                    result.add(current.toString().trim())
                    current.clear()
                }
                else -> current.append(ch)
            }
        }
        result.add(current.toString().trim())
        return result.filter { it.isNotEmpty() }
    }

    private fun evalJsExpr(rawExpr: String, vars: Map<String, String>): String {
        val parts = splitTopLevelPlus(rawExpr)
        if (parts.isEmpty()) return ""
        if (parts.size == 1) {
            return resolveAtom(parts[0], vars)
        }
        val resolved = parts.map { resolveAtom(it, vars) }
        val allNumbers = resolved.all { it.toDoubleOrNull() != null }
        return if (allNumbers) {
            val sum = resolved.sumOf { it.toDouble() }
            if (sum % 1.0 == 0.0) sum.toLong().toString() else sum.toString()
        } else {
            resolved.joinToString("")
        }
    }

    private fun resolveAtom(token: String, vars: Map<String, String>): String {
        val t = token.trim()
        return when {
            (t.length >= 2 && t.startsWith("\"") && t.endsWith("\"")) ||
                (t.length >= 2 && t.startsWith("'") && t.endsWith("'")) ->
                t.substring(1, t.length - 1)
            vars.containsKey(t) -> vars[t].orEmpty()
            else -> t
        }
    }

    private fun validateYamlSnippet(code: String): PlaygroundRunResult {
        val issues = mutableListOf<String>()
        val checks = mutableListOf<String>()

        if (code.contains('\t')) {
            issues.add("Tab character mila! YAML mein hamesha 2 Spaces use karo, Tab nahi.")
        }
        code.lines().forEachIndexed { idx, line ->
            val leadingSpaces = line.takeWhile { it == ' ' }.length
            if (line.isNotBlank() && !line.trimStart().startsWith("#") && leadingSpaces % 2 != 0) {
                issues.add("Line ${idx + 1}: Odd spaces ($leadingSpaces) — YAML mein 2, 4, 6 spaces rakho.")
            }
        }
        if (code.contains("on:")) checks.add("✓ Trigger (on:) present") else issues.add("Missing 'on:' trigger section.")
        if (code.contains("jobs:")) checks.add("✓ Jobs section present") else issues.add("Missing 'jobs:' section.")
        if (code.contains("runs-on:")) checks.add("✓ Runner (runs-on:) configured") else issues.add("Missing 'runs-on: ubuntu-latest'.")
        if (code.contains("steps:")) checks.add("✓ Steps list present") else issues.add("Missing 'steps:' list.")

        return if (issues.isEmpty()) {
            PlaygroundRunResult(
                isSuccess = true,
                title = "Valid GitHub Actions YAML!",
                outputLines = checks + "✓ 2-Space Indentation 100% Clean!",
                hinglishFeedback = "Zabardast! Yeh YAML workflow GitHub Actions par bina syntax error ke chalega!"
            )
        } else {
            PlaygroundRunResult(
                isSuccess = false,
                title = "YAML Validation Issues",
                outputLines = issues,
                hinglishFeedback = "Upar dikhaye gaye YAML issues fix karo (2-space indentation aur required keys check karo)!"
            )
        }
    }

    private fun validateHtmlSnippet(code: String): PlaygroundRunResult {
        val issues = mutableListOf<String>()
        val tagsToCheck = listOf("div", "h1", "p", "button", "span")
        val found = mutableListOf<String>()

        tagsToCheck.forEach { tag ->
            val opens = Regex("<$tag(\\s|>)").findAll(code).count()
            val closes = Regex("</$tag>").findAll(code).count()
            if (opens > 0 || closes > 0) {
                if (opens == closes) {
                    found.add("✓ <$tag>...</$tag> matched ($opens)")
                } else {
                    issues.add("Mismatch on <$tag>: $opens open tag, $closes close tag (</$tag>)!")
                }
            }
        }

        if (found.isEmpty() && issues.isEmpty()) {
            issues.add("Koi HTML tag nahi mila (jaise <h1>Hello</h1> ya <button>Click</button>).")
        }

        return if (issues.isEmpty()) {
            PlaygroundRunResult(
                isSuccess = true,
                title = "Valid HTML Structure!",
                outputLines = found,
                hinglishFeedback = "Shabaash! Saare HTML tags sahi se open aur close hue hain!"
            )
        } else {
            PlaygroundRunResult(
                isSuccess = false,
                title = "HTML Tag Mismatch",
                outputLines = issues,
                hinglishFeedback = "Har khule hue tag <tag> ka ek band hone wala </tag> hona zaroori hai!"
            )
        }
    }

    private fun validateJsonSnippet(code: String): PlaygroundRunResult {
        val issues = mutableListOf<String>()
        val checks = mutableListOf<String>()
        val t = code.trim()
        if (!t.startsWith("{") || !t.endsWith("}")) {
            issues.add("JSON object '{' se start aur '}' par khatam hona chahiye.")
        }
        val openBraces = t.count { it == '{' }
        val closeBraces = t.count { it == '}' }
        if (openBraces != closeBraces) {
            issues.add("Curly brackets '{' ($openBraces) aur '}' ($closeBraces) barabar nahi hain.")
        }
        if (Regex(",\\s*[}\\]]").containsMatchIn(t)) {
            issues.add("Aakhiri property ke baad extra comma (,) nahi lagta JSON mein!")
        }
        if (t.contains("\"systemPrompt\"") || t.contains("\"system\"")) {
            checks.add("✓ System Prompt configured")
        }
        if (t.contains("\"message\"") || t.contains("\"messages\"")) {
            checks.add("✓ User message payload ready")
        } else {
            issues.add("AI chat payload mein '\"message\"' field hona chahiye.")
        }

        return if (issues.isEmpty()) {
            PlaygroundRunResult(
                isSuccess = true,
                title = "Valid AI Chat JSON Payload!",
                outputLines = checks + "✓ Ready to send via fetch() POST!",
                hinglishFeedback = "Ekdam mast! Yeh JSON body bilkul sahi hai AI Backend Proxy ko bhejne ke liye!"
            )
        } else {
            PlaygroundRunResult(
                isSuccess = false,
                title = "JSON Format Error",
                outputLines = issues,
                hinglishFeedback = "JSON mein double quotes \"...\" aur matching brackets check karo!"
            )
        }
    }

    fun validateCapstoneTask(task: ModuleCapstoneTask, userCode: String): PlaygroundRunResult {
        val missing = task.requiredTokens.filter { token ->
            !userCode.contains(token, ignoreCase = true)
        }
        return if (missing.isEmpty()) {
            PlaygroundRunResult(
                isSuccess = true,
                title = "Module Task Passed! (+${task.xpReward} XP)",
                outputLines = listOf("✓ All required concepts & syntax verified!", "✓ Offline progress updated."),
                hinglishFeedback = "Shabaash! Aapne ${task.title} bilkul sahi complete kar diya!"
            )
        } else {
            PlaygroundRunResult(
                isSuccess = false,
                title = "Abhi Kuch Missing Hai",
                outputLines = missing.map { "Missing: $it" },
                hinglishFeedback = "Hint: ${task.hintHinglish}"
            )
        }
    }
}
