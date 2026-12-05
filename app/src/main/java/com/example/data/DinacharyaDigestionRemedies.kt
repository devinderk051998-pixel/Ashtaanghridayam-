package com.example.data

import com.example.model.Remedy
import com.example.model.RemedyCategory

internal val dinacharyaAndDigestionRemedies: List<Remedy> = listOf(
    // 1. Dinacharya (7 remedies)
    Remedy(
        id = "ushnodaka_warm_water",
        title = "Ushnodaka (Gunguna Pani Therapy)",
        subtitle = "Subah uthte hi halka garam pani peene se pet saaf hota hai aur Agni jagti hai.",
        category = RemedyCategory.DINACHARYA,
        sanskritReference = "Sutrasthana Ch. 5 (Dravadravya Vijnaniya)",
        sanskritConcept = "Acharya Vagbhata kehte hain ki ubal kar thoda thanda kiya hua pani 'Ushnodaka' kahlata hai. Yeh Laghu (halka) hota hai, Jatharagni (digestive fire) ko tez karta hai, aur sharir ke Ama (toxins) ko pacha kar Vata-Kapha ko santulit karta hai.",
        bestTime = "Subah Khali Pet",
        doshaBalance = "Vata-Kapha Shamak",
        keywords = listOf("kabz", "constipation", "detox", "weight", "motapa", "garam pani", "morning", "agni", "pet saaf"),
        ingredients = listOf(
            "1 se 2 glass saaf peene ka pani",
            "Optional: 1 chutki Shunthi (saunth powder) ya kuch boond nimbu (agar Pitta prakriti na ho)"
        ),
        preparationAndUsage = listOf(
            "Saaf pani ko bartan mein daal kar kam se kam 5 minute ubal lein (aur adhik shakti ke liye 1/4 hissa jalne dein).",
            "Pani ko itna thanda hone dein ki aaram se ghoont-ghoont piya ja sake (gunguna rahe).",
            "Subah shauch ke baad ya uthne ke turant baad baith kar dheere-dheere sip karke piyein.",
            "Khane ke dauran bhi thoda gunguna pani lena pachan ke liye uttam mana gaya hai."
        ),
        precautions = "Tez garmi ke mausam mein ya jinhein bahut acidity, jalan (hyperacidity) ya raktapitta (bleeding disorder) ho, woh zyada garam pani na piyein; unke liye matke ka sadharan pani behtar hai."
    ),
    Remedy(
        id = "brahma_muhurta_jagaran",
        title = "Brahma Muhurta Jagaran",
        subtitle = "Suryoday se pehle uthne ki aadat jo dimaag ko shaant aur pachan ko strong rakhti hai.",
        category = RemedyCategory.DINACHARYA,
        sanskritReference = "Sutrasthana Ch. 2 (Dinacharya Adhyaya)",
        sanskritConcept = "'Brahme muhurte uttishthet swastho rakshartham ayushah' — Swasth vyakti ko apni aayu aur sehat ki raksha ke liye suryoday se lagbhag 48-96 minute pehle (Brahma Muhurta mein) uthna chahiye. Is samay Vata aur Sattva guna pradhan hote hain jo dhyan aur mal-visarjan mein madad karte hain.",
        bestTime = "Subah 4:30 - 5:30 AM",
        doshaBalance = "Tridosha Balance",
        keywords = listOf("sleep", "neend", "laziness", "susti", "stress", "tanav", "morning routine", "focus", "dimag"),
        ingredients = listOf(
            "Raat ka halka aur samay par bhojan (sone se 2-3 ghante pehle)",
            "Saaf, shant sone ka kamra"
        ),
        preparationAndUsage = listOf(
            "Raat ko 10:00 se 10:30 PM tak sone ki niyamit aadat banayein taaki 7 ghante ki neend poori ho.",
            "Suryoday se lagbhag 45 se 60 minute pehle uthein aur sabse pehle check karein ki pichhla khana achhe se pacha hai ya nahi.",
            "Uthne ke baad aankhon par thande ya sadharan pani ke chhinte maarein aur gunguna pani piyein.",
            "Rozana ek hi samay par uthne se sharir ki biological clock (Dosha cycle) set ho jati hai."
        ),
        precautions = "Agar pichhli raat neend poori nahi hui hai, ya aap bimar hain, ya raat ko der tak kaam kiya hai, toh zabardasti kam neend mein na uthein. Garbhavati mahilaon aur chhote bachchon ko poori neend zaroori hai."
    ),
    Remedy(
        id = "gandusha_oil_pulling",
        title = "Gandusha & Kavala (Til Tel Oil Pulling)",
        subtitle = "Mooh, daant, masoodon aur gale ki mazbooti ke liye Til ke tel se kulla karna.",
        category = RemedyCategory.DINACHARYA,
        sanskritReference = "Sutrasthana Ch. 22 (Gandusha Vidhi)",
        sanskritConcept = "Ashtanga Hridayam mein mooh bhar kar tel rokne ko 'Gandusha' aur mooh mein ghumane ko 'Kavala' kaha gaya hai. Til ka tel (Sesame oil) daanton ki jhadan, badbu, gale ki kharash aur hoth phatne ko rokta hai aur swad ki kshamta badhata hai.",
        bestTime = "Subah Brush ke Baad",
        doshaBalance = "Vata-Kapha Shamak",
        keywords = listOf("teeth", "daant", "gums", "masoode", "bad breath", "mooh ki badbu", "oil pulling", "til tel", "mouth ulcer", "chhale"),
        ingredients = listOf(
            "1 se 2 chammach shuddh Til ka Tel (Cold-pressed Sesame oil) ya Narial tel (Pitta prakriti ke liye)",
            "Gunguna pani kulla karne ke liye"
        ),
        preparationAndUsage = listOf(
            "Subah dant-safai aur jeebh safai ke baad 1-2 chammach halka gunguna Til ka tel mooh mein lein.",
            "Tel ko mooh ke andar 3 se 5 minute tak aaram se ghumayein (Kavala) ya bhara rakhein (Gandusha), jab tak ki mooh mein laar (saliva) na bhar jaye aur naak-aankh se halka pani na aane lage.",
            "Tel ko bilkul na niglein — ise dustbin ya sink mein thook dein.",
            "Iske baad gungune pani se achhe se kulla kar lein."
        ),
        precautions = "Tel ko galti se bhi nigalna nahi hai kyunki ismein mooh ke toxins aur bacteria mil jate hain. Mooh mein active chhale ya zakhm mein dard ho toh doctor ki salah se hi karein."
    ),
    Remedy(
        id = "abhyanga_self_massage",
        title = "Abhyanga (Rozana Tel Malish)",
        subtitle = "Thakan, body pain, rukhapan aur stress door karne ke liye gungune tel ki self-massage.",
        category = RemedyCategory.DINACHARYA,
        sanskritReference = "Sutrasthana Ch. 2 (Dinacharya)",
        sanskritConcept = "'Abhyangam acharet nityam, sa jara-shrama-vataha' — Acharya Vagbhata ke anusar rozana sharir par tel malish karne se budhapa der se aata hai, thakan door hoti hai, Vata dosha shaant hota hai, aankhon ki roshni aur neend behtar hoti hai.",
        bestTime = "Subah Nahane se Pehle",
        doshaBalance = "Best Vata Shamak",
        keywords = listOf("joint pain", "jodon ka dard", "dry skin", "rukhapan", "thakan", "fatigue", "stress", "neend", "massage", "til tel"),
        ingredients = listOf(
            "3 se 4 chammach shuddh Til ka Tel (sardiyon mein) ya Narial / Chandanadi Tel (garmiyon mein)"
        ),
        preparationAndUsage = listOf(
            "Tel ki katori ko garam pani ke bartan mein rakh kar halka gunguna kar lein (direct aag par na jalayein).",
            "Sabse pehle sar (Shira), kaan (Karna) aur pairon ke talwon (Pada) par malish karein.",
            "Baaki sharir par hathon aur pairon mein lambi disha mein aur jodon par golai (circular) ghumate hue 10-15 minute malish karein.",
            "20 minute baad gungune pani aur besan/mild ubtan se snan kar lein."
        ),
        precautions = "Jise tez bukhar (Jwara), badhazmi (Ajirna), kapha ki adhikta ya abhi-abhi Panchakarma shuddhi hui ho, unhein Abhyanga nahi karna chahiye."
    ),
    Remedy(
        id = "jihva_nirlekhana_tongue",
        title = "Jihva Nirlekhana (Jeebh ki Safai)",
        subtitle = "Jeebh par jami safed parat (Ama) hatane aur mooh ki badbu door karne ki vidhi.",
        category = RemedyCategory.DINACHARYA,
        sanskritReference = "Sutrasthana Ch. 2 (Dinacharya)",
        sanskritConcept = "Ashtanga Hridayam ke anusar jeebh par raat bhar jama hone wala kachra (Mala/Ama) swad granthiyon ko band karta hai aur badbu paida karta hai. Naram dhatu ke scraper se safai karne se pachan ke sanket bhi samajh aate hain.",
        bestTime = "Subah Brush ke Baad",
        doshaBalance = "Kapha-Ama Har",
        keywords = listOf("tongue", "jeebh", "bad breath", "swad", "taste", "ama", "toxins", "oral care"),
        ingredients = listOf(
            "Ek naram aur mude hue kinare wala Copper (Tamba), Steel ya Silver tongue cleaner (Jihva Nirlekhani)"
        ),
        preparationAndUsage = listOf(
            "Subah daant saaf karne ke baad jeebh ko bahar nikalein.",
            "Tongue cleaner ko jeebh ke pichhle hisse se aage ki taraf halke haath se 3 se 5 baar pherein.",
            "Har stroke ke baad cleaner ko saaf pani se dhoyein aur aakhir mein kulla karein."
        ),
        precautions = "Tez dhaar wale ya plastic ke sakht scraper se zor se na ragdein, warna jeebh chil sakti hai ya khoon aa sakta hai."
    ),
    Remedy(
        id = "dantadhavana_herbal",
        title = "Dantadhavana (Neem-Babool Datun / Manjan)",
        subtitle = "Daanton ki sadan aur masoodon ki sujan se bachav ke liye kashaya-tikta vanaspati.",
        category = RemedyCategory.DINACHARYA,
        sanskritReference = "Sutrasthana Ch. 2 (Dinacharya)",
        sanskritConcept = "Acharya Vagbhata ne Katu (teekha), Tikta (kadwa) aur Kashaya (kasaila) ras wale pedon jaise Arka, Nyagrodha, Khadira, Karanja, Neem ya Babool ki chhoti ungli jaisi moti datun ka varnan kiya hai. Yeh mooh ke Kapha ko saaf kar daanton ko mazboot karti hai.",
        bestTime = "Subah aur Raat Khane ke Baad",
        doshaBalance = "Kapha-Pitta Shamak",
        keywords = listOf("daant", "teeth", "cavity", "neem", "babool", "datun", "manjan", "masoode", "bleeding gums"),
        ingredients = listOf(
            "Taazi Neem ya Babool ki chhoti ungli jaisi patli tahni (Datun)",
            "Ya ghar par bana Triphala + Sendha Namak + Haldi ka bareek manjan"
        ),
        preparationAndUsage = listOf(
            "Datun ke ek sire ko daanton se chaba kar naram brush jaisa bana lein.",
            "Dheere-dheere upar aur neeche ke daanton aur masoodon par bina chot pahunchaye saaf karein.",
            "Agar manjan use karein toh chutki bhar powder mein 2 boond sarson/til tel mila kar ungli se masoodon ki malish karein aur kulla karein."
        ),
        precautions = "Jin logon ko tez Ajirna (indigestion), ulti, saans ki dikkat, mooh mein chhale ya daanton mein bahut sensitivity ho, woh sakht datun se bachein aur naram herbal manjan ya soft brush use karein."
    ),
    Remedy(
        id = "padabhyanga_foot_massage",
        title = "Padabhyanga (Sone se Pehle Pairon ki Malish)",
        subtitle = "Gehri neend, aankhon ki thakan aur pairon ki rukhapan-darar door karne ka nuskha.",
        category = RemedyCategory.DINACHARYA,
        sanskritReference = "Sutrasthana Ch. 2 (Abhyanga Prakarana)",
        sanskritConcept = "Ashtanga Hridayam kehta hai ki pairon mein aankhon aur sharir ki pramukh nadiyon se jude marma hote hain. Talwon par tel ya ghee malne se neend gehri aati hai, drishti (eyesight) tez hoti hai, aur pairon ki khurdurapan wa sciatica jaisi Vata takleef kam hoti hai.",
        bestTime = "Raat Sone se Pehle",
        doshaBalance = "Vata-Pitta Shamak",
        keywords = listOf("insomnia", "neend nahi aana", "sleep", "cracked heels", "adiyan phatna", "eyes", "aankh", "ghee", "foot massage"),
        ingredients = listOf(
            "1 chammach Shuddh Desi Ghee (aankhon aur garmi ke liye) ya Til ka Tel",
            "Purane suti (cotton) moje"
        ),
        preparationAndUsage = listOf(
            "Raat ko sone se pehle pairon ko gungune pani se dho kar tauliye se sukha lein.",
            "Halka gunguna Ghee ya Til tel lekar dono pairon ke talwon, anguliyon ke beech aur ediyon par 5-7 minute golai mein malish karein.",
            "Chadar gandi na ho isliye halka malmal kapda ya patle cotton socks pehen kar so jayein."
        ),
        precautions = "Agar pairon mein koi khula zakhm, fungal infection ya tez Kapha sardi-bukhar ho, toh malish karne se bachein. Subah uthne par phislan se bachne ke liye socks ke saath hi chalein."
    ),

    // 2. Digestion (Agni & Pet) (6 remedies)
    Remedy(
        id = "triphala_churna_agni",
        title = "Triphala Churna (Pet Safai aur Rasayana)",
        subtitle = "Purani kabz, gas, aur pachan ki kamzori ke liye teen phalon ka shreshtha yog.",
        category = RemedyCategory.DIGESTION,
        sanskritReference = "Sutrasthana Ch. 6 & Uttarasthana Ch. 39",
        sanskritConcept = "Haritaki (Harad), Vibhitaki (Baheda) aur Amalaki (Amla) ka mel Triphala kahlata hai. Ashtanga Hridayam ise Tridosha-har aur sabse uttam Rasayana manta hai jo aanton ki safai bina aadat lagaye karta hai aur aankhon ke liye bhi hitkari hai.",
        bestTime = "Raat Sone se Pehle",
        doshaBalance = "Tridosha Shamak",
        keywords = listOf("kabz", "constipation", "triphala", "amla", "harad", "pet saaf", "gas", "digestion", "eyes", "detox"),
        ingredients = listOf(
            "1/2 se 1 chammach (lagbhag 3-5 gram) shuddh Triphala Churna",
            "1 glass gunguna pani (ya Pitta prakriti mein Ghee/Shahad ke saath)"
        ),
        preparationAndUsage = listOf(
            "Raat ko khane ke kam se kam 1.5 se 2 ghante baad, sone se pehle 1/2 chammach Triphala Churna lein.",
            "Ise gungune pani ke saath phank lein ya pani mein ghol kar piyein.",
            "Agar churna bahut rukha lage toh 1/2 chammach ghee ke saath chat kar upar se gunguna pani pi sakte hain."
        ),
        precautions = "Garbhavati mahilaon (pregnancy), dast (diarrhea) ki sthiti aur bahut kamzor vyaktiyon ko Triphala nahi lena chahiye. Rozana zyada matra mein lene se pet mein marod ho sakti hai."
    ),
    Remedy(
        id = "takra_buttermilk_gut",
        title = "Takra (Ayurvedic Chhachh) Gut Tonic",
        subtitle = "Khane ke baad bharipan, IBS, bawaseer (piles) aur mand Agni ke liye amrit.",
        category = RemedyCategory.DIGESTION,
        sanskritReference = "Sutrasthana Ch. 5 (Ksheera-Dadhi-Takra Varga)",
        sanskritConcept = "Acharya Vagbhata kehte hain ki Dahi pachan mein bhari aur garam hota hai, par use matth kar banaya gaya 'Takra' (Chhachh) halka, Agni ko badhane wala aur Grahani (IBS), Shotha (sujan), aur Arsha (piles) ko door karne wala hota hai.",
        bestTime = "Dopahar Khane ke Saath/Baad",
        doshaBalance = "Vata-Kapha Shamak",
        keywords = listOf("chhachh", "buttermilk", "takra", "acidity", "ibs", "piles", "bawaseer", "bloating", "indigestion", "pet dard"),
        ingredients = listOf(
            "1/4 cup taaza meetha dahi (khatta na ho)",
            "3/4 cup sadharan pani",
            "1/4 chammach bhuna jeera powder",
            "Chutki bhar Sendha Namak aur thoda hara dhaniya"
        ),
        preparationAndUsage = listOf(
            "Taaze dahi mein teen guna pani daal kar mathani se achhe se math lein aur upar ka makkhan alag kar lein.",
            "Ismein bhuna jeera powder aur chutki bhar Sendha Namak milayein.",
            "Dopahar ke bhojan ke ant mein taaza bana hua Takra dheere-dheere piyein."
        ),
        precautions = "Raat ke samay, khaaskar sardi-khansi, asthama ya zakhm hone par chhachh na piyein. Khatti dahi se bana Takra acidity badha sakta hai."
    ),
    Remedy(
        id = "ardraka_saindhava_appetizer",
        title = "Ardraka + Saindhava (Khane se Pehle Adrak)",
        subtitle = "Bhookh na lagna, khana na pachna aur bharipan door karne ka klassik nuskha.",
        category = RemedyCategory.DIGESTION,
        sanskritReference = "Sutrasthana Ch. 6 (Annaraksha / Agni Deepana)",
        sanskritConcept = "Ayurveda mein bhojan ke aarambh mein Adrak (Ardraka) aur Sendha Namak (Saindhava) lena sarvottam mana gaya hai. Yeh jeebh ko saaf karta hai, laar (digestive enzymes) ko badhata hai aur Jatharagni ko pradipt karta hai.",
        bestTime = "Bhojan se 15 Min Pehle",
        doshaBalance = "Vata-Kapha Shamak",
        keywords = listOf("bhookh", "appetite", "indigestion", "badhazmi", "adrak", "ginger", "sendha namak", "gas", "bloating"),
        ingredients = listOf(
            "1/2 inch taaza Adrak (chheel kar patle tukde ya kaddukas)",
            "2 chutki Sendha Namak (Rock salt)",
            "2-3 boond taaza Nimbu ka ras"
        ),
        preparationAndUsage = listOf(
            "Taaze adrak ke chhote tukde par chutki bhar Sendha Namak aur 2 boond nimbu ras lagayein.",
            "Dopahar ya raat ke bhojan se 10-15 minute pehle ise achhe se chaba kar khayein.",
            "Isse pet halka rehta hai aur khana jaldi aur sahi se pachta hai."
        ),
        precautions = "Tez acidity, pet ke ulcer, gale mein jalan ya raktapitta (nosebleed/piles bleeding) wale log adrak ka sevan doctor ki salah ke bina na karein."
    ),
    Remedy(
        id = "hing_jeera_ajwain_gas",
        title = "Hing-Ajwain-Jeera Gas Nuskha",
        subtitle = "Pet mein gas, afara (bloating) aur marod mein turant aaram dene wala mishran.",
        category = RemedyCategory.DIGESTION,
        sanskritReference = "Chikitsasthana Ch. 14 (Gulma Chikitsa)",
        sanskritConcept = "Ashtanga Hridayam mein Vata-janit pet dard aur afare (Adhmana) ke liye Hing (Hingu), Ajwain aur Sendha Namak ko Vatanulomak bataya gaya hai — yani yeh ruki hui vayu ko neeche ki disha se nikal kar dard shaant karta hai.",
        bestTime = "Bhojan ke Baad / Zaroorat Par",
        doshaBalance = "Vata-Kapha Shamak",
        keywords = listOf("gas", "bloating", "afara", "stomach pain", "pet dard", "hing", "ajwain", "cramps", "marod"),
        ingredients = listOf(
            "1/2 chammach Ajwain (halki bhuni hui)",
            "1/2 chammach Jeera",
            "1 chutki shuddh Hing (Ghee mein halki bhuni hui)",
            "1 chutki Kala ya Sendha Namak"
        ),
        preparationAndUsage = listOf(
            "Ajwain aur Jeera ko sukhe tave par halka bhun kar koot lein aur usmein ghee mein bhuni chutki bhar Hing aur namak milayein.",
            "1/2 chammach mishran ko 1 glass gungune pani ke saath khane ke baad lein.",
            "Pet mein gas ki wajah se dard ho toh pet par halka gunguna sek bhi kar sakte hain."
        ),
        precautions = "High BP ke rogi namak ki matra bahut kam rakhein. Agar pet dard tez, lagatar ya bukhar/ulti ke saath ho toh turant doctor se milein."
    ),
    Remedy(
        id = "dhaniya_saunf_acidity",
        title = "Dhaniya-Saunf Sheeta Kashaya",
        subtitle = "Seene mein jalan, khatti dakaar (acidity) aur garmi mein pet thanda rakhne ka pani.",
        category = RemedyCategory.DIGESTION,
        sanskritReference = "Sutrasthana Ch. 5 & Chikitsasthana (Pitta Shamana)",
        sanskritConcept = "Ashtanga Hridayam ke anusar jab Pitta dosha badh jata hai toh 'Amlapitta' (acidity/jalan) hota hai. Sukha Dhaniya (Dhanyaka) aur Saunf (Mishreya) Sheeta virya aur Pitta-shamak hote hain jo bina Agni ko bujhaye jalan shaant karte hain.",
        bestTime = "Subah Khali Pet ya Dopahar",
        doshaBalance = "Pitta Shamak",
        keywords = listOf("acidity", "heartburn", "seene mein jalan", "khatti dakaar", "saunf", "dhaniya", "pitta", "garmi", "cooling"),
        ingredients = listOf(
            "1 chammach sabut Sukha Dhaniya (halka koota hua)",
            "1 chammach Saunf (Fennel seeds)",
            "1 chammach Dhage wali Mishri (optional)",
            "1 glass mitti ke ghade ya sadharan pani"
        ),
        preparationAndUsage = listOf(
            "Raat ko ek kanch ya mitti ke bartan mein 1 glass pani mein Dhaniya aur Saunf bhigo dein.",
            "Subah is pani ko haath se halka masal kar chhan lein.",
            "Chaho toh thodi mishri mila kar subah khali pet ya dopahar mein sip karke piyein."
        ),
        precautions = "Diabetes ke rogi mishri na milayein. Bahut thandi sardi-zukam mein ise subah khali pet peene se bachein."
    ),
    Remedy(
        id = "laja_manda_recovery",
        title = "Laja Manda (Kheel ka Halka Pani)",
        subtitle = "Dast (loose motion), kamzori aur bukhar ke baad pachan sudharne wala peeya.",
        category = RemedyCategory.DIGESTION,
        sanskritReference = "Sutrasthana Ch. 6 (Kritanna Varga)",
        sanskritConcept = "Ashtanga Hridayam mein bimar ya kamzor pachan wale vyakti ke liye sabse pehle 'Manda' (anaj ka patla pani) dene ka niyam hai. Dhaan ki kheel (Laja) se bana Manda sabse halka hota hai, pyaas aur dast rokta hai aur turant urja deta hai.",
        bestTime = "Din mein Kabhi Bhi (Bhojan ki Jagah)",
        doshaBalance = "Tridosha Balance",
        keywords = listOf("diarrhea", "loose motion", "dast", "weakness", "kamzori", "fever", "bukhar", "dehydration", "kheel", "rice water"),
        ingredients = listOf(
            "1/2 cup saaf Dhaan ki Kheel (Puffed paddy / Laja) ya halka bhuna chawal",
            "4 cup pani",
            "1 chutki Sendha Namak aur 1 chutki Shunthi (saunth)"
        ),
        preparationAndUsage = listOf(
            "Kheel ko saaf karke 4 cup pani mein dheemi aanch par 10-12 minute ubal lein.",
            "Jab kheel naram ho jaye toh chhalni se upar ka doodhiya pani (Manda) chhan kar alag kar lein.",
            "Ismein chutki bhar Sendha Namak aur Shunthi mila kar gunguna piyein."
        ),
        precautions = "Agar dast mein khoon aaye, tez bukhar ho ya dehydration ke lakshan (chakkar, mooh sukhna) dikhein toh turant ORS aur doctor ki sahayata lein."
    )
)
