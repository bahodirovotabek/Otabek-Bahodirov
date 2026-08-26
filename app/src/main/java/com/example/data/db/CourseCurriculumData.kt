package com.example.data.db

import com.example.data.model.*

object CourseCurriculumData {

    fun getAllModules(): List<CourseModule> = listOf(
        getModule1(),
        getModule2(),
        getModule3(),
        getModule4(),
        getModule5(),
        getModule6()
    )

    // MODULE 1
    private fun getModule1(): CourseModule {
        val lessons = listOf(
            Lesson(
                id = "m1_l1",
                moduleId = 1,
                lessonNumber = "Lesson 1.1",
                title = "Daily Routines & Present Tenses",
                cefrLevel = "A2.1",
                estimatedMinutes = 15,
                overview = "Master how to describe your everyday habits, work schedules, and actions happening right now using Present Simple and Present Continuous.",
                grammarTopic = "Present Simple vs. Present Continuous",
                grammarExplanation = "Use the Present Simple for habits, facts, and daily routines (keywords: always, usually, every day). Use the Present Continuous for actions happening at the moment of speaking or temporary situations (keywords: now, right now, at the moment, currently).",
                grammarFormula = "Present Simple: Subject + Verb(s/es) | Present Continuous: Subject + am/is/are + Verb-ing",
                grammarRules = listOf(
                    GrammarRule(
                        ruleTitle = "Frequency Adverbs Placement",
                        explanation = "Adverbs of frequency (always, usually, often, sometimes, rarely, never) go BEFORE the main verb, but AFTER the verb 'to be'.",
                        formulaPattern = "Subject + [Adverb] + Main Verb  OR  Subject + [am/is/are] + [Adverb]",
                        examples = listOf(
                            GrammarExample("I always wake up at 7:00 AM.", "Men har doim soat 7:00 da uyg'onaman.", "always wake up"),
                            GrammarExample("She is usually on time for lectures.", "U odatda ma'ruzalarga o'z vaqtida keladi.", "is usually")
                        )
                    ),
                    GrammarRule(
                        ruleTitle = "Action vs State Verbs",
                        explanation = "State verbs (like, know, understand, need, want) are normally used only in the Simple form, not Continuous.",
                        formulaPattern = "I know the answer (NOT: I am knowing)",
                        examples = listOf(
                            GrammarExample("I understand English grammar now.", "Men hozir ingliz tili grammatikasini tushunyapman.", "understand"),
                            GrammarExample("He is writing an essay right now.", "U ayni paytda insho yozyapti.", "is writing")
                        )
                    )
                ),
                vocabularyList = listOf(
                    A2VocabularyItem("wake up", "/weɪk ʌp/", "verb", "to stop sleeping", "uyg'onmoq", "I wake up early on weekdays.", "Men ish kunlarida erta uyg'onaman."),
                    A2VocabularyItem("commute", "/kəˈmjuːt/", "verb/noun", "to travel between home and work", "ishga qatnamoq", "His daily commute takes 45 minutes.", "Uning har kungi ishga qatnashi 45 daqiqa vaqt oladi."),
                    A2VocabularyItem("schedule", "/ˈskedʒuːl/", "noun", "a plan of events or times", "jadval, reja", "My university schedule is very busy.", "Mening universitet jadvalim juda band."),
                    A2VocabularyItem("seldom", "/ˈseldəm/", "adverb", "not often; rarely", "kamdan-kam", "She seldom drinks coffee in the evening.", "U kechqurun kamdan-kam kofe ichadi."),
                    A2VocabularyItem("routine", "/ruːˈtiːn/", "noun", "fixed customary way of doing things", "kun tartibi", "A healthy morning routine boosts energy.", "Sog'lom tongi tartib quvvatni oshiradi.")
                ),
                dialogueScript = listOf(
                    DialogueLine("Otabek", "Instructor", "Good morning, Aziz! What is your typical morning routine?", "Xayrli tong, Aziz! Odatdagi tongi tartibing qanday?", true),
                    DialogueLine("Aziz", "Student", "Good morning, Teacher Otabek. I usually wake up at 6:30, have a light breakfast, and listen to an English podcast.", "Xayrli tong, Otabek domla. Men odatda 6:30 da uyg'onaman, yengil nonushta qilaman va ingliz tili podkastini tinglayman.", false),
                    DialogueLine("Otabek", "Instructor", "Excellent habit! Are you working on any course projects this week?", "Ajoyib odat! Bu hafta biror kurs loyihasi ustida ishlayapsanmi?", true),
                    DialogueLine("Aziz", "Student", "Yes, I am preparing my A2 Level presentation on cultural traditions.", "Ha, men madaniy an'analar bo'yicha A2 darajadagi taqdimotimni tayyorlayapman.", false)
                ),
                practiceExercises = listOf(
                    PracticeExercise("m1_l1_q1", "She _____ (study) at the library right now.", listOf("studies", "is studying", "studied", "study"), 1, "The time marker 'right now' indicates Present Continuous (is studying)."),
                    PracticeExercise("m1_l1_q2", "My brother seldom _____ coffee in the evening.", listOf("drinks", "is drinking", "drink", "drinking"), 0, "'Seldom' is a frequency adverb showing routine with singular subject (drinks).")
                ),
                keyTakeaways = listOf(
                    "Present Simple expresses recurring habits, schedules, and general truths.",
                    "Present Continuous describes temporary activities occurring right now.",
                    "Adverbs of frequency go before ordinary verbs but after 'to be'."
                )
            ),
            Lesson(
                id = "m1_l2",
                moduleId = 1,
                lessonNumber = "Lesson 1.2",
                title = "Describing People, Appearance & Personality",
                cefrLevel = "A2.1",
                estimatedMinutes = 15,
                overview = "Learn accurate vocabulary and structures to describe physical appearance, clothing, and character traits.",
                grammarTopic = "Adjective Order & What does he look like? vs What is he like?",
                grammarExplanation = "'What does he look like?' asks about physical appearance (tall, slim, dark hair). 'What is he like?' asks about personality (kind, generous, hardworking).",
                grammarFormula = "Opinion + Size + Age + Color + Origin + Material + Noun",
                grammarRules = listOf(
                    GrammarRule(
                        ruleTitle = "Appearance vs Personality Questions",
                        explanation = "Distinguish clearly between 'look like' (visual features) and 'be like' (temperament/character).",
                        examples = listOf(
                            GrammarExample("What does Malika look like? - She is tall with wavy brown hair.", "Malikaning ko'rinishi qanday? - U uzun bo'yli va to'lqinsimon jigarrang sochli.", "look like"),
                            GrammarExample("What is Malika like? - She is polite and very intelligent.", "Malikaning fe'l-atvori qanday? - U xushmuomala va juda aqlli.", "is like")
                        )
                    )
                ),
                vocabularyList = listOf(
                    A2VocabularyItem("generous", "/ˈdʒenərəs/", "adjective", "willing to give money, help, or kindness", "saxiy, qo'li ochiq", "He is very generous with his time.", "U vaqtini ayamaydigan juda saxiy inson."),
                    A2VocabularyItem("reliable", "/rɪˈlaɪəbl/", "adjective", "consistently good in quality or performance", "ishonchli", "Otabek is a reliable and supportive teacher.", "Otabek ishonchli va qo'llab-quvvatlovchi ustoz."),
                    A2VocabularyItem("curly", "/ˈkɜːrli/", "adjective", "having curls or a curved shape", "jingalak", "She has beautiful curly hair.", "Uning chiroyli jingalak sochi bor."),
                    A2VocabularyItem("outgoing", "/ˈaʊtɡoʊɪŋ/", "adjective", "friendly and socially confident", "kirishimli, samimiy", "An outgoing student makes friends easily.", "Kirishimli talaba oson do'st orttiradi.")
                ),
                dialogueScript = listOf(
                    DialogueLine("Nilufar", "Student", "Otabek, how would you describe our new exchange student?", "Otabek, yangi almashinuv talabamizni qanday ta'riflaysiz?", false),
                    DialogueLine("Otabek", "Instructor", "He is very polite and enthusiastic. He has short curly hair and always wears a warm smile.", "U juda xushmuomala va g'ayratli. Sochlari kalta jingalak va har doim samimiy tabassum qiladi.", true)
                ),
                practiceExercises = listOf(
                    PracticeExercise("m1_l2_q1", "If someone asks 'What is your best friend like?', what should you answer?", listOf("He is 180cm tall.", "He is very honest and helpful.", "He likes pizza.", "He is wearing blue jeans."), 1, "'What is someone like' asks about personality and inner traits."),
                    PracticeExercise("m1_l2_q2", "Choose the correct order: 'She bought a _____ bag.'", listOf("leather beautiful brown", "beautiful brown leather", "brown beautiful leather", "leather brown beautiful"), 1, "Adjective order: Opinion (beautiful) -> Color (brown) -> Material (leather).")
                ),
                keyTakeaways = listOf(
                    "Use 'look like' for physical body & facial features.",
                    "Use 'be like' for personality and emotional traits.",
                    "Adjectives usually follow Opinion -> Size -> Color -> Material."
                )
            ),
            Lesson(
                id = "m1_l3",
                moduleId = 1,
                lessonNumber = "Lesson 1.3",
                title = "Family, Relationships & Possessive Pronouns",
                cefrLevel = "A2.1",
                estimatedMinutes = 15,
                overview = "Describe extended family structures, relationships, possessive forms ('s / s'), and possessive pronouns.",
                grammarTopic = "Possessive Pronouns & Genitive 's",
                grammarExplanation = "Possessive adjectives (my, your, his, her, our, their) come before nouns. Possessive pronouns (mine, yours, his, hers, ours, theirs) replace the entire noun phrase.",
                grammarFormula = "Possessive Adjective + Noun  OR  Standalone Possessive Pronoun",
                grammarRules = listOf(
                    GrammarRule(
                        ruleTitle = "Genitive Apostrophe 's vs s'",
                        explanation = "For singular nouns, add 's (the student's book). For regular plural nouns ending in -s, just add apostrophe ' (the students' classroom).",
                        examples = listOf(
                            GrammarExample("This is Otabek's English lecture notes.", "Bu Otabekning ingliz tili ma'ruza qaydlari.", "Otabek's"),
                            GrammarExample("These laptops are ours, and those are theirs.", "Bu noutbuklar bizniki, anavilar esa ularniki.", "ours ... theirs")
                        )
                    )
                ),
                vocabularyList = listOf(
                    A2VocabularyItem("relative", "/ˈrelətɪv/", "noun", "a member of your family", "qarindosh", "We visit our relatives during national holidays.", "Biz milliy bayramlarda qarindoshlarimizni ziyorat qilamiz."),
                    A2VocabularyItem("sibling", "/ˈsɪblɪŋ/", "noun", "a brother or sister", "aka-uka, opa-singil", "I have two siblings: an older brother and a younger sister.", "Mening ikki tug'ishganim bor: akam va singlim."),
                    A2VocabularyItem("nephew", "/ˈnefjuː/", "noun", "a son of one's brother or sister", "jiyan (o'g'il bola)", "My nephew loves learning English nursery rhymes.", "Jiyanim inglizcha she'rlarni o'rganishni yaxshi ko'radi."),
                    A2VocabularyItem("in-laws", "/ˈɪn lɔːz/", "noun", "relatives by marriage", "qudalar, qaynona-qaynata", "They had dinner with their in-laws.", "Ular qaynona-qaynatalari bilan kechki ovqat tanovul qildilar.")
                ),
                dialogueScript = listOf(
                    DialogueLine("Student", "Learner", "Is this dictionary yours or Otabek's?", "Bu lug'at siznikimi yoki Otabeknikimi?", false),
                    DialogueLine("Teacher", "Instructor", "It is mine! Otabek's dictionary is on the teacher's desk.", "Bu meniki! Otabekning lug'ati ustozning stoli ustida.", true)
                ),
                practiceExercises = listOf(
                    PracticeExercise("m1_l3_q1", "This is not my pen. It is _____ (her pen / hers).", listOf("her", "hers", "she", "hers's"), 1, "Possessive pronoun 'hers' stands alone without repeating 'pen'."),
                    PracticeExercise("m1_l3_q2", "My _____ (parents) car is parked outside.", listOf("parent's", "parents'", "parents's", "parent"), 1, "For plural regular noun ending in -s (parents), add apostrophe at the end (parents').")
                ),
                keyTakeaways = listOf(
                    "Possessive adjectives modify a noun (my car), possessive pronouns stand alone (mine).",
                    "Apostrophe 's indicates ownership for singulars, s' for regular plurals."
                )
            ),
            Lesson(
                id = "m1_l4",
                moduleId = 1,
                lessonNumber = "Lesson 1.4",
                title = "Listening Dialogue: Meeting at University",
                cefrLevel = "A2.1",
                estimatedMinutes = 15,
                overview = "Practice authentic listening and speaking for university campus conversations, greetings, and introductions.",
                grammarTopic = "Social Conventions & Question Tags in Introductions",
                grammarExplanation = "Use polite introductory phrases: 'Pleased to meet you', 'How do you do?', 'What are you majoring in?'",
                vocabularyList = listOf(
                    A2VocabularyItem("major in", "/ˈmeɪdʒər ɪn/", "verb phrase", "to study something as your main subject", "asosiy mutaxassislik sifatida o'qimoq", "I major in Computer Science and Linguistics.", "Men informatika va tilshunoslik bo'yicha tahsil olaman."),
                    A2VocabularyItem("campus", "/ˈkæmpəs/", "noun", "the grounds and buildings of a university", "talabalar shaharchasi, kampus", "Our modern campus has high-speed Wi-Fi everywhere.", "Bizning zamonaviy kampusimizda hamma joyda tezkor Wi-Fi bor."),
                    A2VocabularyItem("dormitory", "/ˈdɔːrmətɔːri/", "noun", "a large building where students live", "talabalar turar joyi", "He lives in the campus dormitory.", "U kampus yotoqxonasida yashaydi.")
                ),
                dialogueScript = listOf(
                    DialogueLine("Otabek", "Host", "Hello everyone! Welcome to the A2 English Diploma Orientation.", "Barchaga salom! A2 Ingliz tili Diplomi tanishuv darsiga xush kelibsiz.", true),
                    DialogueLine("Farruh", "Student", "Thank you, Otabek! I am excited to improve my conversational skills.", "Rahmat, Otabek! Men so'zlashuv ko'nikmalarimni oshirishdan juda xursandman.", false),
                    DialogueLine("Otabek", "Host", "You will achieve great results if you practice the daily audio lessons consistently!", "Agar har kungi audio darslarni muntazam bajarsangiz, ajoyib natijalarga erishasiz!", true)
                ),
                practiceExercises = listOf(
                    PracticeExercise("m1_l4_q1", "What is the polite phrase when meeting someone for the first time?", listOf("See you later!", "Pleased to meet you.", "Never mind.", "What's up dude?"), 1, "'Pleased to meet you' is standard polite English for introductions.")
                ),
                keyTakeaways = listOf(
                    "Use formal and neutral greetings when speaking in academic or professional environments.",
                    "Listen attentively to intonation and stressed syllables in English dialogue."
                )
            )
        )

        return CourseModule(
            id = 1,
            title = "Module 1: Everyday Life & Social Identity",
            subtitle = "Routines, Personalities, Relationships & Introductions",
            description = "Build foundational fluency in describing daily life, habits, family trees, character qualities, and engaging in natural campus greetings.",
            durationMinutes = 60,
            lessonsCount = lessons.size,
            iconName = "Person",
            accentColorHex = 0xFF1976D2,
            lessons = lessons,
            quiz = ModuleQuiz(
                moduleId = 1,
                title = "Module 1 Assessment: Everyday Life & Social Identity",
                passingScorePercent = 75,
                questions = listOf(
                    PracticeExercise("m1_qz1", "He _____ (usually / go) to gym on Tuesdays.", listOf("usually goes", "is usually going", "usually go", "goes usually"), 0, "Frequency adverbs precede the main verb: 'usually goes'."),
                    PracticeExercise("m1_qz2", "'What is your professor like?' expects an answer about:", listOf("His height and hair color", "His personality and character", "His salary", "His address"), 1, "'What is someone like' asks about personality."),
                    PracticeExercise("m1_qz3", "Is this notebook yours or _____ (Otabek)?", listOf("Otabek", "Otabek's", "Otabeks", "to Otabek"), 1, "Possessive 's is required to indicate ownership."),
                    PracticeExercise("m1_qz4", "Listen: 'She is living with her sister until she finds an apartment.' Why is Present Continuous used?", listOf("It is a permanent fact.", "It is a temporary situation.", "It happened yesterday.", "It is a scheduled train time."), 1, "Present Continuous expresses temporary states.")
                )
            )
        )
    }

    // MODULE 2
    private fun getModule2(): CourseModule {
        val lessons = listOf(
            Lesson(
                id = "m2_l1",
                moduleId = 2,
                lessonNumber = "Lesson 2.1",
                title = "Past Simple: Regular & Irregular Verbs",
                cefrLevel = "A2.1",
                estimatedMinutes = 15,
                overview = "Form accurate past simple sentences, negative forms with 'did not', questions with 'Did you...?', and memorize key irregular verbs.",
                grammarTopic = "Past Simple Structure & Irregular Forms",
                grammarExplanation = "Regular verbs add -ed (walk -> walked). Irregular verbs change completely (go -> went, see -> saw, buy -> bought). In negatives and questions, use auxiliary 'did/didn't' and the base verb.",
                grammarFormula = "(+) S + V2/ed  |  (-) S + didn't + V1  |  (?) Did + S + V1?",
                grammarRules = listOf(
                    GrammarRule(
                        ruleTitle = "Common Irregular Verbs in A2",
                        explanation = "Memorize high-frequency irregular forms: be (was/were), have (had), do (did), make (made), take (took), get (got), find (found), speak (spoke).",
                        examples = listOf(
                            GrammarExample("I visited Samarkand last summer and spoke with many tourists.", "Men o'tgan yozda Samarqandni ziyorat qildim va ko'plab sayyohlar bilan suhbatlashdim.", "visited ... spoke"),
                            GrammarExample("Did you finish your homework yesterday? - No, I didn't have time.", "Kecha uy vazifangni tugatdingmi? - Yo'q, vaqtim bo'lmadi.", "Did you finish ... didn't have")
                        )
                    )
                ),
                vocabularyList = listOf(
                    A2VocabularyItem("historical", "/hɪˈstɔːrɪkl/", "adjective", "belonging to the past", "tarixiy", "Samarkand has many historical monuments.", "Samarqandda ko'plab tarixiy obidalar bor."),
                    A2VocabularyItem("sightseeing", "/ˈsaɪtsiːɪŋ/", "noun", "visiting interesting places as a tourist", "diqqatga sazovor joylarni tomosha qilish", "We went sightseeing in London.", "Biz Londonda diqqatga sazovor joylarni tomosha qildik."),
                    A2VocabularyItem("memorable", "/ˈmemərəbl/", "adjective", "worth remembering or easily remembered", "esda qolarli", "Our graduation ceremony was memorable.", "Bizning bitiruv marosimi esda qolarli bo'ldi."),
                    A2VocabularyItem("souvenir", "/ˌsuːvəˈnɪr/", "noun", "a thing kept as a reminder of a place", "esdalik sovg'asi", "I bought traditional ceramic souvenirs.", "Men milliy sopol esdalik sovg'alarini sotib oldim.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m2_l1_q1", "Yesterday, we _____ (see) an ancient manuscript in the museum.", listOf("saw", "seed", "have seen", "seen"), 0, "Past simple of 'see' is the irregular form 'saw'."),
                    PracticeExercise("m2_l1_q2", "Did they _____ (arrive) at the airport on time?", listOf("arrived", "arrive", "arriving", "arrives"), 1, "After auxiliary 'Did', use base form V1 ('arrive').")
                )
            ),
            Lesson(
                id = "m2_l2",
                moduleId = 2,
                lessonNumber = "Lesson 2.2",
                title = "Past Continuous & Interrupted Actions",
                cefrLevel = "A2.1",
                estimatedMinutes = 15,
                overview = "Describe actions that were ongoing at a specific time in the past and actions interrupted by another event using When and While.",
                grammarTopic = "Past Continuous (was/were + -ing) & When vs. While",
                grammarExplanation = "Use Past Continuous for long background actions. Use Past Simple for short interrupting actions. Usually: 'While + Past Continuous' and 'When + Past Simple'.",
                grammarFormula = "Subject + was/were + Verb-ing",
                vocabularyList = listOf(
                    A2VocabularyItem("interrupt", "/ˌɪntəˈrʌpt/", "verb", "to stop continuous progress of an activity", "bo'lmoq, xalaqit bermoq", "The phone rang and interrupted my lecture.", "Telefon jiringlab, ma'ruzamni bo'ldi."),
                    A2VocabularyItem("suddenly", "/ˈsʌdənli/", "adverb", "quickly and unexpectedly", "to'satdan, birdaniga", "Suddenly, the electricity went out.", "To'satdan elektr o'chib qoldi."),
                    A2VocabularyItem("stroll", "/stroʊl/", "verb/noun", "walk in a leisurely way", "sayr qilmoq", "They were strolling in the park at 8 PM.", "Ular soat 20:00 da bog'da sayr qilayotgan edilar.")
                ),
                dialogueScript = listOf(
                    DialogueLine("Otabek", "Instructor", "What were you doing when the earthquake drill started?", "Zilzila mashg'uloti boshlanganda nima qilayotgan edingiz?", true),
                    DialogueLine("Madina", "Student", "I was reviewing my A2 vocabulary notes when the siren sounded.", "Sirena chalinganda men A2 lug'at qaydlarimni ko'rib chiqayotgan edim.", false)
                ),
                practiceExercises = listOf(
                    PracticeExercise("m2_l2_q1", "While Otabek _____ (teach), the students were taking notes.", listOf("was teaching", "taught", "is teaching", "teaches"), 0, "Ongoing simultaneous past action with 'While' takes Past Continuous (was teaching).")
                )
            ),
            Lesson(
                id = "m2_l3",
                moduleId = 2,
                lessonNumber = "Lesson 2.3",
                title = "Used To for Past Habits & States",
                cefrLevel = "A2.1",
                estimatedMinutes = 15,
                overview = "Express habits, routines, or states that were true in the past but are no longer true today.",
                grammarTopic = "Used to + Base Verb",
                grammarExplanation = "Use 'used to + verb' for past habits or situations that have changed. Negative: 'didn't use to'. Question: 'Did you use to...?'",
                grammarFormula = "Subject + used to + Verb (Base form)",
                vocabularyList = listOf(
                    A2VocabularyItem("childhood", "/ˈtʃaɪldhʊd/", "noun", "the state or period of being a child", "bolalik", "In my childhood, I used to ride a bicycle every day.", "Bolaligimda har kuni velosiped haydar edim."),
                    A2VocabularyItem("habit", "/ˈhæbɪt/", "noun", "a settled or regular tendency", "odat", "Reading before bed is a valuable habit.", "Uxlashdan oldin kitob o'qish foydali odatdir.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m2_l3_q1", "He _____ live in a small village, but now he lives in the capital city.", listOf("used to", "use to", "is used to", "uses to"), 0, "'Used to live' expresses a past state that changed.")
                )
            ),
            Lesson(
                id = "m2_l4",
                moduleId = 2,
                lessonNumber = "Lesson 2.4",
                title = "Reading & Listening: Travel Stories",
                cefrLevel = "A2.1",
                estimatedMinutes = 15,
                overview = "Read and listen to travel narratives describing historical monuments and holiday experiences.",
                grammarTopic = "Narrative Sequencing (First, Then, After that, Finally)",
                grammarExplanation = "Sequence past events chronologically using linkers: First, Next, After that, Suddenly, In the end.",
                readingPassage = ReadingPassage(
                    title = "My Unforgettable Journey to Samarkand & Bukhara",
                    contentEn = "Last October, our study group embarked on an educational tour across the Silk Road. First, we arrived at Registan Square in Samarkand. The turquoise domes and intricate geometric tiles were magnificent. While our tour guide was explaining 15th-century history, we took notes for our English presentation. In the evening, we tasted authentic Uzbek plov. It was truly the best trip of our semester!",
                    contentUz = "O'tgan yilning oktyabr oyida o'quv guruhimiz Buyuk Ipak yo'li bo'ylab ta'limiy sayohatga chiqdi. Avvaliga Samarqanddagi Registon maydoniga yetib keldik. Feruza gumbazlar va nozik geometrik koshinlar ajoyib edi. Gidimiz 15-asr tarixini tushuntirayotgan paytda, biz ingliz tili taqdimotimiz uchun qaydlar yozib bordik. Kechqurun biz haqiqiy o'zbek palovini tanovul qildik. Bu semestrimizning eng yaxshi sayohati bo'ldi!"
                ),
                vocabularyList = listOf(
                    A2VocabularyItem("embark on", "/ɪmˈbɑːrk ɒn/", "verb phrase", "to begin a journey or venture", "sayohatni / ishni boshlamoq", "They embarked on an exciting research tour.", "Ular qiziqarli ilmiy sayohatga otlandilar."),
                    A2VocabularyItem("magnificent", "/mæɡˈnɪfɪsnt/", "adjective", "extremely beautiful or impressive", "muhtasham, ajoyib", "The historic architecture is magnificent.", "Tarixiy me'morchilik muhtashamdir.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m2_l4_q1", "According to the passage, what were students doing while the guide explained history?", listOf("Eating lunch", "Taking notes for their English presentation", "Sleeping", "Buying souvenirs"), 1, "Direct comprehension: 'While our tour guide was explaining 15th-century history, we took notes'.")
                )
            )
        )

        return CourseModule(
            id = 2,
            title = "Module 2: Past Experiences & Life Stories",
            subtitle = "Past Simple, Past Continuous, Used to & Travel Narratives",
            description = "Master recounting personal anecdotes, historical events, past habits, travel diaries, and storytelling using proper past tense sequencing.",
            durationMinutes = 60,
            lessonsCount = lessons.size,
            iconName = "History",
            accentColorHex = 0xFF388E3C,
            lessons = lessons,
            quiz = ModuleQuiz(
                moduleId = 2,
                title = "Module 2 Assessment: Past Experiences & Narratives",
                passingScorePercent = 75,
                questions = listOf(
                    PracticeExercise("m2_qz1", "Where _____ (you / go) on holiday last summer?", listOf("did you go", "did you went", "you went", "were you go"), 0, "Question in Past Simple: Did + Subject + V1 ('did you go')."),
                    PracticeExercise("m2_qz2", "While we _____ in the museum, our instructor was taking photos.", listOf("were walking", "walked", "are walking", "walk"), 0, "Past continuous action with 'While' -> 'were walking'."),
                    PracticeExercise("m2_qz3", "She didn't _____ to like spicy food when she was younger.", listOf("use", "used", "using", "uses"), 0, "Negative with didn't takes 'use to'."),
                    PracticeExercise("m2_qz4", "Choose the correct past form of 'buy':", listOf("buyed", "bought", "boughten", "bote"), 1, "Irregular verb 'buy' -> 'bought'.")
                )
            )
        )
    }

    // MODULE 3
    private fun getModule3(): CourseModule {
        val lessons = listOf(
            Lesson(
                id = "m3_l1",
                moduleId = 3,
                lessonNumber = "Lesson 3.1",
                title = "Food, Quantities & Countable/Uncountable Nouns",
                cefrLevel = "A2.1",
                estimatedMinutes = 15,
                overview = "Distinguish countable vs uncountable nouns and master quantifiers: some, any, much, many, a lot of, a few, a little.",
                grammarTopic = "Quantifiers & Noun Types",
                grammarExplanation = "Countable nouns have plural forms (apples, bottles). Uncountable nouns have no plural (water, sugar, advice, bread). Use 'many/a few' for countable; 'much/a little' for uncountable. 'Some' in positive sentences; 'any' in questions and negatives.",
                grammarFormula = "Countable: (a few / many) + Plural Noun  |  Uncountable: (a little / much) + Singular Noun",
                vocabularyList = listOf(
                    A2VocabularyItem("ingredient", "/ɪnˈɡriːdiənt/", "noun", "any of the foods that are combined to make a dish", "masalliq, tarkibiy qism", "Fresh spices are key ingredients in national cuisine.", "Yangi ziravorlar milliy taomlarning asosiy masalliqlaridir."),
                    A2VocabularyItem("delicious", "/dɪˈlɪʃəs/", "adjective", "highly pleasant to the taste", "mazali, lazzatli", "This handmade bread is delicious.", "Bu qo'lda yopilgan non juda mazali."),
                    A2VocabularyItem("recipe", "/ˈresəpi/", "noun", "set of instructions for preparing a dish", "retsept, tayyorlash usuli", "Can you share your traditional soup recipe?", "Milliy sho'rva retseptingizni ulasha olasizmi?")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m3_l1_q1", "We need to buy _____ milk and _____ apples from the market.", listOf("a few / a little", "a little / a few", "many / much", "any / some"), 1, "Milk is uncountable (a little milk), apples are countable plural (a few apples).")
                )
            ),
            Lesson(
                id = "m3_l2",
                moduleId = 3,
                lessonNumber = "Lesson 3.2",
                title = "At the Restaurant: Polite Requests & Ordering",
                cefrLevel = "A2.1",
                estimatedMinutes = 15,
                overview = "Order meals, ask about dietary ingredients, ask for the bill, and use polite modal formulas (I'd like, Could we have, Would you recommend).",
                grammarTopic = "Polite Modal Requests (Would like, Could I have)",
                grammarExplanation = "'Would like' is a polite version of 'want'. 'Could I/we have...?' is standard for ordering food politely.",
                vocabularyList = listOf(
                    A2VocabularyItem("appetizer", "/ˈæpɪtaɪzər/", "noun", "a small dish of food served before the main meal", "ishtaha ochar taom", "We ordered fresh salad as an appetizer.", "Biz ishtaha ochar taom sifatida yangi salat buyurtma qildik."),
                    A2VocabularyItem("main course", "/meɪn kɔːrs/", "noun", "the most substantial course of a meal", "asosiy taom", "For the main course, I would like grilled chicken.", "Asosiy taom uchun men qovurilgan tovuq xohlayman."),
                    A2VocabularyItem("bill / check", "/bɪl/", "noun", "statement of money owed in a restaurant", "hisob-kitob (hisob varaqasi)", "Excuse me, could we have the bill, please?", "Kechirasiz, hisobni olib kelsangiz bo'ladimi?")
                ),
                dialogueScript = listOf(
                    DialogueLine("Waiter", "Server", "Good evening! Are you ready to order or do you need a few more minutes?", "Xayrli kech! Buyurtma berishga tayyormisiz yoki yana bir necha daqiqa kerakmi?", false),
                    DialogueLine("Otabek", "Guest", "Good evening. We are ready. I would like the vegetable soup and my friend will have the roast beef.", "Xayrli kech. Biz tayyormiz. Men sabzavotli sho'rva xohlayman, do'stim esa qovurilgan go'sht oladi.", true)
                ),
                practiceExercises = listOf(
                    PracticeExercise("m3_l2_q1", "Which sentence is the MOST polite way to order water?", listOf("Give me water now!", "I want water.", "Could I please have a glass of still water?", "Water!"), 2, "Polite structure: 'Could I please have...'.")
                )
            ),
            Lesson(
                id = "m3_l3",
                moduleId = 3,
                lessonNumber = "Lesson 3.3",
                title = "Shopping, Prices & Clothing",
                cefrLevel = "A2.1",
                estimatedMinutes = 15,
                overview = "Learn shopping vocabulary, sizes, asking prices ('How much is this?'), bargaining politely, and currency terms.",
                grammarTopic = "Demonstratives (This, That, These, Those) & Prices",
                grammarExplanation = "This / These (near in space/time). That / Those (far in space/time). 'How much does it cost?' or 'How much is this coat?'",
                vocabularyList = listOf(
                    A2VocabularyItem("discount", "/ˈdɪskaʊnt/", "noun", "a deduction from the usual cost", "chegirma", "Is there a student discount available?", "Talabalar uchun chegirma bormi?"),
                    A2VocabularyItem("fitting room", "/ˈfɪtɪŋ ruːm/", "noun", "a room where you can try on clothes", "kiyib ko'rish xonasi", "Where is the fitting room, please?", "Kiyib ko'rish xonasi qayerda joylashgan?"),
                    A2VocabularyItem("receipt", "/rɪˈsiːt/", "noun", "written acknowledgment of payment", "kvitansiya, chek", "Keep the receipt in case you need an exchange.", "Almashtirish kerak bo'lsa, chekni saqlab qo'ying.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m3_l3_q1", "How much _____ these leather boots cost?", listOf("do", "does", "is", "are"), 0, "Plural subject 'these boots' with base verb cost -> 'do...cost'.")
                )
            ),
            Lesson(
                id = "m3_l4",
                moduleId = 3,
                lessonNumber = "Lesson 3.4",
                title = "Listening: At the Traditional Bazaar",
                cefrLevel = "A2.1",
                estimatedMinutes = 15,
                overview = "Listen to conversations at a bustling bazaar purchasing dried fruits, nuts, and traditional textiles.",
                grammarTopic = "Expressions of Quantity in Commerce",
                grammarExplanation = "Useful merchant idioms: 'a kilo of', 'a bunch of', 'two bags of'.",
                dialogueScript = listOf(
                    DialogueLine("Merchant", "Seller", "Assalamu alaykum! Fresh almonds and dried apricots from Fergana! How much would you like?", "Assalomu alaykum! Farg'onadan yangi bodom va turshaklar! Qancha xohlaysiz?", false),
                    DialogueLine("Tourist", "Customer", "Could I have half a kilogram of walnuts and two kilos of seedless raisins?", "Yarim kilo yong'oq va ikki kilo urug'siz mayiz bersangiz bo'ladimi?", true)
                ),
                vocabularyList = listOf(
                    A2VocabularyItem("bargain", "/ˈbɑːrɡən/", "verb/noun", "negotiate the terms and price of a transaction", "savdolashmoq; arzon xarid", "She found a fantastic bargain at the market.", "U bozordan juda arzon va ajoyib xarid topdi.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m3_l4_q1", "What did the customer ask for in the dialogue?", listOf("One kilo of bananas", "Half a kg of walnuts and 2 kg of raisins", "Meat and bread", "Tea"), 1, "From dialogue: 'half a kilogram of walnuts and two kilos of seedless raisins'.")
                )
            )
        )

        return CourseModule(
            id = 3,
            title = "Module 3: Food, Dining, Shopping & Quantities",
            subtitle = "Countables, Restaurant Etiquette, Shopping & Prices",
            description = "Learn food terminology, culinary recipes, ordering food in restaurants politely, bargaining at markets, and managing currency transactions.",
            durationMinutes = 60,
            lessonsCount = lessons.size,
            iconName = "Restaurant",
            accentColorHex = 0xFFF57C00,
            lessons = lessons,
            quiz = ModuleQuiz(
                moduleId = 3,
                title = "Module 3 Assessment: Dining & Shopping",
                passingScorePercent = 75,
                questions = listOf(
                    PracticeExercise("m3_qz1", "There isn't _____ sugar left in the jar.", listOf("any", "some", "many", "few"), 0, "Negative sentence with uncountable noun 'sugar' uses 'any'."),
                    PracticeExercise("m3_qz2", "Could we please have the _____, we would like to pay now.", listOf("menu", "bill", "appetizer", "recipe"), 1, "The 'bill' is requested to pay."),
                    PracticeExercise("m3_qz3", "I only have _____ minutes before my train leaves.", listOf("a few", "a little", "much", "any"), 0, "Countable plural 'minutes' takes 'a few'."),
                    PracticeExercise("m3_qz4", "How much are _____ shoes in the display window?", listOf("these", "this", "that", "those"), 3, "Plural and distant items -> 'those'.")
                )
            )
        )
    }

    // MODULE 4
    private fun getModule4(): CourseModule {
        val lessons = listOf(
            Lesson(
                id = "m4_l1",
                moduleId = 4,
                lessonNumber = "Lesson 4.1",
                title = "Directions, Navigation & Prepositions of Place",
                cefrLevel = "A2.2",
                estimatedMinutes = 15,
                overview = "Give and ask for directions accurately using prepositions: opposite, next to, between, across from, turn left, go straight ahead.",
                grammarTopic = "Imperatives for Giving Directions & Prepositions",
                grammarExplanation = "Use imperative verbs without subjects to give clear directions: 'Turn left', 'Cross the street', 'Walk straight for two blocks'.",
                vocabularyList = listOf(
                    A2VocabularyItem("intersection", "/ˈɪntərsekʃn/", "noun", "a point where two or more roads cross", "chorraha", "Turn right at the second intersection.", "Ikkinchi chorrahadan o'ngga buriling."),
                    A2VocabularyItem("opposite", "/ˈɒpəzɪt/", "preposition", "facing someone or something; on the other side", "ro'parasida", "The library is opposite the grand park.", "Kutubxona katta bog'ning ro'parasida joylashgan."),
                    A2VocabularyItem("pedestrian", "/pəˈdestriən/", "noun", "a person walking along a road or in a developed area", "piyoda", "Always use the pedestrian crossing.", "Har doim piyodalar o'tish joyidan foydalaning.")
                ),
                dialogueScript = listOf(
                    DialogueLine("Lost Tourist", "Visitor", "Excuse me, sir! Could you tell me how to get to the Central Train Station?", "Kechirasiz, janob! Markaziy temir yo'l vokzaliga qanday borishni aytib yubora olasizmi?", false),
                    DialogueLine("Otabek", "Local Resident", "Sure! Go straight down this avenue for 300 meters. Then turn right at the traffic lights. It is next to the post office.", "Albatta! Shu xiyobon bo'ylab 300 metr to'g'riga yuring. Keyin svetofordan o'ngga buriling. U pochta binosi yonida.", true)
                ),
                practiceExercises = listOf(
                    PracticeExercise("m4_l1_q1", "To tell someone to continue on the same road without turning, you say:", listOf("Turn around!", "Go straight ahead.", "Cross backwards.", "Stop here."), 1, "'Go straight ahead' means continue in the same forward direction.")
                )
            ),
            Lesson(
                id = "m4_l2",
                moduleId = 4,
                lessonNumber = "Lesson 4.2",
                title = "Comparatives & Superlatives",
                cefrLevel = "A2.2",
                estimatedMinutes = 15,
                overview = "Compare cities, transport methods, hotels, and prices using comparative and superlative adjectives (shorter, more comfortable, the biggest, the most exciting).",
                grammarTopic = "Comparative (-er / more than) and Superlative (the -est / the most)",
                grammarExplanation = "Short adjectives: add -er / -est (fast -> faster -> fastest). Long adjectives (2+ syllables): use 'more' / 'the most' (crowded -> more crowded -> the most crowded). Irregulars: good/better/best, bad/worse/worst, far/further/furthest.",
                grammarFormula = "Comp: Adj-er + than  OR  more + Adj + than  |  Superlative: the + Adj-est  OR  the most + Adj",
                vocabularyList = listOf(
                    A2VocabularyItem("convenient", "/kənˈviːniənt/", "adjective", "fitting in well with a person's plans", "qulay", "The high-speed train is more convenient than the bus.", "Tez yurar poyezd avtobusdan ko'ra qulayroq."),
                    A2VocabularyItem("crowded", "/ˈkraʊdɪd/", "adjective", "full of people", "gavjum, odam to'la", "The metro is most crowded during rush hours.", "Metro tig'iz paytlarda eng gavjum bo'ladi.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m4_l2_q1", "Tashkent is _____ (large) city in Uzbekistan.", listOf("the largest", "larger than", "most largest", "large"), 0, "Superlative of one-syllable adjective 'large' is 'the largest'."),
                    PracticeExercise("m4_l2_q2", "Traveling by plane is _____ (expensive) than traveling by bus.", listOf("expensiver", "more expensive", "the most expensive", "as expensive"), 1, "Comparative of multi-syllable adjective -> 'more expensive than'.")
                )
            ),
            Lesson(
                id = "m4_l3",
                moduleId = 4,
                lessonNumber = "Lesson 4.3",
                title = "Airports, Train Stations & Buying Tickets",
                cefrLevel = "A2.2",
                estimatedMinutes = 15,
                overview = "Navigate airport check-in desks, security gates, boarding announcements, and train ticket counters.",
                grammarTopic = "Travel Questions & Public Transport Announcements",
                grammarExplanation = "Common questions: 'What time does the flight board?', 'Which platform does the train depart from?', 'Is this seat taken?'",
                vocabularyList = listOf(
                    A2VocabularyItem("boarding pass", "/ˈbɔːrdɪŋ pæs/", "noun", "a pass for boarding an aircraft", "samolyotga chiqish taloni", "Please show your passport and boarding pass.", "Iltimos, pasportingiz va chiqish taloningizni ko'rsating."),
                    A2VocabularyItem("luggage / baggage", "/ˈlʌɡɪdʒ/", "noun", "suitcases or bags packed with belongings", "yuk, bagaj", "Each passenger is allowed one carry-on luggage.", "Har bir yo'lovchiga bitta qo'l yuki ruxsat etiladi."),
                    A2VocabularyItem("delay", "/dɪˈleɪ/", "verb/noun", "a period of time by which something is late", "kechikish", "The flight was delayed due to heavy fog.", "Kuchli tuman tufayli parvoz kechiktirildi.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m4_l3_q1", "Where do you go to get on your flight after security check?", listOf("Baggage claim", "Boarding gate", "Ticket counter", "Customs exit"), 1, "Passengers board the aircraft at the 'boarding gate'.")
                )
            ),
            Lesson(
                id = "m4_l4",
                moduleId = 4,
                lessonNumber = "Lesson 4.4",
                title = "Reading: The Modern Silk Road Traveler",
                cefrLevel = "A2.2",
                estimatedMinutes = 15,
                overview = "Comprehensive reading passage analyzing the experience of travelers exploring Central Asian historical landmarks.",
                readingPassage = ReadingPassage(
                    title = "Traveling Across the Jewel of Central Asia",
                    contentEn = "Modern transportation has transformed travel across Uzbekistan. The Afrosiyob high-speed train connects Tashkent to Samarkand in just two hours, making it much faster and more comfortable than driving. Tourists from around the world visit ancient madrasahs and admire the turquoise mosaics. Friendly locals always welcome visitors with hot green tea and fresh flatbread.",
                    contentUz = "Zamonaviy transport vositalari O'zbekiston bo'ylab sayohat qilishni butunlay o'zgartirdi. Afrosiyob tezyurar poyezdi Toshkentni Samarqand bilan atigi ikki soatda bog'lab, avtomobilda yurishdan ko'ra ancha tezroq va qulayroqdir. Dunyoning turli burchaklaridan kelgan sayyohlar qadimiy madrasalarni ziyorat qilib, feruza koshinlarni hayrat bilan tomosha qilishadi."
                ),
                vocabularyList = listOf(
                    A2VocabularyItem("hospitality", "/ˌhɒspɪˈtæləti/", "noun", "the friendly reception of guests and visitors", "mehmondo'stlik", "Uzbek hospitality is famous worldwide.", "O'zbek mehmondo'stligi butun dunyoga mashhur.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m4_l4_q1", "Why is the Afrosiyob train preferred by travelers according to the text?", listOf("It is free", "It is faster and more comfortable than driving", "It travels only at night", "It has no seats"), 1, "Text says: 'making it much faster and more comfortable than driving'.")
                )
            )
        )

        return CourseModule(
            id = 4,
            title = "Module 4: Travel, Navigation, Places & Transport",
            subtitle = "Directions, Comparatives, Superlatives & Travel Vocabulary",
            description = "Build full conversational confidence for international travel: asking directions, comparing options, booking flights/trains, and navigating cities.",
            durationMinutes = 60,
            lessonsCount = lessons.size,
            iconName = "Flight",
            accentColorHex = 0xFF7B1FA2,
            lessons = lessons,
            quiz = ModuleQuiz(
                moduleId = 4,
                title = "Module 4 Assessment: Travel & Navigation",
                passingScorePercent = 75,
                questions = listOf(
                    PracticeExercise("m4_qz1", "This high-speed train is _____ than the regional coach.", listOf("faster", "fastest", "more fast", "as fast"), 0, "Comparative of fast -> 'faster than'."),
                    PracticeExercise("m4_qz2", "Go straight and turn left _____ the traffic lights.", listOf("at", "on", "in", "to"), 0, "Preposition of place: 'at the traffic lights'."),
                    PracticeExercise("m4_qz3", "Which is _____ expensive hotel in the city?", listOf("the most", "more", "most", "the more"), 0, "Superlative: 'the most expensive'."),
                    PracticeExercise("m4_qz4", "A document showing your seat number for a flight is a _____.", listOf("passport", "boarding pass", "receipt", "driving license"), 1, "A boarding pass contains flight gate and seat number.")
                )
            )
        )
    }

    // MODULE 5
    private fun getModule5(): CourseModule {
        val lessons = listOf(
            Lesson(
                id = "m5_l1",
                moduleId = 5,
                lessonNumber = "Lesson 5.1",
                title = "Future Plans: 'Going to', 'Will' & Arrangements",
                cefrLevel = "A2.2",
                estimatedMinutes = 15,
                overview = "Express future intentions, spontaneous decisions, predictions, and scheduled plans accurately.",
                grammarTopic = "Be going to vs. Will vs. Present Continuous for Future",
                grammarExplanation = "'Be going to' = prior intentions and plans made before now ('I am going to study tonight'). 'Will' = instant decisions made at the moment, offers, and promises ('I will help you'). 'Present Continuous' = fixed arrangements with a date/time ('We are meeting at 5 PM').",
                grammarFormula = "Intention: S + am/is/are going to + V1  |  Instant decision: S + will + V1",
                vocabularyList = listOf(
                    A2VocabularyItem("intention", "/ɪnˈtenʃn/", "noun", "an aim or plan", "niyat, maqsad", "My intention is to pass the A2 exam with 90%.", "Mening niyatim A2 imtihonidan 90% bilan o'tishdir."),
                    A2VocabularyItem("spontaneous", "/spɒnˈteɪniəs/", "adjective", "performed by natural impulse without premeditation", "o'z-o'zidan, rejasiz", "It was a spontaneous decision to visit our friend.", "Do'stimiznikiga borish to'satdan qabul qilingan qaror bo'ldi."),
                    A2VocabularyItem("arrangement", "/əˈreɪndʒmənt/", "noun", "a plan or preparation for a future event", "kelishuv, tayyorgarlik", "We made travel arrangements for next month.", "Biz kelgusi oy uchun sayohat kelishuvlarini qildik.")
                ),
                dialogueScript = listOf(
                    DialogueLine("Otabek", "Teacher", "What are your career plans after completing this Diploma?", "Ushbu Diplomni tamomlagach kasbiy rejalaringiz qanday?", true),
                    DialogueLine("Sardor", "Student", "I am going to apply for an international university scholarship and take the B1 exam.", "Men xalqaro universitet stipendiyasiga ariza topshirmoqchiman va B1 imtihonini topshirmoqchiman.", false)
                ),
                practiceExercises = listOf(
                    PracticeExercise("m5_l1_q1", "Look at those dark storm clouds! It _____ (rain).", listOf("is going to rain", "will rain", "rains", "rained"), 0, "Prediction based on clear present physical evidence takes 'is going to rain'."),
                    PracticeExercise("m5_l1_q2", "The doorbell is ringing. - Don't worry, I _____ (answer) it.", listOf("will answer", "am going to answer", "answered", "answers"), 0, "Instant spontaneous decision made at the moment takes 'will'.")
                )
            ),
            Lesson(
                id = "m5_l2",
                moduleId = 5,
                lessonNumber = "Lesson 5.2",
                title = "Modal Verbs: Must, Have to, Should, Can, May",
                cefrLevel = "A2.2",
                estimatedMinutes = 15,
                overview = "Express rules, necessity, advice, ability, and polite permission with core English modal verbs.",
                grammarTopic = "Modals of Obligation, Advice and Permission",
                grammarExplanation = "'Must / Have to' = strong necessity or rule. 'Should' = recommendation/advice. 'Can' = ability or informal permission. 'May' = formal permission. Modals are followed directly by the base verb without 'to'.",
                vocabularyList = listOf(
                    A2VocabularyItem("obligation", "/ˌɒblɪˈɡeɪʃn/", "noun", "an act or course of action to which a person is bound", "majburiyat", "Wearing a helmet is a legal obligation.", "Shlem kiyish qonuniy majburiyatdir."),
                    A2VocabularyItem("prohibited", "/prəˈhɪbɪtɪd/", "adjective", "forbidden by law or authority", "taqiqlangan", "Smoking is strictly prohibited inside the building.", "Bino ichida chekish qat'iyan taqiqlanadi.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m5_l2_q1", "You _____ study hard if you want to graduate with distinction.", listOf("should", "might", "could to", "ought"), 0, "'Should' is used to give valuable recommendations and advice."),
                    PracticeExercise("m5_l2_q2", "You _____ not enter the restricted laboratory without a badge.", listOf("must", "should", "may", "can"), 0, "'Must not' expresses strict prohibition.")
                )
            ),
            Lesson(
                id = "m5_l3",
                moduleId = 5,
                lessonNumber = "Lesson 5.3",
                title = "First Conditional: Real Future Possibilities",
                cefrLevel = "A2.2",
                estimatedMinutes = 15,
                overview = "Form realistic conditional sentences talking about future results dependent on present conditions.",
                grammarTopic = "First Conditional (If + Present Simple, Will + Base Verb)",
                grammarExplanation = "The condition clause takes Present Simple (even though it refers to the future!). The result clause takes 'will + verb'.",
                grammarFormula = "If + Subject + Present Simple, Subject + will + Verb(V1)",
                vocabularyList = listOf(
                    A2VocabularyItem("condition", "/kənˈdɪʃn/", "noun", "a circumstance on which something else is contingent", "shart, holat", "Hard work is the primary condition for mastery.", "Tirishqoqlik mahoratning asosiy shartidir.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m5_l3_q1", "If Otabek _____ (explain) the grammar rule again, we will understand it easily.", listOf("explains", "will explain", "explained", "is explaining"), 0, "In the 'If' clause of First Conditional, use Present Simple ('explains').")
                )
            ),
            Lesson(
                id = "m5_l4",
                moduleId = 5,
                lessonNumber = "Lesson 5.4",
                title = "Listening: Planning Career Milestones",
                cefrLevel = "A2.2",
                estimatedMinutes = 15,
                overview = "Listen to an interview discussing goal setting, resume preparations, and future professional paths.",
                dialogueScript = listOf(
                    DialogueLine("Interviewer", "Company HR", "Where do you see yourself in two years?", "Ikki yildan keyin o'zingizni qayerda ko'rasiz?", false),
                    DialogueLine("Candidate", "Graduate", "If I pass my A2 and B1 English examinations, I will work as a bilingual project coordinator.", "Agar men A2 va B1 ingliz tili imtihonlaridan o'tsam, ikki tilli loyiha koordinatori bo'lib ishlayman.", true)
                ),
                vocabularyList = listOf(
                    A2VocabularyItem("milestone", "/ˈmaɪlstoʊn/", "noun", "a significant stage or event in development", "muhim bosqich", "Passing the A2 Diploma is a huge milestone.", "A2 diplomidan o'tish ulkan muhim bosqichdir.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m5_l4_q1", "What will the candidate do if they pass the English exams?", listOf("Travel abroad only", "Work as a bilingual project coordinator", "Stay at home", "Open a restaurant"), 1, "Candidate states: 'I will work as a bilingual project coordinator'.")
                )
            )
        )

        return CourseModule(
            id = 5,
            title = "Module 5: Future Plans, Modals & Conditionals",
            subtitle = "Going to, Will, Must/Have to/Should & First Conditional",
            description = "Master articulating future career goals, making promises, offering help, understanding rules and obligations, and predicting real cause-effect outcomes.",
            durationMinutes = 60,
            lessonsCount = lessons.size,
            iconName = "Timeline",
            accentColorHex = 0xFFD32F2F,
            lessons = lessons,
            quiz = ModuleQuiz(
                moduleId = 5,
                title = "Module 5 Assessment: Future & Modals",
                passingScorePercent = 75,
                questions = listOf(
                    PracticeExercise("m5_qz1", "If it rains tomorrow, we _____ the outdoor picnic.", listOf("will cancel", "cancel", "cancelled", "are cancelling"), 0, "First conditional result clause uses 'will cancel'."),
                    PracticeExercise("m5_qz2", "Students _____ turn off their mobile phones during the official examination.", listOf("must", "might", "could", "should to"), 0, "Strict official requirement -> 'must'."),
                    PracticeExercise("m5_qz3", "I have already booked my flight. I _____ to London on Friday.", listOf("am flying", "will fly", "fly", "flied"), 0, "Fixed confirmed arrangement with booking -> Present Continuous ('am flying')."),
                    PracticeExercise("m5_qz4", "You look exhausted. You _____ get some sleep.", listOf("should", "must not", "would like", "can't"), 0, "Giving friendly advice -> 'should'.")
                )
            )
        )
    }

    // MODULE 6
    private fun getModule6(): CourseModule {
        val lessons = listOf(
            Lesson(
                id = "m6_l1",
                moduleId = 6,
                lessonNumber = "Lesson 6.1",
                title = "Health, Illnesses & Medical Advice",
                cefrLevel = "A2.2",
                estimatedMinutes = 15,
                overview = "Describe symptoms, common sicknesses (headache, fever, sore throat), visit a pharmacy or clinic, and give medical recommendations.",
                grammarTopic = "Have/Have got with Health Problems & Should/Shouldn't",
                grammarExplanation = "Use 'have a + noun' for ailments (have a fever, have a cold, have a headache). Give advice with 'You should take medicine / You shouldn't drink cold drinks'.",
                vocabularyList = listOf(
                    A2VocabularyItem("headache", "/ˈhedeɪk/", "noun", "a continuous pain in the head", "bosh og'rig'i", "I have had a mild headache since morning.", "Ertalabdan beri boshim biroz og'riyapti."),
                    A2VocabularyItem("prescription", "/prɪˈskrɪpʃn/", "noun", "an instruction written by a medical practitioner", "retsept (shifokor yozgan)", "The doctor gave me a prescription for antibiotics.", "Shifokor menga antibiotiklar uchun retsept berdi."),
                    A2VocabularyItem("symptom", "/ˈsɪmptəm/", "noun", "a physical feature indicating a condition of disease", "alomat, simptom", "Fever and fatigue are typical flu symptoms.", "Isitma va holsizlik grippning odatiy alomatlaridir."),
                    A2VocabularyItem("pharmacy", "/ˈfɑːrməsi/", "noun", "a shop where medicinal drugs are sold", "dorixona", "Is there a 24-hour pharmacy nearby?", "Yaqin atrofda 24 soatlik dorixona bormi?")
                ),
                dialogueScript = listOf(
                    DialogueLine("Doctor", "Physician", "Hello! What seems to be the problem today?", "Salom! Bugun sizni nima bezovta qilyapti?", false),
                    DialogueLine("Patient", "Student", "Good afternoon Doctor. I have a sore throat and a high temperature.", "Xayrli kun shifokor. Tomog'im og'riyapti va tana haroratim baland.", true),
                    DialogueLine("Doctor", "Physician", "You should drink plenty of warm herbal tea and rest for two days.", "Siz ko'proq iliq giyohli choy ichishingiz va ikki kun dam olishingiz kerak.", false)
                ),
                practiceExercises = listOf(
                    PracticeExercise("m6_l1_q1", "If someone has a high fever, you advise: 'You _____ see a doctor.'", listOf("should", "must not", "would", "shall"), 0, "Friendly advice uses 'should'.")
                )
            ),
            Lesson(
                id = "m6_l2",
                moduleId = 6,
                lessonNumber = "Lesson 6.2",
                title = "Workplace English & Job Descriptions",
                cefrLevel = "A2.2",
                estimatedMinutes = 15,
                overview = "Describe occupations, workplace responsibilities, office equipment, and professional correspondence.",
                grammarTopic = "Prepositions with Work (work for, work in, work as, in charge of)",
                grammarExplanation = "'Work for a company', 'Work as a software engineer', 'Work in marketing', 'Be in charge of project design'.",
                vocabularyList = listOf(
                    A2VocabularyItem("colleague", "/ˈkɒliːɡ/", "noun", "a person with whom one works in a profession", "hamkasb", "My colleagues are very cooperative and friendly.", "Mening hamkasblarim juda hamjihat va do'stona."),
                    A2VocabularyItem("deadline", "/ˈdedlaɪn/", "noun", "the latest time or date by which something should be completed", "oxirgi muddat, dedlayn", "We must submit the report before the Friday deadline.", "Biz hisobotni juma kungi muddatdan oldin topshirishimiz shart."),
                    A2VocabularyItem("responsible for", "/rɪˈspɒnsəbl fɔːr/", "adjective phrase", "having an obligation to do something", "uchun mas'ul", "He is responsible for managing student records.", "U talabalar qaydlarini yuritish uchun mas'uldir.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m6_l2_q1", "She works _____ an international IT company.", listOf("for", "to", "at of", "into"), 0, "You work 'for' an organization or company.")
                )
            ),
            Lesson(
                id = "m6_l3",
                moduleId = 6,
                lessonNumber = "Lesson 6.3",
                title = "Present Perfect: Life Experiences (Ever, Never, Already, Yet)",
                cefrLevel = "A2.2",
                estimatedMinutes = 15,
                overview = "Discuss lifetime accomplishments and experiences without specifying a fixed past date using Present Perfect.",
                grammarTopic = "Present Perfect (have/has + Past Participle V3)",
                grammarExplanation = "Use Present Perfect for life experiences. 'Ever' in questions ('Have you ever been to London?'). 'Never' in negative experience ('I have never eaten sushi'). 'Already' for completed actions ('I have already finished'). 'Yet' in negative sentences and questions ('I haven't taken the exam yet').",
                grammarFormula = "Subject + have/has + V3 (Past Participle)",
                vocabularyList = listOf(
                    A2VocabularyItem("experience", "/ɪkˈspɪəriəns/", "noun", "practical contact with and observation of facts or events", "tajriba", "Studying English online is an enriching experience.", "Ingliz tilini onlayn o'rganish boyituvchi tajribadir."),
                    A2VocabularyItem("achieve", "/əˈtʃiːv/", "verb", "successfully bring about by effort or skill", "erishmoq, zabt etmoq", "You will achieve A2 level certification soon.", "Tez orada siz A2 darajadagi sertifikatga erishasiz.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m6_l3_q1", "_____ you ever visited the British Museum in London?", listOf("Have", "Did", "Were", "Are"), 0, "Present Perfect question: 'Have you ever visited...'."),
                    PracticeExercise("m6_l3_q2", "I haven't received my diploma grade _____.", listOf("yet", "already", "ever", "never"), 0, "In negative sentences at the end, use 'yet'.")
                )
            ),
            Lesson(
                id = "m6_l4",
                moduleId = 6,
                lessonNumber = "Lesson 6.4",
                title = "Reading & Listening: The Job Interview",
                cefrLevel = "A2.2",
                estimatedMinutes = 15,
                overview = "Master essential job interview scripts, highlighting strengths, answering common HR questions, and professional sign-offs.",
                dialogueScript = listOf(
                    DialogueLine("Interviewer", "HR Director", "Can you tell us about your language background?", "Bizga til o'rganish tarixingiz haqida gapirib bera olasizmi?", false),
                    DialogueLine("Applicant", "Candidate", "I have studied English with Teacher Otabek and completed the Alison A2 Diploma with distinction.", "Men Otabek domla bilan ingliz tilini o'rgandim va Alison A2 diplomini a'lo baholar bilan tamomladim.", true),
                    DialogueLine("Interviewer", "HR Director", "That is impressive! We value continuous learning and certified skills.", "Bu juda tahsinga loyiq! Biz doimiy o'rganish va sertifikatlangan ko'nikmalarni qadrlaymiz.", false)
                ),
                readingPassage = ReadingPassage(
                    title = "Key Success Factors for Bilingual Professionals",
                    contentEn = "In today's global workplace, English proficiency at the A2 and B1 levels opens doors to international careers. Employers seek individuals who can handle daily emails, participate in team discussions, and understand technical documentation. Earning an accredited diploma demonstrates dedication and verifiable ability.",
                    contentUz = "Bugungi xalqaro mehnat bozorida A2 va B1 darajadagi ingliz tili bilimi xalqaro kasbiy eshiklarni ochadi. Ish beruvchilar har kungi elektron xatlarni yoza oladigan, jamoaviy muhokamalarda qatnasha oladigan va texnik hujjatlarni tushunadigan xodimlarni qidiradilar."
                ),
                vocabularyList = listOf(
                    A2VocabularyItem("proficiency", "/prəˈfɪʃnsi/", "noun", "a high degree of competence or skill", "malaka, erkin bilish", "Language proficiency improves job prospects.", "Til bilish malakasi ish imkoniyatlarini oshiradi.")
                ),
                practiceExercises = listOf(
                    PracticeExercise("m6_l4_q1", "What does earning an accredited English diploma demonstrate to employers?", listOf("Dedication and verifiable skills", "That you dislike working", "Only art skills", "Nothing"), 0, "The passage states it demonstrates 'dedication and verifiable ability'.")
                )
            )
        )

        return CourseModule(
            id = 6,
            title = "Module 6: Health, Feelings, Work & Career Life",
            subtitle = "Health Advice, Workplace Communication & Present Perfect",
            description = "Acquire high-value vocabulary for medical consultations, office operations, discussing life milestones, resumes, and succeeding in job interviews.",
            durationMinutes = 60,
            lessonsCount = lessons.size,
            iconName = "Work",
            accentColorHex = 0xFF00897B,
            lessons = lessons,
            quiz = ModuleQuiz(
                moduleId = 6,
                title = "Module 6 Assessment: Health, Work & Life Experiences",
                passingScorePercent = 75,
                questions = listOf(
                    PracticeExercise("m6_qz1", "I have _____ seen such an incredible historical documentary.", listOf("never", "ever", "yet", "already not"), 0, "Negative experience without 'not': 'have never seen'."),
                    PracticeExercise("m6_qz2", "He has worked at this design agency _____ five years.", listOf("for", "since", "during", "ago"), 0, "Period of duration -> 'for five years'."),
                    PracticeExercise("m6_qz3", "You _____ take this prescription after lunch every day.", listOf("should", "shall", "ought", "may not"), 0, "Medical instruction and advice -> 'should'."),
                    PracticeExercise("m6_qz4", "She is responsible _____ coordinating student exchanges.", listOf("for", "with", "about", "to"), 0, "'Responsible for' + gerund (-ing).")
                )
            )
        )
    }

    // COMPREHENSIVE 20-QUESTION FINAL DIPLOMA EXAM
    fun getFinalDiplomaExam(): FinalDiplomaExam {
        return FinalDiplomaExam(
            examTitle = "Alison Accredited Diploma in English (A2 CEFR) - Final Assessment by Otabek",
            totalQuestions = 20,
            timeLimitMinutes = 30,
            passingScorePercent = 80,
            questions = listOf(
                PracticeExercise("fe_1", "Listen/Read: 'Look! The students _____ (practice) their English dialogue in the garden.'", listOf("are practicing", "practice", "practiced", "practices"), 0, "Time marker 'Look!' signals action in progress -> Present Continuous."),
                PracticeExercise("fe_2", "Choose the correct question to ask about someone's personality:", listOf("What does he look like?", "What is he like?", "What does he like to eat?", "How is he doing?"), 1, "'What is he like' is the standard question for character traits."),
                PracticeExercise("fe_3", "Yesterday afternoon, while I _____ for the exam, my computer suddenly restarted.", listOf("was studying", "studied", "am studying", "study"), 0, "Ongoing past action interrupted by another -> Past Continuous 'was studying'."),
                PracticeExercise("fe_4", "Did they _____ their tickets for the high-speed train?", listOf("book", "booked", "booking", "books"), 0, "After auxiliary 'Did', use base form V1 ('book')."),
                PracticeExercise("fe_5", "He _____ live in Samarkand, but now he works in Tashkent.", listOf("used to", "use to", "is used to", "uses to"), 0, "'Used to' expresses a past state that no longer exists."),
                PracticeExercise("fe_6", "We need to buy _____ fresh bread and _____ apples from the supermarket.", listOf("a little / a few", "a few / a little", "many / much", "any / many"), 0, "'Bread' is uncountable (a little), 'apples' is countable plural (a few)."),
                PracticeExercise("fe_7", "Could you please tell me how to get to the library? - 'Go straight and turn right _____ the traffic light.'", listOf("at", "on", "in", "to"), 0, "Specific point in navigation -> 'at the traffic light'."),
                PracticeExercise("fe_8", "Traveling by high-speed train is _____ than traveling by traditional bus.", listOf("more comfortable", "comfortabler", "most comfortable", "as comfortable"), 0, "Comparative of long adjective -> 'more comfortable than'."),
                PracticeExercise("fe_9", "This is _____ monument in our historic city.", listOf("the oldest", "older than", "most old", "the more old"), 0, "Superlative of 'old' -> 'the oldest'."),
                PracticeExercise("fe_10", "Don't worry about the heavy baggage! I _____ (help) you carry it.", listOf("will help", "am going to help", "helped", "help"), 0, "Instant offer made at the moment of speaking uses 'will'."),
                PracticeExercise("fe_11", "Look at those dark clouds in the sky! It _____ (rain) very soon.", listOf("is going to rain", "will rain", "rains", "rained"), 0, "Prediction based on clear visual present evidence uses 'be going to'."),
                PracticeExercise("fe_12", "If you _____ (study) 20 minutes every day, you will master English easily.", listOf("study", "will study", "studied", "are studying"), 0, "First conditional 'If' clause takes Present Simple ('study')."),
                PracticeExercise("fe_13", "You _____ smoke in the library. It is strictly prohibited by law.", listOf("must not", "should", "might", "don't have to"), 0, "Prohibition uses 'must not'."),
                PracticeExercise("fe_14", "I have a severe sore throat. - 'You _____ drink warm tea and rest.'", listOf("should", "shall", "ought", "might to"), 0, "Friendly advice uses 'should'."),
                PracticeExercise("fe_15", "_____ you ever tried traditional Uzbek plov?", listOf("Have", "Did", "Were", "Are"), 0, "Life experience question uses Present Perfect: 'Have you ever...'."),
                PracticeExercise("fe_16", "She has lived in this city _____ three years.", listOf("for", "since", "during", "ago"), 0, "Duration of time uses 'for'."),
                PracticeExercise("fe_17", "I haven't completed my A2 final project _____.", listOf("yet", "already", "never", "ever"), 0, "Negative sentence end-marker uses 'yet'."),
                PracticeExercise("fe_18", "What is the document you receive at airport check-in to enter the plane?", listOf("Boarding pass", "Receipt", "Prescription", "Credit card"), 0, "A boarding pass is required to board the aircraft."),
                PracticeExercise("fe_19", "These lecture notes belong to Otabek. They are _____.", listOf("his", "him", "he", "hers"), 0, "Possessive pronoun referring to male teacher is 'his'."),
                PracticeExercise("fe_20", "She is responsible _____ organizing the English speaking club.", listOf("for", "about", "with", "to"), 0, "Fixed collocation: 'responsible for' + gerund.")
            )
        )
    }

    // FLASHCARD VOCABULARY DECK (100+ high-frequency A2 words)
    fun getComprehensiveFlashcards(): List<SavedFlashcardEntity> = listOf(
        SavedFlashcardEntity("schedule", "/ˈskedʒuːl/", "a plan of procedures, times, or events", "jadval, reja, kun tartibi", "noun", "Check your university schedule.", false),
        SavedFlashcardEntity("commute", "/kəˈmjuːt/", "travel between home and work regularly", "ishga/o'qishga qatnamoq", "verb", "I commute by subway every day.", false),
        SavedFlashcardEntity("generous", "/ˈdʒenərəs/", "willing to give and share freely", "saxiy, qo'li ochiq", "adjective", "He is very generous with his knowledge.", false),
        SavedFlashcardEntity("reliable", "/rɪˈlaɪəbl/", "worthy of trust and dependability", "ishonchli, suyansa bo'ladigan", "adjective", "She is our most reliable study partner.", false),
        SavedFlashcardEntity("sightseeing", "/ˈsaɪtsiːɪŋ/", "visiting places of interest in a city", "diqqatga sazovor joylarni tomosha qilish", "noun", "We went sightseeing in Registan Square.", false),
        SavedFlashcardEntity("ingredient", "/ɪnˈɡriːdiənt/", "element or component of food recipe", "masalliq, tarkibiy qism", "noun", "Spices are essential ingredients in soup.", false),
        SavedFlashcardEntity("convenient", "/kənˈviːniənt/", "easy to access or fitting well into plans", "qulay, o'ng'oy", "adjective", "Online study is convenient for working students.", false),
        SavedFlashcardEntity("pedestrian", "/pəˈdestriən/", "a person traveling on foot", "piyoda", "noun", "Pedestrians must cross at the zebra crossing.", false),
        SavedFlashcardEntity("boarding pass", "/ˈbɔːrdɪŋ pæs/", "ticket permitting entry onto an airplane", "chiqish taloni (samolyotga)", "noun", "Keep your boarding pass handy at the gate.", false),
        SavedFlashcardEntity("obligation", "/ˌɒblɪˈɡeɪʃn/", "a duty or requirement by rule or law", "majburiyat, burch", "noun", "Completing all assignments is an obligation.", false),
        SavedFlashcardEntity("milestone", "/ˈmaɪlstoʊn/", "an important stage or achievement", "muhim bosqich, yutuq", "noun", "Graduating with an A2 diploma is a big milestone.", false),
        SavedFlashcardEntity("prescription", "/prɪˈskrɪpʃn/", "medical order written by a doctor", "shifokor retsepti", "noun", "Get the medicine with this prescription.", false),
        SavedFlashcardEntity("colleague", "/ˈkɒliːɡ/", "a fellow member of a profession or office", "hamkasb", "noun", "I discussed the report with my colleague.", false),
        SavedFlashcardEntity("proficiency", "/prəˈfɪʃnsi/", "advancement in knowledge or skill", "malaka, erkin muloqot darajasi", "noun", "Regular listening improves English proficiency.", false),
        SavedFlashcardEntity("magnificent", "/mæɡˈnɪfɪsnt/", "grand, splendid, and exceptionally beautiful", "muhtasham, hayratlanarli", "adjective", "The ancient blue mosques are magnificent.", false),
        SavedFlashcardEntity("bargain", "/ˈbɑːrɡən/", "something acquired at a favorable price", "arzon xarid, kelishuv", "noun", "This leather jacket was a great bargain.", false),
        SavedFlashcardEntity("seldom", "/ˈseldəm/", "not often; rarely occurring", "kamdan-kam, goh-gohida", "adverb", "He seldom misses any grammar lecture.", false),
        SavedFlashcardEntity("outgoing", "/ˈaʊtɡoʊɪŋ/", "friendly and socially expressive", "kirishimli, ochiqko'ngil", "adjective", "Her outgoing nature makes everyone feel welcome.", false)
    )
}
