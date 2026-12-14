package com.example.data

object CurriculumModules1To3 {

    val module1 = AcademyModule(
        id = "mod_1",
        number = 1,
        title = "Coding Basics",
        hinglishSubtitle = "Variables, if/else, loops, functions & project folder structure",
        iconKey = "rocket",
        badgeLabel = "Basics",
        moduleMiniTask = ModuleCapstoneTask(
            id = "cap_mod_1",
            moduleId = "mod_1",
            title = "Module 1 Task: Pass/Fail Score Checker",
            taskBriefHinglish = "Ek chhota JS code complete karo jisme 'score' variable 80 ho aur 'if' condition check kare ki score >= 50 hai toh console.log(\"Pass\") print ho.",
            starterCode = "let score = 80;\nif (score >= 50) {\n  // Yahan Pass print karo\n}",
            language = "js",
            requiredTokens = listOf("score", "if", "console.log", "Pass"),
            hintHinglish = "if block ke andar `console.log(\"Pass\");` likhna hai!",
            solutionCode = "let score = 80;\nif (score >= 50) {\n  console.log(\"Pass\");\n}"
        ),
        lessons = listOf(
            Lesson(
                id = "m1_l1",
                moduleId = "mod_1",
                lessonNumber = 1,
                title = "How Code Works & Variables",
                durationMinutes = 3,
                summaryHinglish = "Code ka matlab computer ko step-by-step exact instructions dena hota hai. Aur 'Variable' ek labelled dabba hota hai jisme hum naam, score ya message store karte hain.",
                indianAnalogyTitle = "Chai Recipe & Kitchen ke Dabbe",
                indianAnalogyBody = "Jaise kitchen mein 'Cheeni' aur 'Chai Patti' ke alag dabbe hote hain, waise hi code mein 'const' (fix dabba) aur 'let' (badalne wala dabba) variables hote hain. Computer upar se neeche ek-ek line padh kar kaam karta hai.",
                keyPoints = listOf(
                    "const: Aisa dabba jiski value fix rehti hai (jaise appName = \"CodeForge\").",
                    "let: Aisa dabba jiski value baad mein badal sakti hai (jaise xp = 0 se xp = 50).",
                    "Strings hamesha quotes \"...\" mein likhte hain, aur numbers bina quotes ke."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Variable", "Data store karne ka naam wala dabba (let / const)."),
                    GlossaryTerm("String", "Text value jo double quotes \"...\" ke andar hoti hai."),
                    GlossaryTerm("console.log()", "Terminal ya output screen par result print karne ka command.")
                ),
                codeFileName = "variables.js",
                codeLines = listOf(
                    CodeLine(1, "const appName = \"CodeForge\";", "'const' se fix dabba bana jisme app ka naam save ho gaya."),
                    CodeLine(2, "let xp = 20;", "'let' dabba banaya jisme shuruati XP 20 rakha."),
                    CodeLine(3, "xp = xp + 30;", "Purane 20 mein 30 joda — ab xp ki nayi value 50 ho gayi!"),
                    CodeLine(4, "console.log(appName + \" XP: \" + xp);", "Output screen par 'CodeForge XP: 50' print karega.")
                ),
                executionTrace = ExecutionTrace(
                    title = "Trace: Variable Kaise Badalta Hai",
                    codeLines = listOf(
                        "const appName = \"CodeForge\";",
                        "let xp = 20;",
                        "xp = xp + 30;",
                        "console.log(appName + \" XP: \" + xp);"
                    ),
                    steps = listOf(
                        TraceStep(0, mapOf("appName" to "\"CodeForge\""), "", "Line 1 chali: appName dabbe mein \"CodeForge\" save hua."),
                        TraceStep(1, mapOf("appName" to "\"CodeForge\"", "xp" to "20"), "", "Line 2 chali: xp dabbe mein 20 store hua."),
                        TraceStep(2, mapOf("appName" to "\"CodeForge\"", "xp" to "50"), "", "Line 3 chali: 20 + 30 = 50! Ab xp update ho kar 50 ho gaya."),
                        TraceStep(3, mapOf("appName" to "\"CodeForge\"", "xp" to "50"), "CodeForge XP: 50", "Line 4 chali: Output screen par final message print hua!")
                    )
                ),
                miniTask = MiniTask(
                    title = "Choose the Right Keyword",
                    promptHinglish = "Agar aapke XP points baar-baar badhne wale hain, toh variable banane ke liye kya use karoge?",
                    brokenOrBlankSnippet = "___ xp = 0;\nxp = xp + 50;",
                    options = listOf("let", "const", "fix", "stop"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Perfect! Jo value aage badalni ho uske liye hamesha 'let' use karte hain.",
                    wrongFeedbackHinglish = "'const' ki value badal nahi sakti — badalne wale number ke liye 'let' lagao!"
                ),
                readAloudScript = "Module 1, Lesson 1: How Code Works and Variables. Variable ek kitchen ke dabbe jaisa hota hai. Fix value ke liye const lagate hain aur badalne wali value jaise XP ke liye let use karte hain."
            ),
            Lesson(
                id = "m1_l2",
                moduleId = "mod_1",
                lessonNumber = 2,
                title = "Conditions (if/else) & Loops",
                durationMinutes = 4,
                summaryHinglish = "App ko smart banane ke liye hum 'if/else' se faisla lena sikhate hain, aur 'for' loop se ek hi kaam baar-baar bina thake karwate hain.",
                indianAnalogyTitle = "Traffic Signal (if/else) & Chakkar Lagana (Loop)",
                indianAnalogyBody = "Traffic light agar GREEN hai ('if') toh gaadi chalao, warna ('else') ruk jao! Aur agar maidan ke 3 chakkar lagane hain toh 3 baar alag code likhne ke bajaye ek 'for' loop chala do — computer khud 1, 2, 3 gin kar kaam kar dega.",
                keyPoints = listOf(
                    "if (condition) { ... } else { ... } — Sahi hone par pehla block, galat hone par else block chalta hai.",
                    "for (let i = 1; i <= 3; i++) — Ek kaam ko exact 3 baar repeat karta hai.",
                    "Comparison signs: '===' (barabar hai?), '>=' (bada ya barabar?), '<' (chhota)."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("if / else", "Condition check karke do raaston mein se ek chunna."),
                    GlossaryTerm("Loop (for)", "Ek hi code ko baar-baar repeat chalane wali machine."),
                    GlossaryTerm("Boolean", "Sirf do hi jawab: true (sach) ya false (jhooth).")
                ),
                codeFileName = "conditions_loops.js",
                codeLines = listOf(
                    CodeLine(1, "let battery = 15;", "Phone ki battery 15 percent set ki."),
                    CodeLine(2, "if (battery < 20) {", "Check karo: kya battery 20 se kam hai? (15 < 20 -> TRUE!)"),
                    CodeLine(3, "  console.log(\"Charge phone!\");", "Condition true hai, isliye yeh warning print hogi."),
                    CodeLine(4, "} else {", "Agar battery 20 ya zyada hoti toh neeche wala chalta."),
                    CodeLine(5, "  console.log(\"Battery OK\");", "Yeh line skip ho jayegi kyunki if block chal chuka hai."),
                    CodeLine(6, "}", "if/else block khatam.")
                ),
                executionTrace = ExecutionTrace(
                    title = "Trace: if/else Faisla Kaise Leta Hai",
                    codeLines = listOf(
                        "let battery = 15;",
                        "if (battery < 20) {",
                        "  console.log(\"Charge phone!\");",
                        "} else { console.log(\"Battery OK\"); }"
                    ),
                    steps = listOf(
                        TraceStep(0, mapOf("battery" to "15"), "", "battery mein 15 store hua."),
                        TraceStep(1, mapOf("battery" to "15", "battery < 20" to "true"), "", "Check hua: 15 < 20 true hai! Ab andar jayenge."),
                        TraceStep(2, mapOf("battery" to "15"), "Charge phone!", "Warning print hui aur else wala hissa skip ho gaya!")
                    )
                ),
                miniTask = MiniTask(
                    title = "Complete the Condition",
                    promptHinglish = "Agar score 50 se kam ho toh 'Try Again' print karne ke liye kaunsa keyword lagta hai?",
                    brokenOrBlankSnippet = "if (score >= 50) {\n  console.log(\"Pass\");\n} ____ {\n  console.log(\"Try Again\");\n}",
                    options = listOf("else", "loop", "next", "stop"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Shabaash! Jab 'if' condition false ho, toh 'else' block chalta hai.",
                    wrongFeedbackHinglish = "'if' ka partner hamesha 'else' hota hai!"
                ),
                readAloudScript = "Lesson 2: Conditions and Loops. if aur else traffic signal ki tarah faisla lete hain. Aur for loop ek hi kaam ko kai baar automatic repeat karta hai."
            ),
            Lesson(
                id = "m1_l3",
                moduleId = "mod_1",
                lessonNumber = 3,
                title = "Functions (Reusable Shortcuts)",
                durationMinutes = 3,
                summaryHinglish = "Function code ka ek reusable packet hota hai. Ek baar kaam define kar do, phir jab zaroorat ho bas uska naam bula kar chala lo!",
                indianAnalogyTitle = "Mixer Grinder ka Button",
                indianAnalogyBody = "Har baar chutney peesne ke liye nayi machine nahi banate — bas Mixer ke andar saaman (input/parameter) daalo, button dabao (call function), aur taiyar chutney (return output) mil jaati hai!",
                keyPoints = listOf(
                    "function greet(name) { ... } — 'name' ek input parameter hai.",
                    "return — Function apna final result wapas bhejta hai.",
                    "Arrow function shortcut: const add = (a, b) => a + b; (React mein bahut use hota hai!)."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Function", "Naam wala reusable code block jo input le kar output deta hai."),
                    GlossaryTerm("Parameter", "Function ke brackets () mein diya gaya input data."),
                    GlossaryTerm("Arrow (=>)", "Modern JavaScript mein chhota function likhne ka style.")
                ),
                codeFileName = "functions.js",
                codeLines = listOf(
                    CodeLine(1, "function addXp(oldXp, bonus) {", "addXp naam ka function banaya jo 2 numbers leta hai."),
                    CodeLine(2, "  return oldXp + bonus;", "Dono ko jod kar final answer wapas (return) kar deta hai."),
                    CodeLine(3, "}", "Function definition khatam."),
                    CodeLine(4, "const total = addXp(100, 50);", "Function ko call kiya: 100 + 50 = 150 total mein aa gaya!"),
                    CodeLine(5, "console.log(total);", "Screen par 150 print hoga.")
                ),
                miniTask = MiniTask(
                    title = "Return the Answer",
                    promptHinglish = "Function se result bahar bhejne ke liye kaunsa keyword use hota hai?",
                    brokenOrBlankSnippet = "function double(n) {\n  ______ n * 2;\n}",
                    options = listOf("return", "break", "push", "import"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Ekdam correct! 'return' function ka calculated result wapas bhejta hai.",
                    wrongFeedbackHinglish = "Result wapas dene ke liye 'return' keyword lagta hai!"
                ),
                readAloudScript = "Lesson 3: Functions. Function mixer grinder jaisa hota hai — input do, chalao, aur return se output le lo. Modern JavaScript mein arrow function bhi use hota hai."
            ),
            Lesson(
                id = "m1_l4",
                moduleId = "mod_1",
                lessonNumber = 4,
                title = "Project Folders (index.html & package.json)",
                durationMinutes = 4,
                summaryHinglish = "Har modern app project mein alag folders aur files ka fixed role hota hai — jaise index.html (gate), src/ (asli code), dist/ (final build), aur package.json (tools ki list).",
                indianAnalogyTitle = "Kirana Dukaan ki Rashan List",
                indianAnalogyBody = "'package.json' project ki master rashan list hai — isme likha hota hai kaun-kaun se tools (React, Vite, Capacitor) install karne hain aur 'npm run build' se kya chalega. 'src/' aapka kitchen hai aur 'dist/' packed tiffin!",
                keyPoints = listOf(
                    "index.html: App ka entry gate jahan <div id=\"root\"></div> hota hai.",
                    "package.json: Dependencies (@capacitor/core, react) aur scripts ('build': 'vite build').",
                    "capacitor.config.ts: Android appId ('com.codeforge.academy'), appName aur webDir ('dist')."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("package.json", "Project ki master file: naam, scripts aur dependencies."),
                    GlossaryTerm("webDir: 'dist'", "Vite build ka output folder jahan se Capacitor APK banata hai."),
                    GlossaryTerm("npm install", "package.json padh kar saari libraries download karne ka command.")
                ),
                codeFileName = "package.json",
                codeLines = listOf(
                    CodeLine(1, "{", "JSON file curly bracket '{' se start hoti hai."),
                    CodeLine(2, "  \"name\": \"codeforge-academy\",", "Project ka unique lowercase naam."),
                    CodeLine(3, "  \"scripts\": { \"build\": \"vite build\" },", "'npm run build' chalane par Vite app ko 'dist/' mein pack karega."),
                    CodeLine(4, "  \"dependencies\": {", "Project ko chalane ke liye zaroori packages:"),
                    CodeLine(5, "    \"@capacitor/core\": \"^6.1.0\",", "Web app ko Android se jodne wala Capacitor core."),
                    CodeLine(6, "    \"@capacitor/android\": \"^6.1.0\"", "Android project folder aur Gradle bridge banane wala package."),
                    CodeLine(7, "  }", "Dependencies band."),
                    CodeLine(8, "}", "package.json khatam.")
                ),
                miniTask = MiniTask(
                    title = "Master List File",
                    promptHinglish = "Capacitor packages aur build scripts kis file mein likhe hote hain?",
                    brokenOrBlankSnippet = "Project ki master list = ____________",
                    options = listOf("package.json", "index.html", "photo.png", "notes.txt"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Bahut badhiya! Saare packages aur scripts 'package.json' mein hote hain.",
                    wrongFeedbackHinglish = "Yaad rakho: dependencies aur scripts hamesha 'package.json' mein milte hain."
                ),
                readAloudScript = "Lesson 4: Project Folders. index dot html app ka darwaza hai, src folder mein code hota hai, aur package dot json mein saare tools aur build scripts likhi hoti hain."
            )
        )
    )

    val module2 = AcademyModule(
        id = "mod_2",
        number = 2,
        title = "Web & App Code Structure",
        hinglishSubtitle = "HTML, CSS, JavaScript & React components / useState breakdown",
        iconKey = "code",
        badgeLabel = "Web & React",
        moduleMiniTask = ModuleCapstoneTask(
            id = "cap_mod_2",
            moduleId = "mod_2",
            title = "Module 2 Task: Build a Click-Counter Button",
            taskBriefHinglish = "React mein ek click counter component complete karo jisme 'useState(0)' ho aur button click par 'setCount(count + 1)' chale!",
            starterCode = "const [count, setCount] = useState(0);\nreturn (\n  <button onClick={() => /* yahan count badhao */}>\n    Clicks: {count}\n  </button>\n);",
            language = "js",
            requiredTokens = listOf("useState", "setCount", "count + 1", "onClick"),
            hintHinglish = "onClick ke andar `setCount(count + 1)` likho taaki har click par number badhe!",
            solutionCode = "const [count, setCount] = useState(0);\nreturn (\n  <button onClick={() => setCount(count + 1)}>\n    Clicks: {count}\n  </button>\n);"
        ),
        lessons = listOf(
            Lesson(
                id = "m2_l1",
                moduleId = "mod_2",
                lessonNumber = 1,
                title = "HTML — The App Skeleton",
                durationMinutes = 3,
                summaryHinglish = "HTML screen ka structure banata hai: heading kahan hogi, text kahan hoga aur button kahan dikhega.",
                indianAnalogyTitle = "Ghar ki Eent aur Deewar",
                indianAnalogyBody = "Pehle ghar ka sirf dhaancha (structure) banta hai — kamra, khidki, darwaza. HTML bilkul wahi structure hai! React apps mein index.html ke andar '<div id=\"root\"></div>' hota hai jahan poora app mount hota hai.",
                keyPoints = listOf(
                    "Har HTML tag <> mein khulta hai aur </> se band hota hai.",
                    "<h1> heading ke liye, <p> paragraph ke liye, <button> clickable button ke liye.",
                    "index.html sirf ek baar load hota hai, uske baad React sab screens sambhalta hai."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("HTML", "Web page ka basic skeleton banane wali markup language."),
                    GlossaryTerm("<div id=\"root\">", "Khali box jahan poora React app aakar baith jaata hai.")
                ),
                codeFileName = "index.html",
                codeLines = listOf(
                    CodeLine(1, "<!DOCTYPE html>", "Browser/Android WebView ko batata hai ki yeh modern HTML5 hai."),
                    CodeLine(2, "<html lang=\"en\">", "Poora document is tag ke andar hota hai."),
                    CodeLine(3, "  <head><title>CodeForge Academy</title></head>", "App ka title aur mobile viewport setup yahan hota hai."),
                    CodeLine(4, "  <body>", "User ko jo bhi dikhta hai wo body ke andar rehta hai."),
                    CodeLine(5, "    <div id=\"root\"></div>", "React yahan apna poora interactive app render karta hai."),
                    CodeLine(6, "    <script type=\"module\" src=\"/src/main.tsx\"></script>", "Yeh script hamare React code ko start karti hai."),
                    CodeLine(7, "  </body></html>", "HTML file khatam.")
                ),
                miniTask = MiniTask(
                    title = "Mount Point Box",
                    promptHinglish = "React app index.html mein kis id wale div ke andar load hota hai?",
                    brokenOrBlankSnippet = "<div id=\"____\"></div>",
                    options = listOf("root", "header", "video", "apk"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Sahi jawab! '<div id=\"root\">' ke andar hi React render hota hai.",
                    wrongFeedbackHinglish = "Main container ka naam hamesha 'root' hota hai!"
                ),
                readAloudScript = "Module 2, Lesson 1: HTML app ka dhaancha hai. index dot html mein div id root ke andar poora React app load hota hai."
            ),
            Lesson(
                id = "m2_l2",
                moduleId = "mod_2",
                lessonNumber = 2,
                title = "CSS & Tailwind — Design & Mobile Safe Areas",
                durationMinutes = 3,
                summaryHinglish = "CSS aur Tailwind app ko sundar banate hain: Light/Dark mode colors, rounded cards, padding aur mobile par zero horizontal overflow.",
                indianAnalogyTitle = "Ghar ka Paint, Lighting & Interior",
                indianAnalogyBody = "Eent ka ghar ban gaya (HTML), ab us par smooth paint aur warm lighting lagana hi CSS/Tailwind hai! Mobile par notch aur bottom bar se button na kate, yeh safe-area padding sambhalti hai.",
                keyPoints = listOf(
                    "Tailwind mein class likh kar design banta hai: 'p-4 rounded-xl bg-slate-900'.",
                    "overflow-x: hidden se phone par galti se side-scroll nahi hota.",
                    "Dark mode aur Light mode dono mein text aur background ka contrast high rakhna chahiye."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Tailwind CSS", "Chhote utility classes (p-4, text-lg) se tez UI styling."),
                    GlossaryTerm("Safe Area Insets", "Camera notch aur bottom gesture bar se content bachane ka space.")
                ),
                codeFileName = "CardStyle.css",
                codeLines = listOf(
                    CodeLine(1, ".lesson-card {", "Ek lesson card ka style block start."),
                    CodeLine(2, "  padding: 16px;", "Andar se 16px ki khuli jagah taaki text border se na chipke."),
                    CodeLine(3, "  border-radius: 18px;", "Card ke kone smooth aur gol banata hai."),
                    CodeLine(4, "  overflow-x: hidden;", "Mobile screen par horizontal overflow rokta hai."),
                    CodeLine(5, "}", "Style rule band.")
                ),
                miniTask = MiniTask(
                    title = "Prevent Side Overflow",
                    promptHinglish = "Mobile screen par side-to-side overflow rokne ke liye kaunsi CSS property lagti hai?",
                    brokenOrBlankSnippet = "body { _________: hidden; }",
                    options = listOf("overflow-x", "font-weight", "color", "z-index"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Mast! 'overflow-x: hidden' mobile layout ko bilkul steady rakhta hai.",
                    wrongFeedbackHinglish = "Horizontal axis 'x' hoti hai, isliye 'overflow-x: hidden' use karo!"
                ),
                readAloudScript = "Lesson 2: CSS aur Tailwind app ka design aur colors banate hain. Safe area padding se notch aur bottom navigation bar se screen cut nahi hoti."
            ),
            Lesson(
                id = "m2_l3",
                moduleId = "mod_2",
                lessonNumber = 3,
                title = "React Components & useState",
                durationMinutes = 4,
                summaryHinglish = "React mein screen ko Lego blocks (Components) mein banate hain. Aur 'useState' app ki live memory hoti hai — jaise hi state badalti hai, screen apne aap update ho jaati hai!",
                indianAnalogyTitle = "Cricket Scoreboard (useState)",
                indianAnalogyBody = "Stadium ke scoreboard par jaise hi chauka lagta hai, operator button dabata hai (`setScore(score + 4)`) aur poori screen turant naya score dikhati hai. React mein `useState` bilkul wahi live scoreboard hai!",
                keyPoints = listOf(
                    "const [count, setCount] = useState(0) — 'count' current value hai, 'setCount' use badalne ka button hai.",
                    "Kabhi bhi 'count = count + 1' mat likho — hamesha 'setCount(count + 1)' call karo!",
                    "Component ka naam hamesha Capital letter se shuru hota hai (jaise CounterButton)."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Component", "Reusable UI building block (Card, Button, NavBar)."),
                    GlossaryTerm("useState", "React hook jo screen ka live badalne wala data yaad rakhta hai."),
                    GlossaryTerm("Re-render", "State badalte hi React ka screen ko automatically refresh karna.")
                ),
                codeFileName = "CounterButton.tsx",
                codeLines = listOf(
                    CodeLine(1, "import { useState } from 'react';", "React se live memory tool 'useState' import kiya."),
                    CodeLine(2, "export function CounterButton() {", "Reusable component banaya (Capital letter se start)."),
                    CodeLine(3, "  const [count, setCount] = useState(0);", "Shuruati count 0 set kiya aur update karne ke liye setCount mila."),
                    CodeLine(4, "  return (", "UI layout return karna start."),
                    CodeLine(5, "    <button onClick={() => setCount(count + 1)}>", "Button dabane par setCount purane count mein +1 jodega."),
                    CodeLine(6, "      Clicked {count} times", "Screen par live updated count dikhega."),
                    CodeLine(7, "    </button>", "Button band."),
                    CodeLine(8, "  );", "Return band."),
                    CodeLine(9, "}", "Component band.")
                ),
                executionTrace = ExecutionTrace(
                    title = "Trace: useState Button Click",
                    codeLines = listOf(
                        "const [count, setCount] = useState(0);",
                        "// User taps button -> onClick runs",
                        "setCount(count + 1);",
                        "// React re-renders: Clicked {count} times"
                    ),
                    steps = listOf(
                        TraceStep(0, mapOf("count" to "0"), "UI: Clicked 0 times", "Pehli baar screen khuli: count = 0."),
                        TraceStep(1, mapOf("count" to "0", "event" to "onClick"), "UI: Clicked 0 times", "User ne button par tap kiya!"),
                        TraceStep(2, mapOf("count" to "1"), "UI updating...", "setCount(0 + 1) chala -> state 1 ho gayi."),
                        TraceStep(3, mapOf("count" to "1"), "UI: Clicked 1 times", "React ne screen refresh ki — ab 'Clicked 1 times' dikh raha hai!")
                    )
                ),
                miniTask = MiniTask(
                    title = "Update State Properly",
                    promptHinglish = "React mein 'count' ko 1 badhane ka sahi tarika kaunsa hai?",
                    brokenOrBlankSnippet = "const [count, setCount] = useState(0);\nonClick={() => _______________}",
                    options = listOf("setCount(count + 1)", "count = 99", "delete count", "console.log(0)"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Ekdam pro! Hamesha setter function 'setCount(...)' se state update karte hain.",
                    wrongFeedbackHinglish = "React mein screen tabhi update hoti hai jab aap 'setCount(count + 1)' call karo!"
                ),
                readAloudScript = "Lesson 3: React Components and useState. useState cricket ke live scoreboard jaisa hota hai. Jab aap setCount call karte ho, toh React screen ko apne aap naye number ke saath refresh kar deta hai."
            )
        )
    )

    val module3 = AcademyModule(
        id = "mod_3",
        number = 3,
        title = "Git & GitHub Mastery",
        hinglishSubtitle = "Repositories, commits, branches, push/pull & reading error logs",
        iconKey = "branch",
        badgeLabel = "Git & Logs",
        moduleMiniTask = ModuleCapstoneTask(
            id = "cap_mod_3",
            moduleId = "mod_3",
            title = "Module 3 Task: Push Your First Update",
            taskBriefHinglish = "Teen Git commands sahi order mein likho: saari files stage karo (git add .), message ke saath save karo (git commit), aur GitHub main branch par bhejo (git push).",
            starterCode = "git add .\n# Neeche commit aur push commands likho\n",
            language = "js",
            requiredTokens = listOf("git add", "git commit", "git push"),
            hintHinglish = "`git commit -m \"First app\"` aur uske baad `git push origin main` likho!",
            solutionCode = "git add .\ngit commit -m \"Added CodeForge features\"\ngit push origin main"
        ),
        lessons = listOf(
            Lesson(
                id = "m3_l1",
                moduleId = "mod_3",
                lessonNumber = 1,
                title = "Repositories & Branches",
                durationMinutes = 3,
                summaryHinglish = "Repository aapke code ka online folder hai. Aur Branch ek alag copy road hoti hai jahan aap naya feature bina main app tode test kar sakte ho.",
                indianAnalogyTitle = "Online Locker + Draft Copy",
                indianAnalogyBody = "Repository = GitHub par aapka safe code locker. 'main' branch = aapki final fair notebook. Naya experiment karne ke liye aap ek rough branch ('feature-voice') bana sakte ho, aur jab sab theek chale toh 'main' mein merge kar do!",
                keyPoints = listOf(
                    "Repository (Repo): Project ki saari files + poori history ka online folder.",
                    "main branch: Mukhya branch jahan se GitHub Actions APK build karta hai.",
                    "git status: Hamesha dikhata hai kaunsi files change hui hain."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Repository", "Aapke project code ka online folder GitHub par."),
                    GlossaryTerm("Branch", "Code ki alag parallel line (jaise 'main' ya 'test-ui').")
                ),
                codeFileName = "git_basics.sh",
                codeLines = listOf(
                    CodeLine(1, "git init", "Folder mein Git version control chalu karta hai."),
                    CodeLine(2, "git branch -M main", "Default branch ka naam 'main' set karta hai."),
                    CodeLine(3, "git remote add origin https://github.com/you/codeforge.git", "Local project ko GitHub repository se link karta hai."),
                    CodeLine(4, "git status", "Bataata hai kaunsi files edit hui hain aur kya commit baaki hai.")
                ),
                miniTask = MiniTask(
                    title = "What is a Repo?",
                    promptHinglish = "GitHub par 'Repository' ka sabse simple matlab kya hai?",
                    brokenOrBlankSnippet = "Repository = _______________",
                    options = listOf(
                        "Aapke project code ka online folder",
                        "Phone ka speaker",
                        "Sirf ek image file",
                        "Wi-Fi router"
                    ),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Bilkul sahi! Repository matlab aapke code aur history ka online folder.",
                    wrongFeedbackHinglish = "Yaad rakho: Repository = code ka online folder!"
                ),
                readAloudScript = "Module 3, Lesson 1: Repositories and Branches. Repository aapke code ka online folder hai, aur main branch woh final line hai jahan se APK build hota hai."
            ),
            Lesson(
                id = "m3_l2",
                moduleId = "mod_3",
                lessonNumber = 2,
                title = "Commit, Push & Pull Workflow",
                durationMinutes = 4,
                summaryHinglish = "Code update bhejne ke 3 golden steps hain: git add (pack karo), git commit (label chipkao), aur git push (GitHub par upload karo). Pull se latest changes wapas laate hain.",
                indianAnalogyTitle = "Courier Parcel Flow",
                indianAnalogyBody = "'git add .' = saaman box mein rakhna. 'git commit -m \"...\"' = slip chipkana ki andar kya badla. 'git push' = parcel GitHub bhejna (jisse Actions start hota hai!). 'git pull' = naya parcel wapas mangwana.",
                keyPoints = listOf(
                    "git add . : Sabhi modified files ko commit ke liye ready karta hai.",
                    "git commit -m \"Fix UI\" : Permanent save-checkpoint banata hai.",
                    "git push origin main : GitHub par upload karta hai aur workflow trigger karta hai."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Commit", "Short message ke saath code ka permanent snapshot."),
                    GlossaryTerm("Push / Pull", "Push = GitHub par bhejna, Pull = GitHub se download karna.")
                ),
                codeFileName = "deploy_push.sh",
                codeLines = listOf(
                    CodeLine(1, "git add .", "Saari nayi aur badli hui files ko staging area mein rakho."),
                    CodeLine(2, "git commit -m \"Add Module 6 AI lessons\"", "Ek clear message ke saath checkpoint save karo."),
                    CodeLine(3, "git push origin main", "Changes GitHub par bhejo — ab GitHub Actions khud APK banayega!"),
                    CodeLine(4, "git pull origin main", "GitHub par kiye gaye updates ko wapas local mein sync karo.")
                ),
                miniTask = MiniTask(
                    title = "Upload to GitHub",
                    promptHinglish = "Apna commit kiya hua code GitHub par bhejne ke liye kaunsa command chalate hain?",
                    brokenOrBlankSnippet = "git ____ origin main",
                    options = listOf("push", "stop", "clear", "open"),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Zabardast! 'git push origin main' se code GitHub par upload hota hai.",
                    wrongFeedbackHinglish = "GitHub par code bhejne ka command 'git push' hai!"
                ),
                readAloudScript = "Lesson 2: Commit, Push and Pull. git add se files pack hoti hain, git commit se checkpoint banta hai, aur git push se code GitHub par chala jaata hai."
            ),
            Lesson(
                id = "m3_l3",
                moduleId = "mod_3",
                lessonNumber = 3,
                title = "Reading Terminal & GitHub Logs",
                durationMinutes = 4,
                summaryHinglish = "Red error log dekh kar darna band karo! Error logs mein aakhiri 10 lines padho aur 'ERROR', 'FAILED', ya line number pakdo — fix wahin chhupa hota hai.",
                indianAnalogyTitle = "Doctor ki Lab Report",
                indianAnalogyBody = "Report mein 100 values hoti hain par doctor sirf highlighted RED value dekhta hai. Waise hi 500 line ke GitHub log mein sirf red 'Error:' ya 'exit code 1' wali line padhni hoti hai!",
                keyPoints = listOf(
                    "Exit code 0 = 100% Success. Exit code 1 = Kisi step mein galti aayi.",
                    "Hamesha red X wale step ko expand karke neeche se upar padho.",
                    "File path aur line number (e.g. `App.tsx:24`) batata hai galti exactly kahan hai."
                ),
                glossaryTerms = listOf(
                    GlossaryTerm("Exit Code 1", "Signal ki command fail ho gaya aur build ruk gaya."),
                    GlossaryTerm("Build Log", "Cloud machine par chale har step ka complete text record.")
                ),
                codeFileName = "github_actions.log",
                codeLines = listOf(
                    CodeLine(1, "Run npm run build", "GitHub runner ne Vite build start kiya."),
                    CodeLine(2, "error during build: Could not resolve \"./ChatBox\"", "ASLI ERROR! Code './ChatBox' file dhoond raha hai par wo mili nahi (spelling check karo)."),
                    CodeLine(3, "    at src/App.tsx:14:21", "Exact pata: src/App.tsx file ki line 14 par galti hai!"),
                    CodeLine(4, "Error: Process completed with exit code 1.", "Build ruk gaya — file ka naam sahi karke push karte hi green ho jayega.")
                ),
                miniTask = MiniTask(
                    title = "Read the Log Clue",
                    promptHinglish = "Log mein likha hai `at src/App.tsx:14:21`. Iska kya matlab hai?",
                    brokenOrBlankSnippet = "Error at src/App.tsx:14:21",
                    options = listOf(
                        "src/App.tsx file ki line 14 par galti hai",
                        "14 minute wait karna padega",
                        "21 files delete ho gayi",
                        "Internet speed 14 Mbps hai"
                    ),
                    correctOptionIndex = 0,
                    successFeedbackHinglish = "Shabaash Detective! File ke baad pehla number hamesha exact line number hota hai.",
                    wrongFeedbackHinglish = "File name ke baad `:14` ka matlab hai Line Number 14!"
                ),
                readAloudScript = "Lesson 3: Reading Terminal and GitHub Logs. Log ko neeche se padho aur Error ya Failed line dhoondo. File ke naam ke baad likha number exact line number batata hai."
            )
        )
    )
}
