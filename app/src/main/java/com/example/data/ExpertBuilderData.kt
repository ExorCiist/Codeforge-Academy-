package com.example.data

object ExpertBuilderData {

    // Feature 1: 20 Spaced Repetition Revision Flashcards (Modules 1-8)
    val revisionFlashcards: List<RevisionFlashcard> = listOf(
        RevisionFlashcard(
            id = "fc_01",
            moduleTag = "Mod 1 • Basics",
            frontTitle = "const vs let",
            frontQuestionHinglish = "JavaScript mein 'const' aur 'let' ke beech kya antar hota hai?",
            backAnswerHinglish = "'const' fixed dabba hai — iski value dobara assign nahi ho sakti (jaise appName). 'let' badalne wala dabba hai — jaise score ya counter jise aage update karna ho.",
            exampleCode = "const appName = \"CodeForge\";\nlet score = 0;\nscore = score + 10;"
        ),
        RevisionFlashcard(
            id = "fc_02",
            moduleTag = "Mod 1 • Basics",
            frontTitle = "package.json",
            frontQuestionHinglish = "Kisi React/Node project mein 'package.json' file ka asli kaam kya hota hai?",
            backAnswerHinglish = "Yeh project ki recipe book hai! Isme saare installed libraries (dependencies) aur build scripts ('npm run build') likhe hote hain. 'npm install' isi file ko padh kar packages download karta hai.",
            exampleCode = "\"scripts\": {\n  \"build\": \"vite build\"\n}"
        ),
        RevisionFlashcard(
            id = "fc_03",
            moduleTag = "Mod 2 • React",
            frontTitle = "useState() Hook",
            frontQuestionHinglish = "React mein normal variable ke bajay 'useState()' kyun use karte hain?",
            backAnswerHinglish = "Normal variable badalne par screen refresh nahi hoti! 'useState()' ka setter (jaise setCount) call karte hi React screen ko turant re-render karke naya UI dikhata hai.",
            exampleCode = "const [count, setCount] = useState(0);\nsetCount(count + 1);"
        ),
        RevisionFlashcard(
            id = "fc_04",
            moduleTag = "Mod 2 • React",
            frontTitle = "JSX key Prop",
            frontQuestionHinglish = "React mein '.map()' se list dikhate waqt har item par 'key' lagana kyun zaroori hai?",
            backAnswerHinglish = "'key' har list item ka unique roll number hota hai. Isse React ko pata rehta hai kaunsa item add, edit ya delete hua — bina key ke UI bugs aur warnings aati hain.",
            exampleCode = "items.map((item) => (\n  <li key={item.id}>{item.title}</li>\n))"
        ),
        RevisionFlashcard(
            id = "fc_05",
            moduleTag = "Mod 3 • Git",
            frontTitle = "git add → commit → push",
            frontQuestionHinglish = "Apna code computer se GitHub par bhejne ke 3 golden commands sequence mein kya hain?",
            backAnswerHinglish = "1) 'git add .' (changes select karo), 2) 'git commit -m \"msg\"' (local save checkpoint banao), 3) 'git push' (GitHub cloud par upload karo).",
            exampleCode = "git add .\ngit commit -m \"Add home screen\"\ngit push origin main"
        ),
        RevisionFlashcard(
            id = "fc_06",
            moduleTag = "Mod 3 • Git",
            frontTitle = "git pull vs git push",
            frontQuestionHinglish = "'git pull' aur 'git push' mein kya fark hai?",
            backAnswerHinglish = "'git push' aapke phone/PC ka naya code GitHub par bhejta hai (Upload). 'git pull' GitHub se latest changes aapke local folder mein lata hai (Download + Merge).",
            exampleCode = "git pull origin main  # Download latest\ngit push origin main  # Upload yours"
        ),
        RevisionFlashcard(
            id = "fc_07",
            moduleTag = "Mod 4 • YAML",
            frontTitle = "YAML 2-Space Rule",
            frontQuestionHinglish = "GitHub Actions YAML file mein indentation galat hone par kya hota hai?",
            backAnswerHinglish = "YAML mein brackets nahi hote — sirf 2-space indentation se parent-child relation samajh aata hai. Tab key ya odd space (1 ya 3) dalne par workflow turant syntax error de deta hai.",
            exampleCode = "jobs:\n  build:\n    runs-on: ubuntu-latest"
        ),
        RevisionFlashcard(
            id = "fc_08",
            moduleTag = "Mod 4 • YAML",
            frontTitle = "on: push & workflow_dispatch",
            frontQuestionHinglish = "YAML mein 'on: push' aur 'workflow_dispatch' ka kya matlab hota hai?",
            backAnswerHinglish = "'on: push' ka matlab hai jab bhi main branch par naya code push ho, build apne aap start ho jaye. 'workflow_dispatch' aapko GitHub Actions tab mein manual 'Run workflow' button deta hai.",
            exampleCode = "on:\n  push:\n    branches: [ main ]\n  workflow_dispatch:"
        ),
        RevisionFlashcard(
            id = "fc_09",
            moduleTag = "Mod 4 • YAML",
            frontTitle = "runs-on: ubuntu-latest",
            frontQuestionHinglish = "'runs-on: ubuntu-latest' line GitHub Actions ko kya order deti hai?",
            backAnswerHinglish = "Yeh GitHub se ek fresh, free Linux virtual computer (Runner) rent par mangwati hai jahan aapka Node, Java aur Gradle build run hota hai — bina aapke phone ki battery ya storage kharch kiye!",
            exampleCode = "jobs:\n  build-apk:\n    runs-on: ubuntu-latest"
        ),
        RevisionFlashcard(
            id = "fc_10",
            moduleTag = "Mod 5 • Android",
            frontTitle = "npm run build (dist/)",
            frontQuestionHinglish = "Capacitor sync karne se pehle 'npm run build' chalana kyun mandatory hai?",
            backAnswerHinglish = "'npm run build' aapke React/JSX code ko clean HTML, CSS aur JS files mein compile karke 'dist/' folder banata hai. Agar dist/ nahi hoga toh Android APK khali ya error dega!",
            exampleCode = "npm install\nnpm run build  # Creates dist/"
        ),
        RevisionFlashcard(
            id = "fc_11",
            moduleTag = "Mod 5 • Android",
            frontTitle = "npx cap sync android",
            frontQuestionHinglish = "Har baar web code ya Capacitor plugin change karne ke baad 'npx cap sync android' kyun chalate hain?",
            backAnswerHinglish = "Yeh command aapke naye 'dist/' web assets aur installed native plugins (Camera, Share, Filesystem) ko 'android/' project ke andar copy aur link karti hai.",
            exampleCode = "npm run build\nnpx cap sync android"
        ),
        RevisionFlashcard(
            id = "fc_12",
            moduleTag = "Mod 5 • Android",
            frontTitle = "chmod +x gradlew",
            frontQuestionHinglish = "Linux runner par './gradlew' chalane se pehle 'chmod +x gradlew' kyun likhte hain?",
            backAnswerHinglish = "Windows se push ki gayi 'gradlew' file ko Linux mein execute permission nahi hoti. 'chmod +x gradlew' usko run karne ki permission deta hai — warna 'Permission denied' error aata hai!",
            exampleCode = "chmod +x gradlew\n./gradlew assembleDebug"
        ),
        RevisionFlashcard(
            id = "fc_13",
            moduleTag = "Mod 5 • Android",
            frontTitle = "Debug APK Output Path",
            frontQuestionHinglish = "Gradle './gradlew assembleDebug' complete hone ke baad APK file exact kis folder mein banti hai?",
            backAnswerHinglish = "Native Gradle project mein 'app/build/outputs/apk/debug/app-debug.apk' (aur Capacitor mein 'android/app/build/outputs/apk/debug/app-debug.apk'). Isi path ko upload-artifact mein dena hota hai!",
            exampleCode = "path: app/build/outputs/apk/debug/app-debug.apk"
        ),
        RevisionFlashcard(
            id = "fc_14",
            moduleTag = "Mod 6 • AI Apps",
            frontTitle = "Backend API Proxy",
            frontQuestionHinglish = "AI API key ko seedha Android APK/React frontend mein kyun nahi rakhna chahiye?",
            backAnswerHinglish = "APK ko koi bhi decompile karke aapki secret key chura sakta hai aur aapka bill badha sakta hai! Hamesha key ko Backend Server ('process.env.AI_API_KEY') mein chhupa kar proxy API banao.",
            exampleCode = "// Server-side only (Safe!)\nconst key = process.env.AI_API_KEY;"
        ),
        RevisionFlashcard(
            id = "fc_15",
            moduleTag = "Mod 6 • AI Apps",
            frontTitle = "fetch() POST + JSON",
            frontQuestionHinglish = "App se Backend AI Proxy ko message bhejne ke liye 'fetch()' mein kya 3 cheezein zaroori hoti hain?",
            backAnswerHinglish = "1) method: 'POST', 2) headers: {'Content-Type': 'application/json'}, 3) body: JSON.stringify({ message }). Phir 'await res.json()' se AI ka jawab padhte hain.",
            exampleCode = "const res = await fetch(\"/api/chat\", {\n  method: \"POST\",\n  headers: { \"Content-Type\": \"application/json\" },\n  body: JSON.stringify({ message })\n});"
        ),
        RevisionFlashcard(
            id = "fc_16",
            moduleTag = "Mod 7 • Debug",
            frontTitle = "Optional Chaining (?.)",
            frontQuestionHinglish = "App mein achanak White Screen (TypeError: Cannot read properties of undefined) se kaise bachein?",
            backAnswerHinglish = "Jab data abhi load ho raha ho toh object null/undefined ho sakta hai. 'user.name' ki jagah 'user?.name ?? \"Guest\"' use karo — isse crash nahi hoga!",
            exampleCode = "const displayName = user?.name ?? \"Guest\";"
        ),
        RevisionFlashcard(
            id = "fc_17",
            moduleTag = "Mod 7 • Release",
            frontTitle = ".jks Keystore & Base64",
            frontQuestionHinglish = "Play Store signing ke liye '.jks' Keystore file ko GitHub Actions mein safe kaise store karte hain?",
            backAnswerHinglish = "Keystore file ko kabhi repo mein commit mat karo! Usko Base64 text mein convert karke GitHub Repository Secrets ('KEYSTORE_BASE64') mein save karo aur workflow mein decode karo.",
            exampleCode = "echo \"\${{ secrets.KEYSTORE_BASE64 }}\" | base64 -d > release.jks"
        ),
        RevisionFlashcard(
            id = "fc_18",
            moduleTag = "Mod 7 • Release",
            frontTitle = ".apk vs .aab (bundleRelease)",
            frontQuestionHinglish = "Direct install aur Google Play Store upload ke liye kaunse 2 alag Gradle commands hain?",
            backAnswerHinglish = "Testing/direct share ke liye 'assembleDebug' ya 'assembleRelease' (.apk file). Google Play Store par naya app upload karne ke liye 'bundleRelease' (.aab Android App Bundle) mandatory hai!",
            exampleCode = "./gradlew assembleRelease  # Signed APK\n./gradlew bundleRelease    # Play Store AAB"
        ),
        RevisionFlashcard(
            id = "fc_19",
            moduleTag = "Mod 8 • Plugins",
            frontTitle = "AndroidManifest Permissions",
            frontQuestionHinglish = "Mic, Camera ya Internet chalane ke liye 'AndroidManifest.xml' mein kya add karna zaroori hai?",
            backAnswerHinglish = "Har hardware feature ke liye '<uses-permission>' tag declare karna zaroori hai (jaise INTERNET, RECORD_AUDIO). Sensitive permissions (Mic/Camera) ke liye runtime popup bhi mangna padta hai.",
            exampleCode = "<uses-permission android:name=\"android.permission.RECORD_AUDIO\" />"
        ),
        RevisionFlashcard(
            id = "fc_20",
            moduleTag = "Mod 8 • Security",
            frontTitle = "Firestore Owner Security Rule",
            frontQuestionHinglish = "Har user ko sirf uska apna personal data read/write karne dene ka sahi Firestore Rule kya hai?",
            backAnswerHinglish = "'allow read, write: if true;' bahut khatarnak hai (koi bhi sabka data delete kar sakta hai). Hamesha check karo ki user logged-in hai aur uska uid document owner se match karta hai!",
            exampleCode = "allow read, write: if request.auth != null\n  && request.auth.uid == userId;"
        )
    )

    // Feature 2: 3 Real Mini-App Project Blueprints (Step-by-Step App Builder Mode)
    val miniAppBlueprints: List<MiniAppBlueprint> = listOf(
        MiniAppBlueprint(
            id = "bp_expense",
            title = "Kharcha Book (Expense Tracker)",
            subtitleHinglish = "Daily chai, auto aur kharch track karne wala real interactive mini-app banao — 4 steps mein!",
            previewType = "expense",
            difficulty = "Beginner • Mod 1–2",
            xpReward = 80,
            steps = listOf(
                BlueprintStep(
                    stepNumber = 1,
                    title = "Step 1: Expenses List State Banao",
                    goalHinglish = "React mein expenses ko store karne ke liye empty array state kaise banayenge?",
                    options = listOf(
                        "const [expenses, setExpenses] = useState([]);",
                        "let expenses = []; // bina state ke",
                        "useState = [expenses];"
                    ),
                    correctOptionIndex = 0,
                    explanationHinglish = "Sahi! 'useState([])' ek empty list state banata hai. Jab bhi naya kharcha add hoga, 'setExpenses' UI ko turant update kar dega!",
                    unlockedFeatureLabel = "Expense State Ready"
                ),
                BlueprintStep(
                    stepNumber = 2,
                    title = "Step 2: Naya Kharcha Add Karna",
                    goalHinglish = "Purani list ko bina tode naya expense object add karne ka sahi React tarika kya hai?",
                    options = listOf(
                        "expenses.push(newItem);",
                        "setExpenses([...expenses, newItem]);",
                        "setExpenses(newItem);"
                    ),
                    correctOptionIndex = 1,
                    explanationHinglish = "Ekdam correct! Spread operator '[...expenses, newItem]' purane items copy karke naya item jodta hai, jisse React turant nayi list render karta hai.",
                    unlockedFeatureLabel = "Add Expense Button Unlocked"
                ),
                BlueprintStep(
                    stepNumber = 3,
                    title = "Step 3: Total Kharcha Calculate Karna",
                    goalHinglish = "Saare expenses ka total rupees (₹) nikalne ke liye kaunsa array method best hai?",
                    options = listOf(
                        "expenses.reduce((sum, item) => sum + item.amount, 0)",
                        "expenses.join('+')",
                        "expenses.length * 100"
                    ),
                    correctOptionIndex = 0,
                    explanationHinglish = "Zabardast! '.reduce()' har item ka 'amount' 0 se shuru karke jodta jata hai aur exact total ₹ de deta hai.",
                    unlockedFeatureLabel = "Live Total ₹ Bar Unlocked"
                ),
                BlueprintStep(
                    stepNumber = 4,
                    title = "Step 4: Galti Se Likha Kharcha Delete Karna",
                    goalHinglish = "Kisi specific 'id' wale expense ko list se hatane ka clean React tarika kya hai?",
                    options = listOf(
                        "setExpenses([]);",
                        "delete expenses[id];",
                        "setExpenses(expenses.filter(item => item.id !== id));"
                    ),
                    correctOptionIndex = 2,
                    explanationHinglish = "Pro coder move! '.filter()' sirf un items ko rakhta hai jinka id match nahi karta — selected item cleanly delete ho jata hai!",
                    unlockedFeatureLabel = "Delete Item Button Unlocked"
                )
            )
        ),
        MiniAppBlueprint(
            id = "bp_notes",
            title = "Quick Notes App (Offline Notes)",
            subtitleHinglish = "Searchable offline notes app banao jo phone restart hone par bhi notes yaad rakhe!",
            previewType = "notes",
            difficulty = "Intermediate • Mod 2–5",
            xpReward = 85,
            steps = listOf(
                BlueprintStep(
                    stepNumber = 1,
                    title = "Step 1: Note Input & List State",
                    goalHinglish = "User jo text box mein likhe usko track karne ke liye controlled input state kya hoga?",
                    options = listOf(
                        "const [noteText, setNoteText] = useState(\"\");",
                        "const noteText = document.title;",
                        "var noteText = 0;"
                    ),
                    correctOptionIndex = 0,
                    explanationHinglish = "Sahi! Empty string state 'useState(\"\")' text field ki har keystroke ko cleanly React state mein rakhta hai.",
                    unlockedFeatureLabel = "Note Composer Unlocked"
                ),
                BlueprintStep(
                    stepNumber = 2,
                    title = "Step 2: Empty Note Guard & Save",
                    goalHinglish = "Khali spaces wale blank note ko save hone se kaise rokenge?",
                    options = listOf(
                        "if (noteText.trim() === \"\") return;",
                        "if (noteText == null) save();",
                        "noteText = \"blank\";"
                    ),
                    correctOptionIndex = 0,
                    explanationHinglish = "Perfect! '.trim()' aage-peeche ke extra spaces hata deta hai — agar kuch nahi likha toh function wahin 'return' kar dega.",
                    unlockedFeatureLabel = "Smart Note Save Unlocked"
                ),
                BlueprintStep(
                    stepNumber = 3,
                    title = "Step 3: Offline Save (localStorage)",
                    goalHinglish = "Notes array ko browser/Capacitor ke 'localStorage' mein save karne ke liye kya zaroori hai?",
                    options = listOf(
                        "localStorage.setItem(\"notes\", notes);",
                        "localStorage.setItem(\"notes\", JSON.stringify(notes));",
                        "console.save(notes);"
                    ),
                    correctOptionIndex = 1,
                    explanationHinglish = "Bilkul sahi! 'localStorage' sirf text (String) save karta hai, isliye array ko pehle 'JSON.stringify(notes)' se string banana zaroori hai.",
                    unlockedFeatureLabel = "Offline Auto-Save Badge Unlocked"
                ),
                BlueprintStep(
                    stepNumber = 4,
                    title = "Step 4: Instant Search Filter",
                    goalHinglish = "Capital ya small letters ki tension ke bina notes search karne ka best code kya hai?",
                    options = listOf(
                        "notes.filter(n => n.text.toLowerCase().includes(query.toLowerCase()))",
                        "notes.find(n => n === query)",
                        "notes.sort()"
                    ),
                    correctOptionIndex = 0,
                    explanationHinglish = "Superb! Dono strings ko '.toLowerCase()' karke '.includes()' check karne se case-insensitive instant search kaam karta hai!",
                    unlockedFeatureLabel = "Live Search Bar Unlocked"
                )
            )
        ),
        MiniAppBlueprint(
            id = "bp_aichat",
            title = "Chai-Style AI Chat UI",
            subtitleHinglish = "System prompt, message bubbles, safe backend proxy aur daily limit guard ke saath AI Chat App assemble karo!",
            previewType = "ai_chat",
            difficulty = "Pro Builder • Mod 6–8",
            xpReward = 95,
            steps = listOf(
                BlueprintStep(
                    stepNumber = 1,
                    title = "Step 1: Character System Prompt",
                    goalHinglish = "AI character ko friendly Hinglish Coding Mentor banane ke liye kya pass karte hain?",
                    options = listOf(
                        "const systemPrompt = \"You are a helpful Hinglish coding mentor.\";",
                        "const fontColor = \"green\";",
                        "window.alert(\"Be smart\");"
                    ),
                    correctOptionIndex = 0,
                    explanationHinglish = "Correct! 'systemPrompt' AI ke behavior, tone aur personality ko define karta hai — jaise film ka character script.",
                    unlockedFeatureLabel = "AI Persona Switcher Unlocked"
                ),
                BlueprintStep(
                    stepNumber = 2,
                    title = "Step 2: Chat Messages Array",
                    goalHinglish = "User aur AI dono ke messages dikhane ke liye har message object mein kya fields hone chahiye?",
                    options = listOf(
                        "{ id: Date.now(), role: \"user\", text: input }",
                        "{ color: \"red\" }",
                        "\"just a plain string\""
                    ),
                    correctOptionIndex = 0,
                    explanationHinglish = "Sahi! 'role' ('user' ya 'ai') se decide hota hai ki chat bubble right side (user) dikhega ya left side (AI)!",
                    unlockedFeatureLabel = "Interactive Chat Bubbles Unlocked"
                ),
                BlueprintStep(
                    stepNumber = 3,
                    title = "Step 3: Safe Backend Proxy Fetch",
                    goalHinglish = "App se AI reply mangwane ke liye API call kahan bhejni chahiye?",
                    options = listOf(
                        "fetch(\"https://my-backend.app/api/chat\", { method: \"POST\", body: JSON.stringify({ message }) })",
                        "fetch(\"https://ai.com?key=MY_SECRET_KEY\")",
                        "localStorage.getItem(\"ai_reply\")"
                    ),
                    correctOptionIndex = 0,
                    explanationHinglish = "100% Secure! Request hamesha aapke khud ke Backend Proxy ('/api/chat') par jaani chahiye taaki secret API key kabhi APK mein leak na ho.",
                    unlockedFeatureLabel = "Live Preview Chat Send Unlocked"
                ),
                BlueprintStep(
                    stepNumber = 4,
                    title = "Step 4: Daily Cost & Limit Guard",
                    goalHinglish = "Free users ke liye daily 30-message quota protect karne ka sahi check kya hai?",
                    options = listOf(
                        "if (todayCount >= 30) return showLimitBanner();",
                        "while (true) sendMessage();",
                        "todayCount = 0;"
                    ),
                    correctOptionIndex = 0,
                    explanationHinglish = "Smart architecture! Frontend aur backend dono par daily count check rakhne se aapka AI API bill safe rehta hai aur app scalable banta hai!",
                    unlockedFeatureLabel = "Daily Quota Meter Unlocked"
                )
            )
        )
    )

    // Feature 3: Interactive Bug-Hunt Simulator (3 broken files, 3 real bugs each)
    val bugHuntChallenges: List<BugHuntChallenge> = listOf(
        BugHuntChallenge(
            id = "bh_react",
            title = "Hunt 1: React Profile Crash",
            fileName = "src/components/ProfileCard.jsx",
            contextHinglish = "Is React component mein 3 real bugs chhupe hain (button click update nahi hota, white-screen crash hota hai, aur list key missing hai). Red/buggy lines par tap karke sab fix karo!",
            xpReward = 60,
            codeLines = listOf(
                "import { useState } from \"react\";",
                "export default function ProfileCard({ user, badges }) {",
                "  const [likes, setLikes] = useState(0);",
                "  function addLike() {",
                "    likes = likes + 1;",
                "  }",
                "  return (",
                "    <div className=\"card\">",
                "      <h2>Hello {user.name}</h2>",
                "      <button onClick={addLike}>Likes: {likes}</button>",
                "      {badges.map((badge) => <span>{badge.label}</span>)}",
                "    </div>",
                "  );",
                "}"
            ),
            bugs = listOf(
                BugLineSpec(
                    lineIndex = 4,
                    bugTitle = "Direct State Mutation",
                    hintHinglish = "React mein 'const likes' ko seedha change karne se error aata hai aur screen refresh nahi hoti!",
                    fixOptions = listOf(
                        "setLikes(likes + 1);",
                        "likes++;",
                        "useState(likes + 1);"
                    ),
                    correctFixIndex = 0,
                    fixedLineCode = "    setLikes(likes + 1);",
                    explanationHinglish = "Fixed! Hamesha state setter 'setLikes(likes + 1)' use karo taaki React UI re-render kare."
                ),
                BugLineSpec(
                    lineIndex = 8,
                    bugTitle = "Null/Undefined White Screen Crash",
                    hintHinglish = "Agar 'user' data abhi load nahi hua (undefined hai) toh 'user.name' app ko white-screen crash kar dega!",
                    fixOptions = listOf(
                        "<h2>Hello {user.name.toUpperCase()}</h2>",
                        "<h2>Hello {user?.name ?? \"Guest\"}</h2>",
                        "<h2>Hello {name}</h2>"
                    ),
                    correctFixIndex = 1,
                    fixedLineCode = "      <h2>Hello {user?.name ?? \"Guest\"}</h2>",
                    explanationHinglish = "Fixed! Optional chaining '?.' aur fallback '?? \"Guest\"' se app kabhi undefined data par crash nahi hoga."
                ),
                BugLineSpec(
                    lineIndex = 10,
                    bugTitle = "Missing List 'key' Prop",
                    hintHinglish = "'.map()' ke andar har element par unique 'key' dena zaroori hai!",
                    fixOptions = listOf(
                        "{badges.map((badge) => <span key={badge.id}>{badge.label}</span>)}",
                        "{badges.map((badge) => <span id=\"same\">{badge.label}</span>)}",
                        "{badges.forEach((badge) => <span>{badge.label}</span>)}"
                    ),
                    correctFixIndex = 0,
                    fixedLineCode = "      {badges.map((badge) => <span key={badge.id}>{badge.label}</span>)}",
                    explanationHinglish = "Fixed! Unique 'key={badge.id}' lagane se React list updates fast aur bug-free ho jate hain."
                )
            )
        ),
        BugHuntChallenge(
            id = "bh_yaml",
            title = "Hunt 2: Broken APK Workflow",
            fileName = ".github/workflows/build-apk.yml",
            contextHinglish = "Yeh GitHub Actions workflow 3 real reasons se fail ho raha hai (hardcoded password, Permission denied, aur galat APK upload path). Teeno bugs dhoondh kar fix karo!",
            xpReward = 65,
            codeLines = listOf(
                "name: Release APK Build",
                "on: [workflow_dispatch]",
                "jobs:",
                "  build:",
                "    runs-on: ubuntu-latest",
                "    steps:",
                "      - uses: actions/checkout@v4",
                "      - name: Decode Keystore",
                "        env:",
                "          STORE_PASS: \"MySecretPass123\"",
                "      - name: Build APK",
                "        run: cd android && ./gradlew assembleDebug",
                "      - uses: actions/upload-artifact@v4",
                "        with:",
                "          name: MyApp-APK",
                "          path: android/apk/my-app.apk"
            ),
            bugs = listOf(
                BugLineSpec(
                    lineIndex = 9,
                    bugTitle = "Hardcoded Secret Password",
                    hintHinglish = "YAML mein asli password plain text mein likhne se poora GitHub repo usse dekh lega!",
                    fixOptions = listOf(
                        "STORE_PASS: \${{ secrets.KEYSTORE_PASSWORD }}",
                        "STORE_PASS: \"123456\"",
                        "STORE_PASS: null"
                    ),
                    correctFixIndex = 0,
                    fixedLineCode = "          STORE_PASS: \${{ secrets.KEYSTORE_PASSWORD }}",
                    explanationHinglish = "Fixed! Passwords aur keystore keys hamesha GitHub Secrets ('\${{ secrets... }}') se inject karo."
                ),
                BugLineSpec(
                    lineIndex = 11,
                    bugTitle = "gradlew Permission Denied",
                    hintHinglish = "Ubuntu runner par './gradlew' chalane se pehle execute permission dena bhool gaye!",
                    fixOptions = listOf(
                        "run: cd android && rm gradlew",
                        "run: cd android && chmod +x gradlew && ./gradlew assembleDebug",
                        "run: gradle.exe build"
                    ),
                    correctFixIndex = 1,
                    fixedLineCode = "        run: cd android && chmod +x gradlew && ./gradlew assembleDebug",
                    explanationHinglish = "Fixed! 'chmod +x gradlew' lagate hi Linux runner par Gradle bina Permission Denied error ke chal jayega."
                ),
                BugLineSpec(
                    lineIndex = 15,
                    bugTitle = "Wrong APK Output Path",
                    hintHinglish = "Gradle debug APK ko 'android/apk/my-app.apk' mein nahi banata — exact Gradle output path select karo!",
                    fixOptions = listOf(
                        "path: dist/app.apk",
                        "path: android/app/build/outputs/apk/debug/app-debug.apk",
                        "path: package.json"
                    ),
                    correctFixIndex = 1,
                    fixedLineCode = "          path: android/app/build/outputs/apk/debug/app-debug.apk",
                    explanationHinglish = "Fixed! Exact path dene par GitHub Actions turant downloadable APK artifact upload kar dega."
                )
            )
        ),
        BugHuntChallenge(
            id = "bh_ai_security",
            title = "Hunt 3: AI Key Leak & Open DB",
            fileName = "api/chat.ts & firestore.rules",
            contextHinglish = "Is production AI app mein 3 dangerous security bugs hain (key leak, unlimited bill risk, aur open database rule). Teeno ko fix karke app ko hack-proof banao!",
            xpReward = 70,
            codeLines = listOf(
                "// 1. AI Backend Proxy",
                "const apiKey = \"AIzaSy-EXPOSED-PUBLIC-KEY\";",
                "export async function handleChat(req, res) {",
                "  const { message, todayCount } = req.body;",
                "  // TODO: daily limit check missing",
                "  const reply = await askModel(apiKey, message);",
                "  return res.status(200).json({ reply });",
                "}",
                "// 2. Firestore Security Rule",
                "match /users/{userId}/chats/{chatId} {",
                "  allow read, write: if true;",
                "}"
            ),
            bugs = listOf(
                BugLineSpec(
                    lineIndex = 1,
                    bugTitle = "Hardcoded Exposed API Key",
                    hintHinglish = "Source code mein direct API key likhne se koi bhi usse steal karke aapka quota uda sakta hai!",
                    fixOptions = listOf(
                        "const apiKey = process.env.AI_API_KEY; // Server-only!",
                        "const apiKey = \"12345\";",
                        "window.apiKey = \"secret\";"
                    ),
                    correctFixIndex = 0,
                    fixedLineCode = "const apiKey = process.env.AI_API_KEY; // Server-only!",
                    explanationHinglish = "Fixed! Environment variable 'process.env.AI_API_KEY' se key sirf secure server par rehti hai."
                ),
                BugLineSpec(
                    lineIndex = 4,
                    bugTitle = "Missing Daily Rate Limit",
                    hintHinglish = "Agar koi bot 10,000 requests bhej de toh aapka API bill aasman chhoo lega — daily limit guard lagao!",
                    fixOptions = listOf(
                        "console.log(todayCount);",
                        "if (todayCount >= 30) return res.status(429).json({ error: \"Limit reached\" });",
                        "todayCount = 999;"
                    ),
                    correctFixIndex = 1,
                    fixedLineCode = "  if (todayCount >= 30) return res.status(429).json({ error: \"Limit reached\" });",
                    explanationHinglish = "Fixed! HTTP 429 (Too Many Requests) guard lagane se aapka API budget safe rehta hai."
                ),
                BugLineSpec(
                    lineIndex = 10,
                    bugTitle = "Insecure Public Database Rule",
                    hintHinglish = "'allow read, write: if true;' ka matlab hai duniya ka koi bhi insaan kisi ki bhi private chat padh ya delete kar sakta hai!",
                    fixOptions = listOf(
                        "allow read, write: if false;",
                        "allow read, write: if request.auth != null && request.auth.uid == userId;",
                        "allow write: if true;"
                    ),
                    correctFixIndex = 1,
                    fixedLineCode = "  allow read, write: if request.auth != null && request.auth.uid == userId;",
                    explanationHinglish = "Fixed! Zero-trust rule ensure karta hai ki sirf authenticated owner hi apni chats access kar sake."
                )
            )
        )
    )

    // Feature 6: 14-Step Play Store Ready App Launch Checklist
    val launchChecklistItems: List<LaunchChecklistItem> = listOf(
        // Stage 1: Code & Mobile UX
        LaunchChecklistItem(
            id = "chk_01",
            stageNumber = 1,
            stageTitle = "Stage 1: Code & Mobile UX",
            title = "Unique applicationId / appId set kiya",
            hinglishTip = "Har Android app ka unique ID hona chahiye (jaise com.yourname.appname) — Play Store par duplicate ID reject ho jata hai."
        ),
        LaunchChecklistItem(
            id = "chk_02",
            stageNumber = 1,
            stageTitle = "Stage 1: Code & Mobile UX",
            title = "Custom Adaptive App Icon & Short App Name",
            hinglishTip = "Default green Android robot icon hatao! Apna clean icon lagao aur App Name 1–2 shabd (<=30 chars) rakho taaki home screen par katega nahi."
        ),
        LaunchChecklistItem(
            id = "chk_03",
            stageNumber = 1,
            stageTitle = "Stage 1: Code & Mobile UX",
            title = "Light & Dark Mode + Safe-Area Spacing Tested",
            hinglishTip = "Status bar (camera notch) aur bottom navigation bar se text overlap nahi hona chahiye. Dono themes mein text clearly readable rakho."
        ),
        LaunchChecklistItem(
            id = "chk_04",
            stageNumber = 1,
            stageTitle = "Stage 1: Code & Mobile UX",
            title = "Touch Targets >= 48dp & Back Button Handled",
            hinglishTip = "Saare buttons ungli se aasani se dabne chahiye aur Android Back button dabane par app achanak band hone ke bajay pichhli screen par jaye."
        ),

        // Stage 2: Debugging & Testing
        LaunchChecklistItem(
            id = "chk_05",
            stageNumber = 2,
            stageTitle = "Stage 2: Debugging & Testing",
            title = "Offline / Airplane Mode Crash Check",
            hinglishTip = "Phone ka internet band karke har screen khol kar dekho — app bina freeze ya white-screen crash ke chalna chahiye."
        ),
        LaunchChecklistItem(
            id = "chk_06",
            stageNumber = 2,
            stageTitle = "Stage 2: Debugging & Testing",
            title = "Null/Undefined & Empty Input Edge Cases Tested",
            hinglishTip = "Khali text box submit karke ya special symbols (\" ' { }) daal kar test karo ki koi crash toh nahi ho raha."
        ),
        LaunchChecklistItem(
            id = "chk_07",
            stageNumber = 2,
            stageTitle = "Stage 2: Debugging & Testing",
            title = "Automated Unit Tests & Debug APK Verified",
            hinglishTip = "GitHub Actions mein './gradlew :app:testDebugUnitTest' aur './gradlew assembleDebug' dono green tick pass hone chahiye!"
        ),

        // Stage 3: Keystore & Security
        LaunchChecklistItem(
            id = "chk_08",
            stageNumber = 3,
            stageTitle = "Stage 3: Keystore & Security",
            title = "Zero Hardcoded API Keys in Repository",
            hinglishTip = "Poora code check karo ki koi API key, password ya .jks file GitHub par plain text mein push na hui ho."
        ),
        LaunchChecklistItem(
            id = "chk_09",
            stageNumber = 3,
            stageTitle = "Stage 3: Keystore & Security",
            title = "Release .jks Keystore Generated & Backed Up",
            hinglishTip = "Apni Release Keystore file aur passwords ko safe private backup mein rakho — kho jaane par Play Store par app update nahi kar paoge!"
        ),
        LaunchChecklistItem(
            id = "chk_10",
            stageNumber = 3,
            stageTitle = "Stage 3: Keystore & Security",
            title = "Keystore Base64 Stored in GitHub Secrets",
            hinglishTip = "GitHub Repo → Settings → Secrets → Actions mein KEYSTORE_BASE64, KEYSTORE_PASSWORD, KEY_ALIAS aur KEY_PASSWORD save karo."
        ),
        LaunchChecklistItem(
            id = "chk_11",
            stageNumber = 3,
            stageTitle = "Stage 3: Keystore & Security",
            title = "Least-Privilege Android Permissions Only",
            hinglishTip = "AndroidManifest.xml mein sirf wahi permissions rakho jo app sach mein use karta hai (faltu Storage/Location permissions Play Store reject kar sakta hai)."
        ),

        // Stage 4: Play Store Release
        LaunchChecklistItem(
            id = "chk_12",
            stageNumber = 4,
            stageTitle = "Stage 4: Play Store .aab Release",
            title = "versionCode & versionName Updated",
            hinglishTip = "Har naye Play Store update ke liye 'versionCode' ko +1 badhao (e.g., 1 -> 2) aur 'versionName' update karo (e.g., \"1.1.0\")."
        ),
        LaunchChecklistItem(
            id = "chk_13",
            stageNumber = 4,
            stageTitle = "Stage 4: Play Store .aab Release",
            title = "Signed Release .aab Built (bundleRelease)",
            hinglishTip = "Play Store naye apps ke liye signed '.aab' file mangta hai — './gradlew bundleRelease' se app-release.aab generate karo."
        ),
        LaunchChecklistItem(
            id = "chk_14",
            stageNumber = 4,
            stageTitle = "Stage 4: Play Store .aab Release",
            title = "Privacy Policy URL & Store Screenshots Ready",
            hinglishTip = "Play Console par Data Safety form, Privacy Policy link, Feature Graphic (1024x500) aur clean phone screenshots upload karke rollout kar do!"
        )
    )
}
