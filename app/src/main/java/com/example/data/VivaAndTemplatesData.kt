package com.example.data

object VivaAndTemplatesData {

    val vivaQuestions: List<VivaQuestion> = listOf(
        // Module 1
        VivaQuestion(
            id = "viva_m1_1",
            moduleId = "mod_1",
            moduleTag = "Module 1: Coding Basics",
            questionHinglish = "JavaScript mein 'let' aur 'const' mein kya farq hai, aur 'if/else' kyun use hota hai?",
            spokenPrompt = "Module 1 Sawal: JavaScript mein let aur const mein kya farq hai, aur if else kyun use hota hai?",
            hintHinglish = "Fix dabba vs badalne wala dabba, aur traffic signal jaisa faisla!",
            sampleIdealAnswer = "const fix value ke liye hota hai jo badalti nahi, let badalne wali value jaise XP ke liye hota hai, aur if/else condition check karke faisla lene ke kaam aata hai.",
            conceptGroups = listOf(
                ConceptGroup("const = Fix / Constant Value", listOf("const", "fix", "fixed", "constant", "nahi badal", "change nahi")),
                ConceptGroup("let = Changeable Variable", listOf("let", "badal", "change", "update", "xp", "variable")),
                ConceptGroup("if/else = Condition / Decision", listOf("if", "else", "condition", "faisla", "decision", "check", "true", "false"))
            )
        ),
        VivaQuestion(
            id = "viva_m1_2",
            moduleId = "mod_1",
            moduleTag = "Module 1: Project Files",
            questionHinglish = "'package.json' file ka kya kaam hota hai kisi bhi app project mein?",
            spokenPrompt = "Module 1 Sawal: package dot json file ka kya kaam hota hai?",
            hintHinglish = "Project ki rashan list: dependencies aur build scripts!",
            sampleIdealAnswer = "package.json project ki master list hoti hai jisme app ka naam, saari dependencies (jaise Capacitor aur React) aur build scripts likhi hoti hain.",
            conceptGroups = listOf(
                ConceptGroup("Project Info / Master List", listOf("list", "rashan", "info", "config", "file", "naam", "name")),
                ConceptGroup("Dependencies / Packages", listOf("dependenc", "package", "tool", "library", "capacitor", "react")),
                ConceptGroup("Scripts / Build Commands", listOf("script", "command", "build", "run", "install"))
            )
        ),
        // Module 2
        VivaQuestion(
            id = "viva_m2_1",
            moduleId = "mod_2",
            moduleTag = "Module 2: Web & React",
            questionHinglish = "HTML, CSS aur JavaScript mein kya farq hai? Simple example do.",
            spokenPrompt = "Module 2 Sawal: HTML, CSS aur JavaScript mein kya farq hota hai?",
            hintHinglish = "Ghar ka dhaancha, paint/design, aur bijli/dimag!",
            sampleIdealAnswer = "HTML app ka structure ya dhaancha banata hai, CSS uska design aur colors sambhalta hai, aur JavaScript app ka dimag hai jo button clicks aur logic chalata hai.",
            conceptGroups = listOf(
                ConceptGroup("HTML = Structure / Skeleton", listOf("html", "dhaancha", "structure", "skeleton", "eent", "tag")),
                ConceptGroup("CSS = Design / Styling", listOf("css", "design", "color", "style", "paint", "tailwind", "dark")),
                ConceptGroup("JavaScript = Brain / Logic", listOf("javascript", "js", "dimag", "brain", "logic", "click", "action"))
            )
        ),
        VivaQuestion(
            id = "viva_m2_2",
            moduleId = "mod_2",
            moduleTag = "Module 2: React State",
            questionHinglish = "React mein 'useState' kya karta hai aur direct variable change karne ke bajaye setter function kyun chalate hain?",
            spokenPrompt = "Module 2 Sawal: React mein useState kya karta hai aur setCount jaisa setter function kyun use karte hain?",
            hintHinglish = "Cricket scoreboard yaad karo — screen apne aap re-render (refresh) hoti hai!",
            sampleIdealAnswer = "useState React component ki live memory hai. Jab hum setter function jaise setCount call karte hain, toh React screen ko automatically refresh (re-render) karke nayi value dikhata hai.",
            conceptGroups = listOf(
                ConceptGroup("Live State / Memory", listOf("state", "memory", "data", "value", "store", "scoreboard", "count")),
                ConceptGroup("Setter triggers UI Re-render / Refresh", listOf("refresh", "update", "render", "re-render", "screen", "ui", "set"))
            )
        ),
        // Module 3
        VivaQuestion(
            id = "viva_m3_1",
            moduleId = "mod_3",
            moduleTag = "Module 3: Git & GitHub",
            questionHinglish = "Repository, Commit aur 'git push' ka simple matlab batao.",
            spokenPrompt = "Module 3 Sawal: Repository, Commit aur git push ka kya matlab hota hai?",
            hintHinglish = "Online code folder, checkpoint save, aur GitHub par upload!",
            sampleIdealAnswer = "Repository code ka online folder hai, Commit ek note ke saath checkpoint save karta hai, aur git push us code ko GitHub par upload kar deta hai.",
            conceptGroups = listOf(
                ConceptGroup("Repository = Online Folder", listOf("folder", "online", "repo", "locker", "github")),
                ConceptGroup("Commit = Checkpoint / Save", listOf("commit", "save", "checkpoint", "snapshot", "message")),
                ConceptGroup("Push = Upload to GitHub", listOf("push", "upload", "bhej", "send"))
            )
        ),
        VivaQuestion(
            id = "viva_m3_2",
            moduleId = "mod_3",
            moduleTag = "Module 3: Reading Logs",
            questionHinglish = "Jab GitHub Actions mein Red Error Log aaye, toh aap sabse pehle kya dhoondhoge?",
            spokenPrompt = "Module 3 Sawal: Jab GitHub Actions mein red error log aaye, toh aap sabse pehle kya dhoondhoge?",
            hintHinglish = "Neeche se padho — ERROR/FAILED line, file ka naam aur line number!",
            sampleIdealAnswer = "Red step khol kar neeche se padhenge, ERROR ya FAILED aur exit code 1 wali line pakdenge, aur usme file path aur line number dekh kar fix karenge.",
            conceptGroups = listOf(
                ConceptGroup("Find ERROR / FAILED / Exit Code 1", listOf("error", "fail", "red", "exit code", "bottom", "neeche")),
                ConceptGroup("Check File Name / Line Number", listOf("line", "file", "path", "fix", "reason", "wajah"))
            )
        ),
        // Module 4
        VivaQuestion(
            id = "viva_m4_1",
            moduleId = "mod_4",
            moduleTag = "Module 4: GitHub Actions",
            questionHinglish = "YAML mein indentation kyun zaroori hai aur 'runs-on: ubuntu-latest' kya karta hai?",
            spokenPrompt = "Module 4 Sawal: YAML mein indentation kyun zaroori hai aur runs on ubuntu latest kya karta hai?",
            hintHinglish = "2 spaces (no Tab) aur GitHub ka free Linux cloud computer!",
            sampleIdealAnswer = "YAML mein 2 spaces ki indentation se parent-child structure banta hai aur galat space ya Tab se error aata hai. runs-on ubuntu-latest GitHub ka free Linux cloud runner start karta hai.",
            conceptGroups = listOf(
                ConceptGroup("2 Spaces Indentation Rule", listOf("space", "indent", "tab", "2", "structure", "error")),
                ConceptGroup("ubuntu-latest = Linux Cloud Computer", listOf("ubuntu", "linux", "cloud", "runner", "computer", "machine", "free"))
            )
        ),
        VivaQuestion(
            id = "viva_m4_2",
            moduleId = "mod_4",
            moduleTag = "Module 4: Triggers & Permissions",
            questionHinglish = "'workflow_dispatch' aur AndroidManifest mein 'RECORD_AUDIO' permission kyun daalte hain?",
            spokenPrompt = "Module 4 Sawal: workflow dispatch aur RECORD_AUDIO permission kyun add karte hain?",
            hintHinglish = "Manual Run button aur Voice Exam ka Microphone!",
            sampleIdealAnswer = "workflow_dispatch se GitHub Actions par manual Run workflow button milta hai, aur RECORD_AUDIO permission se Android phone par Voice Exam ka microphone kaam karta hai.",
            conceptGroups = listOf(
                ConceptGroup("workflow_dispatch = Manual Run Button", listOf("manual", "button", "click", "run", "dispatch", "trigger")),
                ConceptGroup("RECORD_AUDIO = Microphone Permission", listOf("mic", "microphone", "record", "audio", "voice", "permission"))
            )
        ),
        // Module 5
        VivaQuestion(
            id = "viva_m5_1",
            moduleId = "mod_5",
            moduleTag = "Module 5: Capacitor & Gradle",
            questionHinglish = "React/Vite web code se Android '.apk' banne ke main 3 steps kya hote hain?",
            spokenPrompt = "Module 5 Sawal: Web code se Android APK banne ke main teen steps kya hote hain?",
            hintHinglish = "npm run build (dist/) -> npx cap sync android -> ./gradlew assembleDebug!",
            sampleIdealAnswer = "Pehle npm run build se dist folder banta hai, phir npx cap sync android web code ko Android folder mein copy karta hai, aur aakhir mein ./gradlew assembleDebug APK compile karta hai.",
            conceptGroups = listOf(
                ConceptGroup("Step 1: npm run build -> dist/", listOf("npm", "build", "dist", "vite")),
                ConceptGroup("Step 2: npx cap sync android", listOf("cap", "capacitor", "sync", "android")),
                ConceptGroup("Step 3: ./gradlew assembleDebug", listOf("gradle", "gradlew", "assemble", "apk", "compile"))
            )
        ),
        VivaQuestion(
            id = "viva_m5_2",
            moduleId = "mod_5",
            moduleTag = "Module 5: Build Debugging",
            questionHinglish = "'./gradlew: Permission denied' aur Java version mismatch error ko kaise fix karte hain?",
            spokenPrompt = "Module 5 Sawal: gradlew permission denied aur Java version mismatch error ko kaise fix karoge?",
            hintHinglish = "chmod +x gradlew aur Java JDK 17!",
            sampleIdealAnswer = "Permission denied fix karne ke liye chmod +x gradlew chalate hain, aur Java error ke liye setup-java@v4 mein java-version 17 set karte hain.",
            conceptGroups = listOf(
                ConceptGroup("chmod +x gradlew", listOf("chmod", "+x", "permission", "execute", "gradlew")),
                ConceptGroup("Java JDK 17", listOf("java", "17", "jdk", "setup-java", "version"))
            )
        ),
        // Module 6
        VivaQuestion(
            id = "viva_m6_1",
            moduleId = "mod_6",
            moduleTag = "Module 6: AI Chat APIs",
            questionHinglish = "AI Chat app mein 'fetch()', 'POST' request aur 'System Prompt' ka kya kaam hota hai?",
            spokenPrompt = "Module 6 Sawal: AI Chat app mein fetch, POST request aur System Prompt ka kya kaam hota hai?",
            hintHinglish = "Server se baat karna, JSON message bhejna, aur AI character ki personality set karna!",
            sampleIdealAnswer = "fetch() server se data bhejne ya mangwane ke kaam aata hai, POST request mein hum JSON message bhejte hain, aur System Prompt AI character ka role aur bolne ka style fix karta hai.",
            conceptGroups = listOf(
                ConceptGroup("fetch() + POST = Send/Receive Data", listOf("fetch", "post", "server", "api", "json", "bhej", "mangwa", "request")),
                ConceptGroup("System Prompt = Character Personality/Rules", listOf("system", "prompt", "character", "personality", "role", "style", "tone", "rule"))
            )
        ),
        VivaQuestion(
            id = "viva_m6_2",
            moduleId = "mod_6",
            moduleTag = "Module 6: API Security",
            questionHinglish = "AI API key ko kabhi frontend React/APK mein kyun nahi rakhna chahiye, aur iska safe tarika kya hai?",
            spokenPrompt = "Module 6 Sawal: AI API key ko frontend app mein kyun nahi rakhna chahiye aur iska safe tarika kya hai?",
            hintHinglish = "APK se key chori ho sakti hai! Backend Proxy server + Daily Message Limit!",
            sampleIdealAnswer = "Frontend APK mein key rakhne se koi bhi use decompile karke chura sakta hai aur bada bill bana dega. Safe tarika hai key ko Backend Proxy / serverless function mein chhupana aur daily message limit lagana.",
            conceptGroups = listOf(
                ConceptGroup("Risk: Key Theft / Decompile / High Bill", listOf("chori", "chura", "steal", "leak", "decompile", "hack", "bill", "expose", "public")),
                ConceptGroup("Fix: Backend Proxy / Serverless Env", listOf("backend", "proxy", "server", "serverless", "env", "secret", "chhupa")),
                ConceptGroup("Extra Safety: Daily Message Limit", listOf("limit", "daily", "rate", "429", "quota", "message"))
            )
        ),
        // Module 7 (5 Viva Questions)
        VivaQuestion(
            id = "viva_m7_1",
            moduleId = "mod_7",
            moduleTag = "Module 7: Navigation",
            questionHinglish = "React Router mein `<Routes>`, `useNavigate` aur `/chat/:charId` ka kya use hota hai?",
            spokenPrompt = "Module 7 Sawal 1: React Router mein Routes, useNavigate aur dynamic charId parameter ka kya kaam hota hai?",
            hintHinglish = "Alag screens switch karna (Home -> Chat -> Profile) aur character ID doosre page par bhejna!",
            sampleIdealAnswer = "Routes saari screens ki list rakhta hai, useNavigate button click par ek screen se doosri screen par le jaata hai, aur /chat/:charId se hum character ID doosre page par pass karke useParams se padhte hain.",
            conceptGroups = listOf(
                ConceptGroup("Routes / Multi-Screen Switching", listOf("route", "screen", "page", "switch", "home", "chat", "profile")),
                ConceptGroup("useNavigate = Code se Navigate", listOf("navigate", "usenavigate", "jump", "click", "jaane")),
                ConceptGroup("Dynamic Param (:charId) = Pass Data", listOf("id", "charid", "param", "data", "pass", "character"))
            )
        ),
        VivaQuestion(
            id = "viva_m7_2",
            moduleId = "mod_7",
            moduleTag = "Module 7: Debugging",
            questionHinglish = "GitHub Actions build pass hone ke baad bhi APK phone par White Screen kyun dikha sakta hai? Kaise debug karoge?",
            spokenPrompt = "Module 7 Sawal 2: Build pass hone ke baad bhi APK par white screen kyun aa sakti hai aur aap ise kaise debug karoge?",
            hintHinglish = "Runtime null/undefined crash (`?.`), galat asset path (`base: './'`), aur Browser DevTools Console/Network tab!",
            sampleIdealAnswer = "White screen runtime JS crash jaise undefined property padhne ya galat asset path se aati hai. Ise Browser DevTools ke Console aur Network tab mein inspect karte hain, optional chaining (?.) lagate hain aur Vite mein base './' set karte hain.",
            conceptGroups = listOf(
                ConceptGroup("Cause: Null/Undefined Crash or Broken Path", listOf("null", "undefined", "crash", "typeerror", "path", "asset", "base")),
                ConceptGroup("Tool: DevTools Console & Network Tabs", listOf("devtools", "console", "network", "inspect", "404", "log", "optional"))
            )
        ),
        VivaQuestion(
            id = "viva_m7_3",
            moduleId = "mod_7",
            moduleTag = "Module 7: Keystore Signing",
            questionHinglish = "`.jks` Keystore file kya hoti hai aur use GitHub Actions ke liye kaise safe store karte hain?",
            spokenPrompt = "Module 7 Sawal 3: dot jks Keystore file kya hoti hai aur use GitHub Actions ke liye safe kaise rakhte hain?",
            hintHinglish = "App ka digital signature + Base64 convert + GitHub Secrets (kabhi repo mein push nahi)!",
            sampleIdealAnswer = ".jks Keystore app ka official digital signature hota hai jo Play Store maangta hai. Use kabhi repo mein push nahi karte — Base64 text mein convert karke GitHub Secrets mein safe store karte hain.",
            conceptGroups = listOf(
                ConceptGroup(".jks = Digital Signature / Play Store Proof", listOf("sign", "signature", "jks", "keystore", "stamp", "play store", "verify")),
                ConceptGroup("Base64 + GitHub Secrets (Never Push)", listOf("base64", "secret", "github", "never", "push", "safe", "password"))
            )
        ),
        VivaQuestion(
            id = "viva_m7_4",
            moduleId = "mod_7",
            moduleTag = "Module 7: Release APK vs AAB",
            questionHinglish = "`assembleDebug`, `assembleRelease` aur `bundleRelease` (.aab) mein kya farq hota hai?",
            spokenPrompt = "Module 7 Sawal 4: assembleDebug, assembleRelease aur bundleRelease dot aab mein kya antar hai?",
            hintHinglish = "Testing APK vs Signed Release APK vs Google Play Store ka .aab bundle!",
            sampleIdealAnswer = "assembleDebug testing ke liye debug APK banata hai, assembleRelease signed production APK banata hai, aur bundleRelease Google Play Store par upload karne ke liye .aab (Android App Bundle) banata hai.",
            conceptGroups = listOf(
                ConceptGroup("assembleDebug = Testing APK", listOf("debug", "test", "testing")),
                ConceptGroup("assembleRelease = Signed Release APK", listOf("release", "signed", "production", "apk")),
                ConceptGroup("bundleRelease = Play Store .aab Bundle", listOf("bundle", "aab", "play store", "upload"))
            )
        ),
        VivaQuestion(
            id = "viva_m7_5",
            moduleId = "mod_7",
            moduleTag = "Module 7: Optional Chaining",
            questionHinglish = "JavaScript mein `user?.name` (optional chaining) likhne se app ko kya fayda hota hai?",
            spokenPrompt = "Module 7 Sawal 5: JavaScript mein user question mark dot name likhne se kya fayda hota hai?",
            hintHinglish = "Agar `user` null ya undefined ho toh app crash ya white screen nahi hota!",
            sampleIdealAnswer = "Optional chaining (?.) check karta hai ki user null ya undefined toh nahi; agar khali hai toh app crash ya white screen hone ke bajaye safely undefined return kar deta hai.",
            conceptGroups = listOf(
                ConceptGroup("Prevents Crash / White Screen", listOf("crash", "white", "safe", "bacha", "rok", "error")),
                ConceptGroup("Handles null / undefined gracefully", listOf("null", "undefined", "empty", "khali", "check"))
            )
        ),
        // Module 8 (5 Viva Questions)
        VivaQuestion(
            id = "viva_m8_1",
            moduleId = "mod_8",
            moduleTag = "Module 8: Capacitor Plugins",
            questionHinglish = "Capacitor mein `@capacitor/camera` ya `@capacitor/share` install karne ke baad `npx cap sync android` chalana kyun zaroori hai?",
            spokenPrompt = "Module 8 Sawal 1: Capacitor plugin install karne ke baad npx cap sync android chalana kyun zaroori hota hai?",
            hintHinglish = "Native Android folder ko naya plugin link karne ke liye + AndroidManifest permissions!",
            sampleIdealAnswer = "npx cap sync android naye installed plugins aur web code ko native Android project ke saath link karta hai, warna Android par plugin not implemented error aata hai. Saath hi AndroidManifest.xml mein required permissions add karni hoti hain.",
            conceptGroups = listOf(
                ConceptGroup("Links Plugin to Native Android Project", listOf("sync", "link", "android", "native", "copy", "connect", "implement")),
                ConceptGroup("Hardware Access / Manifest Permissions", listOf("camera", "share", "hardware", "permission", "manifest", "plugin"))
            )
        ),
        VivaQuestion(
            id = "viva_m8_2",
            moduleId = "mod_8",
            moduleTag = "Module 8: Firebase Auth",
            questionHinglish = "Firebase Auth mein `onAuthStateChanged` kya karta hai aur private screens ko kaise protect karte hain?",
            spokenPrompt = "Module 8 Sawal 2: Firebase Auth mein onAuthStateChanged kya karta hai aur private screens kaise protect hoti hain?",
            hintHinglish = "Live check ki user logged in hai ya nahi — agar null hai toh Login screen dikhao!",
            sampleIdealAnswer = "onAuthStateChanged live track karta hai ki user logged in hai ya logout ho gaya. Agar user null hai toh hum private screens block karke LoginScreen dikhate hain, aur login hone par user.uid se uska data dikhate hain.",
            conceptGroups = listOf(
                ConceptGroup("Tracks Live Login/Logout Status", listOf("live", "track", "check", "login", "logout", "state", "signed")),
                ConceptGroup("Blocks Private Screens when Null", listOf("private", "protect", "block", "null", "login screen", "guard", "uid"))
            )
        ),
        VivaQuestion(
            id = "viva_m8_3",
            moduleId = "mod_8",
            moduleTag = "Module 8: Firestore Security",
            questionHinglish = "Firestore ko 'Test Mode' (`allow read, write: if true`) mein chhodna kyun khatarnak hai aur sahi security rule kya hota hai?",
            spokenPrompt = "Module 8 Sawal 3: Firestore ko Test Mode if true mein chhodna kyun dangerous hai aur sahi owner rule kya hota hai?",
            hintHinglish = "Koi bhi data padh/delete kar sakta hai! Fix: `request.auth != null && request.auth.uid == userId`!",
            sampleIdealAnswer = "Test Mode mein koi bhi internet user sabka private data padh ya delete kar sakta hai. Sahi rule hai request.auth != null && request.auth.uid == userId taaki sirf logged-in owner apna data access kar sake.",
            conceptGroups = listOf(
                ConceptGroup("Risk: Anyone Can Read/Delete Data", listOf("hacker", "koi bhi", "anyone", "public", "delete", "steal", "leak", "danger", "unsafe")),
                ConceptGroup("Fix: request.auth != null && uid == userId", listOf("request.auth", "uid", "userid", "owner", "logged", "apna"))
            )
        ),
        VivaQuestion(
            id = "viva_m8_4",
            moduleId = "mod_8",
            moduleTag = "Module 8: AdMob Safety",
            questionHinglish = "AdMob mein Banner, Interstitial aur Rewarded Ads mein kya farq hai, aur Test Ad Unit IDs kyun use karni chahiye?",
            spokenPrompt = "Module 8 Sawal 4: Banner, Interstitial aur Rewarded ads mein kya farq hai aur testing mein Test Ad IDs kyun zaroori hain?",
            hintHinglish = "Small strip, full screen, reward video — aur real ad par self-click se account BAN ho sakta hai!",
            sampleIdealAnswer = "Banner chhoti patti hoti hai, Interstitial full-screen ad hai, aur Rewarded ad dekhne par user ko reward milta hai. Development mein hamesha Google ke Test Ad Unit IDs use karne chahiye warna real ads par click hone se AdMob account ban ho sakta hai.",
            conceptGroups = listOf(
                ConceptGroup("Ad Types: Banner / Interstitial / Rewarded", listOf("banner", "interstitial", "reward", "full", "video", "strip")),
                ConceptGroup("Test Ad IDs Prevent Account Ban", listOf("test", "ban", "suspend", "block", "click", "safe"))
            )
        ),
        VivaQuestion(
            id = "viva_m8_5",
            moduleId = "mod_8",
            moduleTag = "Module 8: Play Billing vs UPI",
            questionHinglish = "Android app mein Google Play Billing aur UPI/Razorpay mein se kab kaunsa payment system use hota hai?",
            spokenPrompt = "Module 8 Sawal 5: Play Store apps mein Google Play Billing aur UPI ya Razorpay kab use hote hain?",
            hintHinglish = "Digital subscriptions/coins ke liye Play Billing, physical saaman/delivery ke liye UPI/Razorpay!",
            sampleIdealAnswer = "App ke andar digital features jaise Pro subscription, coins ya extra AI messages bechne ke liye Google Play Billing mandatory hota hai, jabki physical goods ya real-world services ke liye UPI ya Razorpay use kiya ja sakta hai.",
            conceptGroups = listOf(
                ConceptGroup("Play Billing = Digital Subscriptions / In-App Items", listOf("play billing", "billing", "digital", "subscription", "coins", "pro", "in-app")),
                ConceptGroup("UPI / Razorpay = Physical Goods / Services", listOf("upi", "razorpay", "physical", "goods", "delivery", "service", "kapde", "food"))
            )
        )
    )

    fun questionsForFilter(moduleFilterId: String?): List<VivaQuestion> {
        return if (moduleFilterId == null || moduleFilterId == "all") {
            vivaQuestions
        } else {
            vivaQuestions.filter { it.moduleId == moduleFilterId }
        }
    }

    fun evaluateVivaAnswer(question: VivaQuestion, rawAnswer: String): VivaEvaluation {
        val normalized = rawAnswer.lowercase().trim()
        if (normalized.length < 3) {
            return VivaEvaluation(
                scoreOutOfTen = 0,
                matchedConcepts = emptyList(),
                missedConcepts = question.conceptGroups.map { it.conceptLabelHinglish },
                feedbackHinglish = "Arre, aapka jawab abhi khali hai! Mic button dabao ya neeche 1-2 line Hinglish mein likh kar check karo.",
                xpEarned = 0
            )
        }

        val matched = mutableListOf<String>()
        val missed = mutableListOf<String>()

        question.conceptGroups.forEach { group ->
            val hit = group.keywords.any { kw -> normalized.contains(kw) }
            if (hit) matched.add(group.conceptLabelHinglish) else missed.add(group.conceptLabelHinglish)
        }

        val totalGroups = question.conceptGroups.size.coerceAtLeast(1)
        val conceptRatio = matched.size.toFloat() / totalGroups.toFloat()
        val detailBonus = if (normalized.split(" ").filter { it.length > 2 }.size >= 7 && matched.isNotEmpty()) 1 else 0
        val baseScore = (conceptRatio * 9f).toInt()
        val finalScore = when {
            matched.size == totalGroups -> (9 + detailBonus).coerceAtMost(10)
            matched.isNotEmpty() -> (baseScore + detailBonus).coerceIn(4, 8)
            normalized.length >= 15 -> 3
            else -> 2
        }

        val xpEarned = when {
            finalScore >= 8 -> 40
            finalScore >= 5 -> 25
            else -> 10
        }

        val feedback = when {
            finalScore >= 9 -> "Wah! Shandaar jawab ($finalScore/10)! Aapne saare key concepts bilkul clear samjha diye. Keep forging ahead!"
            finalScore >= 7 -> "Bahut badhiya ($finalScore/10)! Zyadatar points bilkul sahi the. Bas neeche diya missed point aur jodo, 10/10 pakka!"
            finalScore >= 4 -> "Achhi koshish ($finalScore/10)! Sahi disha mein bola, thoda aur mention karo: '${missed.firstOrNull() ?: "core concept"}'!"
            else -> "Koi baat nahi ($finalScore/10)! Sample Jawab padho aur dobara Mic par bol kar practice karo — aap jaldi master kar loge!"
        }

        return VivaEvaluation(
            scoreOutOfTen = finalScore,
            matchedConcepts = matched,
            missedConcepts = missed,
            feedbackHinglish = feedback,
            xpEarned = xpEarned
        )
    }

    val yamlTemplates: List<YamlTemplate> = listOf(
        YamlTemplate(
            id = "tpl_capacitor_apk",
            title = "CodeForge Capacitor APK Workflow",
            filePath = ".github/workflows/build-apk.yml",
            category = "Capacitor APK",
            descriptionHinglish = "Complete workflow: Node 20 + JDK 17 + npm build + Capacitor Android + RECORD_AUDIO/INTERNET auto-inject + CodeForge-Academy-APK artifact!",
            rawCopyableCode = """
# CodeForge Academy - Complete Capacitor Android APK Workflow
name: Build CodeForge Academy APK

on:
  push:
    branches: [ main ]
  workflow_dispatch:

jobs:
  build-apk:
    runs-on: ubuntu-latest

    steps:
      - name: Checkout repository
        uses: actions/checkout@v4

      - name: Setup Node.js 20
        uses: actions/setup-node@v4
        with:
          node-version: '20'

      - name: Setup Java JDK 17
        uses: actions/setup-java@v4
        with:
          distribution: 'temurin'
          java-version: '17'

      - name: Install dependencies & build web app
        run: |
          npm install
          npm run build

      - name: Add & Sync Capacitor Android Platform
        run: |
          if [ ! -d "android" ]; then npx cap add android; fi
          npx cap sync android

      - name: Inject RECORD_AUDIO & INTERNET Permissions
        run: |
          MANIFEST="android/app/src/main/AndroidManifest.xml"
          grep -q 'android.permission.INTERNET' "${'$'}MANIFEST" || \
            sed -i 's|<manifest[^>]*>|&\n    <uses-permission android:name="android.permission.INTERNET" />|' "${'$'}MANIFEST"
          grep -q 'android.permission.RECORD_AUDIO' "${'$'}MANIFEST" || \
            sed -i 's|<manifest[^>]*>|&\n    <uses-permission android:name="android.permission.RECORD_AUDIO" />|' "${'$'}MANIFEST"

      - name: Build Debug APK
        run: |
          cd android
          chmod +x gradlew
          ./gradlew assembleDebug

      - name: Upload CodeForge-Academy-APK
        uses: actions/upload-artifact@v4
        with:
          name: CodeForge-Academy-APK
          path: android/app/build/outputs/apk/debug/app-debug.apk
            """.trimIndent(),
            lines = listOf(
                CodeLine(1, "name: Build CodeForge Academy APK", "Actions tab mein dikhne wala workflow title."),
                CodeLine(2, "on: { push: { branches: [ main ] }, workflow_dispatch: }", "Auto push trigger + manual Run button."),
                CodeLine(3, "runs-on: ubuntu-latest", "Free Linux cloud runner jahan APK compile hoga."),
                CodeLine(4, "uses: actions/setup-node@v4 (20) & setup-java@v4 (17)", "React/Vite ke liye Node 20 aur Gradle ke liye JDK 17."),
                CodeLine(5, "npm install && npm run build && npx cap sync android", "Web dist/ bana kar Android project mein sync karta hai."),
                CodeLine(6, "Inject RECORD_AUDIO & INTERNET into AndroidManifest.xml", "Voice Exam mic ke liye permissions auto-add karta hai."),
                CodeLine(7, "cd android && chmod +x gradlew && ./gradlew assembleDebug", "Installable Debug APK compile karta hai."),
                CodeLine(8, "uses: actions/upload-artifact@v4 (CodeForge-Academy-APK)", "Downloadable APK artifact upload karta hai.")
            )
        ),
        YamlTemplate(
            id = "tpl_capacitor_config",
            title = "CodeForge Capacitor Config",
            filePath = "capacitor.config.ts",
            category = "Capacitor Config",
            descriptionHinglish = "Exact Capacitor config: appId 'com.codeforge.academy', appName 'CodeForge Academy', webDir 'dist'.",
            rawCopyableCode = """
import type { CapacitorConfig } from '@capacitor/cli';

const config: CapacitorConfig = {
  appId: 'com.codeforge.academy',
  appName: 'CodeForge Academy',
  webDir: 'dist'
};

export default config;
            """.trimIndent(),
            lines = listOf(
                CodeLine(1, "appId: 'com.codeforge.academy',", "Android app ka unique package identifier."),
                CodeLine(2, "appName: 'CodeForge Academy',", "Phone home screen par dikhne wala naam."),
                CodeLine(3, "webDir: 'dist'", "Vite build ka final folder.")
            )
        ),
        YamlTemplate(
            id = "tpl_ai_proxy",
            title = "Safe AI Chat Backend Proxy",
            filePath = "api/chat.ts",
            category = "AI Proxy",
            descriptionHinglish = "Serverless backend proxy jo API key chhupa kar rakhta hai aur daily message limit enforce karta hai.",
            rawCopyableCode = """
// Safe Serverless Backend Proxy (API key stays on server!)
export default async function handler(req, res) {
  if (req.method !== 'POST') return res.status(405).end();

  const apiKey = process.env.AI_API_KEY;
  const { systemPrompt, message, todayCount } = req.body;

  if (todayCount >= 30) {
    return res.status(429).json({ error: 'Daily limit reached!' });
  }

  // Call your AI provider safely from server using apiKey
  return res.status(200).json({ ok: true, systemPrompt, received: message });
}
            """.trimIndent(),
            lines = listOf(
                CodeLine(1, "const apiKey = process.env.AI_API_KEY;", "Secret key hamesha server env se padhi jaati hai, APK se nahi."),
                CodeLine(2, "if (todayCount >= 30) return res.status(429)...", "Daily limit lagane se aapka AI API bill safe rehta hai."),
                CodeLine(3, "return res.status(200).json({ ... });", "Sirf AI ka reply user ke Android app par wapas jaata hai.")
            )
        )
    )
}
