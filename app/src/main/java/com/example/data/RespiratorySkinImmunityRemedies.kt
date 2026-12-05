package com.example.data

import com.example.model.Remedy
import com.example.model.RemedyCategory

internal val respiratorySkinImmunityRemedies: List<Remedy> = listOf(
    // 3. Sardi-Khansi (Respiratory) (5 remedies)
    Remedy(
        id = "shunthi_madhu_cough",
        title = "Shunthi (Saunth) aur Madhu Leham",
        subtitle = "Geeli ya sukhi khansi aur gale mein balgham jamne par aaram dene wala chatan.",
        category = RemedyCategory.SARDI_KHANSI,
        sanskritReference = "Chikitsasthana Ch. 3 (Kasa Chikitsa)",
        sanskritConcept = "Ashtanga Hridayam mein Kasa (khansi) ke liye Shunthi (sukhi adrak) ko 'Vishwabheshaja' yaani sabhi rogon ki aushadhi kaha gaya hai. Shahad (Madhu) Kapha ko kat-ta hai aur gale ki kharash ko naram karta hai.",
        bestTime = "Subah-Shaam Khane ke Baad",
        doshaBalance = "Kapha-Vata Shamak",
        keywords = listOf("khansi", "cough", "balgham", "phlegm", "saunth", "shunthi", "honey", "shahad", "gala", "throat"),
        ingredients = listOf(
            "1/4 chammach shuddh Shunthi (Saunth) powder",
            "1/4 chammach Kali Mirch ya Pippali ka bareek churna (optional)",
            "1 chammach shuddh kachcha Shahad (Madhu)"
        ),
        preparationAndUsage = listOf(
            "Ek chammach room-temperature shahad mein 1/4 chammach Shunthi powder achhe se mila kar paste (leham) bana lein.",
            "Ise dheere-dheere chat kar khayein aur upar se 15-20 minute tak thanda pani na piyein.",
            "Gale mein zyada sukhaapan ho toh 10 minute baad gunguna pani pi sakte hain."
        ),
        precautions = "1 saal se kam umra ke shishu ko shahad bilkul na dein. Shahad ko kabhi garam na karein. Agar khansi 1 hafte se zyada chale ya saans phule toh doctor ko dikhayein."
    ),
    Remedy(
        id = "tulsi_kali_mirch_kadha",
        title = "Tulsi, Adrak & Kali Mirch Kadha",
        subtitle = "Badalte mausam ki sardi, band naak, chheenk aur halka badan dard door karne ke liye.",
        category = RemedyCategory.SARDI_KHANSI,
        sanskritReference = "Sutrasthana Ch. 6 & Chikitsasthana (Pratishyaya / Jwara)",
        sanskritConcept = "Tulsi (Surasa), Maricha (Kali Mirch) aur Adrak milkar sharir ke Srotas (channels) mein jame Kapha ko pighlate hain. Ashtanga Hridayam ke anusar garam Kwath (kadha) Pranavaha Srotas (respiratory tract) ki rukawat kholta hai.",
        bestTime = "Subah ya Shaam",
        doshaBalance = "Kapha-Vata Shamak",
        keywords = listOf("sardi", "cold", "zukam", "kadha", "tulsi", "kali mirch", "adrak", "blocked nose", "fever", "immunity"),
        ingredients = listOf(
            "7-8 taazi Tulsi ki pattiyan",
            "1/2 inch koota hua Adrak",
            "3-4 dardari kooti Kali Mirch",
            "1 chhota tukda Dalchini aur thoda Gud (Jaggery)",
            "1.5 cup pani"
        ),
        preparationAndUsage = listOf(
            "Pani mein Tulsi, Adrak, Kali Mirch aur Dalchini daal kar madhyam aanch par ubalne rakhein.",
            "Jab pani ubal kar aadha (lagbhag 3/4 cup) reh jaye toh gas band kar dein aur thoda purana Gud ghol lein.",
            "Gunguna hone par chhan kar chai ki tarah dheere-dheere piyein."
        ),
        precautions = "Din mein 1-2 baar se zyada teekha kadha na piyein, warna Pitta badhne se acidity ya mooh ke chhale ho sakte hain. Garmi ke mausam mein matra aadhi rakhein."
    ),
    Remedy(
        id = "pratimarsha_nasya_ghee",
        title = "Pratimarsha Nasya (Naak mein 2 Boond Ghee/Tel)",
        subtitle = "Band naak, sinus, purana sar dard, baal jhadna aur neend sudharne ki dinacharya vidhi.",
        category = RemedyCategory.SARDI_KHANSI,
        sanskritReference = "Sutrasthana Ch. 20 (Nasya Vidhi)",
        sanskritConcept = "'Nasa hi shiraso dwaram' — Ashtanga Hridayam ke anusar naak hi sar (brain aur sinuses) ka dwar hai. Rozana naak mein 2 boond Anu Taila ya shuddh cow ghee dalne (Pratimarsha Nasya) se sinus saaf rehta hai, allergy kam hoti hai aur aankh-kaan-gale ko takat milti hai.",
        bestTime = "Subah Nahane ke Baad ya Sone se Pehle",
        doshaBalance = "Vata-Kapha-Pitta Balance",
        keywords = listOf("sinus", "migraine", "sar dard", "headache", "nasya", "allergy", "snoring", "kharrate", "ghee", "anu taila"),
        ingredients = listOf(
            "Shuddh Desi Cow Ghee (pighla hua, halka gunguna) ya Ayurvedic Anu Taila"
        ),
        preparationAndUsage = listOf(
            "Pichhli taraf sir jhuka kar let jayein aur takiya kandhon ke neeche rakhein.",
            "Dono nathunon (nostrils) mein 2-2 boond halka gunguna shuddh ghee ya Anu Taila daalein.",
            "Halki saans upar kheenchein aur 1-2 minute lete rahein. Agar gale mein tel ya balgham aaye toh thook dein."
        ),
        precautions = "Turant khana khane ke baad, pani peene ke baad, bahut tez sardi mein naak behne par ya garbhavastha mein Nasya na karein. Sirf shuddh aur saaf dropper ka upyog karein."
    ),
    Remedy(
        id = "haridra_saindhava_gargle",
        title = "Haridra-Saindhava Kavala (Haldi-Namak Garare)",
        subtitle = "Gale mein dard, sujan, tonsils aur khichkhich mein turant rahat.",
        category = RemedyCategory.SARDI_KHANSI,
        sanskritReference = "Sutrasthana Ch. 22 (Mukharoga / Kavala)",
        sanskritConcept = "Haldi (Haridra) aur Sendha Namak mein Kapha-nasak aur Vranaropana (zakhm bharne) ke gun hote hain. Ashtanga Hridayam ke anusar gungune drav se garare/kavala karne se gale ki shleshma (mucus) aur sujan kam hoti hai.",
        bestTime = "Subah aur Sone se Pehle",
        doshaBalance = "Kapha Shamak",
        keywords = listOf("sore throat", "gala dard", "tonsils", "haldi", "turmeric", "gargle", "garare", "voice", "awaz baithna"),
        ingredients = listOf(
            "1 glass gunguna pani",
            "1/4 chammach shuddh Haldi powder",
            "1/4 chammach Sendha Namak"
        ),
        preparationAndUsage = listOf(
            "Gungune pani mein Haldi aur Sendha Namak achhe se ghol lein.",
            "Is pani se gale ke andar tak 20-30 second ke liye garare (gargles) karein aur thook dein.",
            "Is prakriya ko 3-4 baar dohraayein aur baad mein 15 minute kuch thanda na khayein."
        ),
        precautions = "Pani ko nigalna nahi hai aur bahut tez garam pani se garare na karein warna gale ki naram parat jal sakti hai."
    ),
    Remedy(
        id = "mulethi_dalchini_mishri_mix",
        title = "Yashtimadhu-Dalchini-Elaichi Churna",
        subtitle = "Sukhi khansi, awaz baithna aur gale ki khushki door karne wala madhur yog.",
        category = RemedyCategory.SARDI_KHANSI,
        sanskritReference = "Chikitsasthana Ch. 3 (Vataja Kasa & Swarabheda)",
        sanskritConcept = "Ashtanga Hridayam mein sukhi khansi aur awaz baithne (Swarabheda) par Yashtimadhu (Mulethi), Elaichi aur Mishri ko gale ko tar rakhne wala (Kanthya) bataya gaya hai. Yeh sukhe gale ko poshan deta hai.",
        bestTime = "Din mein 2-3 Baar",
        doshaBalance = "Vata-Pitta Shamak",
        keywords = listOf("dry cough", "sukhi khansi", "mulethi", "licorice", "awaz", "hoarse voice", "dalchini", "elaichi", "throat"),
        ingredients = listOf(
            "1 chammach Mulethi (Yashtimadhu) powder",
            "1/4 chammach Dalchini powder",
            "1/4 chammach Chhoti Elaichi powder",
            "1 chammach Dhage wali Mishri (pisi hui)"
        ),
        preparationAndUsage = listOf(
            "Sabhi churno ko mila kar ek saaf kanch ke jar mein rakh lein.",
            "Ek baar mein 1/4 se 1/2 chammach churna lein aur 1 chammach ghee ya shahad ke saath (ya sirf dheere-dheere chus kar) sevan karein.",
            "Gale mein khushki mehsoos hone par mulethi ka chhota tukda bhi mooh mein rakh kar chusa ja sakta hai."
        ),
        precautions = "High Blood Pressure (uchch raktachap) ke rogi Mulethi ka niyamit aur adhik sevan na karein. Diabetes ke rogi Mishri ko chhod dein."
    ),

    // 4. Skin & Hair (5 remedies)
    Remedy(
        id = "udvartana_herbal_ubtan",
        title = "Udvartana (Chana-Haldi-Triphala Ubtan)",
        subtitle = "Twacha ki chamak, pasine ki badbu aur charbi (Kapha) kam karne ka sukha ubtan.",
        category = RemedyCategory.SKIN_HAIR,
        sanskritReference = "Sutrasthana Ch. 2 (Dinacharya - Udvartana)",
        sanskritConcept = "'Udvartanam kaphaharam medasah pravilayanam' — Acharya Vagbhata kehte hain ki sugandhit aushadhiyon ke churna se sharir par upar ki disha mein malish karne (Udvartana) se Kapha ghat-ta hai, twacha tight aur chamakdar hoti hai aur rom-kup (pores) khulte hain.",
        bestTime = "Subah Nahane se Pehle (Hafte mein 2-3 Baar)",
        doshaBalance = "Kapha-Meda Har",
        keywords = listOf("skin glow", "ubtan", "tanning", "besan", "haldi", "body odor", "pasina", "weight", "cellulite", "exfoliation"),
        ingredients = listOf(
            "2 chammach Besan (Chane ka aata) ya Masoor dal powder",
            "1/2 chammach Triphala powder",
            "1/4 chammach Kasturi Haldi (Manjistha/Haldi)",
            "Gulab jal ya Kachcha doodh / pani (paste banane ke liye)"
        ),
        preparationAndUsage = listOf(
            "Sabhi sukhe powder ko mila lein. Agar skin oily hai toh sukha ya gulab jal ke saath, aur dry hai toh thode kachche doodh/dahi ke saath paste banayein.",
            "Nahane se pehle poore sharir ya chehre par halke haath se neeche se upar ki taraf (pratiloma gati) malish karein.",
            "5-10 minute sukhne ke baad gungune ya sadharan pani se dho lein (sabun ki zaroorat nahi padegi)."
        ),
        precautions = "Bahut sensitive skin, active eczema ya kati-chhili twacha par zor se na ragdein. Pehle haath ke chhote hisse par patch test zaroor karein."
    ),
    Remedy(
        id = "bhringraj_narial_hair_oil",
        title = "Bhringraj-Amla Kesha Taila (Baalon ka Tel)",
        subtitle = "Baal jhadna, samay se pehle safed hona aur rusi (dandruff) rokne ka gharelu tel.",
        category = RemedyCategory.SKIN_HAIR,
        sanskritReference = "Uttarasthana Ch. 24 (Shiroroga Pratishedha)",
        sanskritConcept = "Ashtanga Hridayam mein Khalitya (hair fall) aur Palitya (premature greying) ka mukhya karan badha hua Pitta aur Vata bataya gaya hai. Bhringraj ('Keshraj') aur Amla Pitta ko shaant karke baalon ki jadon ko majboot karte hain.",
        bestTime = "Raat Sone se Pehle (Hafte mein 2-3 Baar)",
        doshaBalance = "Pitta-Vata Shamak",
        keywords = listOf("hair fall", "baal jhadna", "greying", "safed baal", "dandruff", "bhringraj", "amla", "narial tel", "scalp"),
        ingredients = listOf(
            "100 ml shuddh Narial Tel ya Til Tel",
            "1 chammach Bhringraj pattiyon ka powder (ya taaza ras)",
            "1 chammach sukha Amla powder",
            "1 chammach Methi dana (bhigoya/koota hua)"
        ),
        preparationAndUsage = listOf(
            "Ek bhari tale ki kadhai mein Narial tel ko bilkul dheemi aanch par rakhein aur usmein Bhringraj, Amla aur Methi daalein.",
            "5-7 minute bilkul halki aanch par pakayein jab tak jhaag shaant na ho jaye (jalne na dein).",
            "Thanda hone par kapde se chhan kar kanch ki shishi mein bhar lein. Ungliyon ke poron se sir ki jadon mein 10 minute halke se malish karein aur subah mild herbal wash se dho lein."
        ),
        precautions = "Agar sinus ya tez sardi ho toh raat bhar thanda narial tel sar par na lagayein; nahane se 1 ghanta pehle halka gunguna karke lagana behtar hai."
    ),
    Remedy(
        id = "chandan_gulab_face_lepa",
        title = "Chandan-Manjistha Mukha Lepa",
        subtitle = "Chehre ki jalan, dhoop ki tanning aur daag-dhabbe kam karne wala sheetal lepa.",
        category = RemedyCategory.SKIN_HAIR,
        sanskritReference = "Sutrasthana / Uttarasthana (Varnya & Mukhadushika)",
        sanskritConcept = "Ashtanga Hridayam mein 'Varnya' (rangat aur glow badhane wali) aushadhiyon mein Shweta Chandan aur Manjistha ka pramukh sthan hai. Yeh Rakta aur Pitta ki garmi ko shaant karke twacha ko saaf aur naram banate hain.",
        bestTime = "Dopahar ya Shaam",
        doshaBalance = "Pitta-Rakta Shamak",
        keywords = listOf("face pack", "glow", "tanning", "acne marks", "chandan", "sandalwood", "manjistha", "gulab jal", "pitta"),
        ingredients = listOf(
            "1 chammach shuddh Safed Chandan powder",
            "1/2 chammach Manjistha powder (ya Multani Mitti oily skin ke liye)",
            "2 chammach shuddh Gulab Jal"
        ),
        preparationAndUsage = listOf(
            "Chandan aur Manjistha mein Gulab Jal mila kar ek mulayam paste (Lepa) bana lein.",
            "Saaf chehre par patli parat lagayein aur aankhon ke aas-paas ka hissa chhod dein.",
            "12-15 minute baad (jab aadha sookh jaye, poora patthar jaisa sookhne se pehle) sadharan pani se dho lein."
        ),
        precautions = "Face pack ko poori tarah chhatakne tak na sukhayein warna jhurriyan aa sakti hain. Nakli chemical-yukt chandan ki jagah asli wood powder hi use karein."
    ),
    Remedy(
        id = "neem_haldi_skin_lepa",
        title = "Neem-Haridra Twacha Lepa",
        subtitle = "Keel-muhase (pimples), khujli aur ghamoriyon ko shaant karne ka herbal lepa.",
        category = RemedyCategory.SKIN_HAIR,
        sanskritReference = "Chikitsasthana Ch. 19 (Kushtha / Twacha Vikar)",
        sanskritConcept = "Neem (Nimba) aur Haldi (Haridra) dono Tikta-Kashaya ras wale aur 'Krimighna' (antibacterial/antifungal) hain. Ashtanga Hridayam mein inhein twacha ke doshon, khujli aur phode-phunsi ko shuddh karne wala bataya gaya hai.",
        bestTime = "Shaam ko Ya Zaroorat Par",
        doshaBalance = "Pitta-Kapha Shamak",
        keywords = listOf("pimples", "acne", "muhase", "itching", "khujli", "neem", "haldi", "rash", "ghamori"),
        ingredients = listOf(
            "10-12 taazi Neem ki pattiyan (peesi hui) ya 1 chammach Neem powder",
            "1/4 chammach shuddh Haldi",
            "Thoda sa Aloevera gel ya sadharan pani"
        ),
        preparationAndUsage = listOf(
            "Neem ki pattiyon ko saaf dho kar sil-batte ya mixer mein thode pani ke saath pees lein aur Haldi milayein.",
            "Is paste ko sirf prabhavit hisse (pimples ya khujli wali jagah) par 10-15 minute ke liye lagayein.",
            "Baad mein thande ya sadharan pani se dho kar naram tauliye se thapthapa kar sukhayein."
        ),
        precautions = "Khule ya khoon nikalne wale zakhm par sidhe na lagayein. Agar fungal infection ya daad fail raha ho toh skin doctor se check zaroor karwayein."
    ),
    Remedy(
        id = "yashtimadhu_ghee_lip_balm",
        title = "Shata-Dhauta Ghrita / Mulethi Ghee Balm",
        subtitle = "Phate honth, dry skin aur hathon-pairon ki jalan mein naram poshan.",
        category = RemedyCategory.SKIN_HAIR,
        sanskritReference = "Sutrasthana Ch. 15 & Chikitsa (Ropana)",
        sanskritConcept = "Ashtanga Hridayam mein Desi Ghee aur Yashtimadhu (Mulethi) ke mel ko 'Ropana' aur 'Snehana' kaha gaya hai — yeh rukhi, phati hui twacha ko gehrai se nami deta hai aur Pitta ki jalan ko shaant karta hai.",
        bestTime = "Raat Sone se Pehle",
        doshaBalance = "Vata-Pitta Shamak",
        keywords = listOf("chapped lips", "phate honth", "dry skin", "burning skin", "ghee", "mulethi", "moisturizer", "winter care"),
        ingredients = listOf(
            "1 chammach Shuddh Cow Ghee",
            "1/4 chammach bareek chhana hua Mulethi (Yashtimadhu) powder ya thoda Kesar"
        ),
        preparationAndUsage = listOf(
            "Shuddh Ghee ko ek katori mein thode se thande pani ke saath chammach se phent kar aur mulayam/safed bana sakte hain (ya sidhe ghee use karein).",
            "Ismein ek chutki bareek Mulethi powder milayein.",
            "Raat ko sone se pehle phate honthon, rukhi kohniyon ya naabhi par halke se lagayein."
        ),
        precautions = "Bahut oily ya acne-prone chehre par zyada ghee na lagayein, sirf honth ya rukhe hisson tak seemit rakhein."
    ),

    // 5. Immunity & Rasayana (5 remedies)
    Remedy(
        id = "madhu_honey_rules",
        title = "Madhu (Shahad) Sevan ke Sahi Niyam",
        subtitle = "Shahad kab zeher (Viruddha) ban jata hai aur kaise use amrit ki tarah lein.",
        category = RemedyCategory.IMMUNITY_RASAYANA,
        sanskritReference = "Sutrasthana Ch. 5 (Madhu Varga) & Ch. 7 (Viruddha Ahara)",
        sanskritConcept = "Ashtanga Hridayam mein Acharya Vagbhata ne sakht chetavani di hai: 'Ushnam na madhu yojayet' — Shahad ko kabhi garam nahi karna chahiye, na garam pani/chai mein ubalna chahiye, aur na hi Ghee ke saath barabar matra (equal weight) mein milana chahiye. Garam karne par Madhu 'Ama' (toxic) ban jata hai.",
        bestTime = "Subah Room-Temp Pani ke Saath",
        doshaBalance = "Kapha Shamak (Yogavahi)",
        keywords = listOf("honey", "shahad", "madhu", "weight loss", "rules", "ghee honey", "warm water", "viruddha ahara", "toxins"),
        ingredients = listOf(
            "1 chammach shuddh kachcha Shahad (Raw Unheated Honey)",
            "1 glass Sadharan / bilkul halka gunguna pani (jo mooh na jalaye)"
        ),
        preparationAndUsage = listOf(
            "Shahad ko kabhi gas par na pakayein aur na hi bhaap nikalte garam pani, doodh ya kadhe mein daalein.",
            "Pani ya kadha jab room-temperature (bilkul halka gun-guna, lagbhag 40°C se kam) ho jaye, tabhi usmein shahad gholein.",
            "Ghee aur Shahad saath lena ho toh unki matra hamesha alag rakhein (jaise 2 bhag ghee + 1 bhag shahad, kabhi 1:1 barabar nahi)."
        ),
        precautions = "1 saal se chhote bachchon ko shahad kabhi na dein. Bahut garmi ke mausam mein ya Pitta prakriti walon ko zyada shahad nahi khana chahiye."
    ),
    Remedy(
        id = "amalaki_rasayana_immunity",
        title = "Amalaki (Amla) Rasayana",
        subtitle = "Daily immunity, aankhon ki roshni, baal aur jawan urja (Ojas) badhane ka best phal.",
        category = RemedyCategory.IMMUNITY_RASAYANA,
        sanskritReference = "Uttarasthana Ch. 39 (Rasayana Vidhi)",
        sanskritConcept = "Ashtanga Hridayam mein Amla (Amalaki) ko Rasayana shreni mein sarvochcha sthan mila hai. Ismein lavan (namak) ke alawa baaki paanchon ras hote hain, yeh Tridosha ko balance karta hai, Ojas (immunity) badhata hai aur acidity ko rokta hai.",
        bestTime = "Subah Khali Pet",
        doshaBalance = "Tridosha Shamak (Pitta Best)",
        keywords = listOf("amla", "immunity", "vitamin c", "ojas", "anti aging", "eyes", "hair", "acidity", "rasayana"),
        ingredients = listOf(
            "15-20 ml taaza Amla ras ya 1/2 chammach shuddh Amla Churna",
            "1 chammach room-temp Shahad ya 1/2 chammach Cow Ghee"
        ),
        preparationAndUsage = listOf(
            "Taaze Amla ka ras nikal kar usmein barabar sadharan pani milayein aur subah khali pet piyein.",
            "Ya Amla Churna ko 1 chammach shahad ya ghee ke saath mila kar subah lein.",
            "Mausam mein roz 1 taaza Amla murabba (kam chini wala) ya chatni ke roop mein khana bhi uttam hai."
        ),
        precautions = "Jinhein tez sardi-zukam ya kapha ki jhakdan ho, woh taaza thanda amla ras subah lene se pehle doctor ya vaidya se poochhein. Amla lene ke 30 minute tak doodh na piyein."
    ),
    Remedy(
        id = "guduchi_giloy_kwath",
        title = "Guduchi (Giloy) Amrita Kwath",
        subtitle = "Baar-baar hone wale bukhar, kamzori aur kam immunity ke liye 'Amrita' bel.",
        category = RemedyCategory.IMMUNITY_RASAYANA,
        sanskritReference = "Chikitsasthana Ch. 1 (Jwara) & Sutrasthana Ch. 6",
        sanskritConcept = "Giloy ko Ayurveda mein 'Amrita' kaha gaya hai kyunki yeh sookhti nahi aur Ojas ki raksha karti hai. Ashtanga Hridayam ke anusar Guduchi Jwara (fever) ke baad ki kamzori mitati hai, liver ko sahara deti hai aur Pitta-Kapha dono ko shaant karti hai.",
        bestTime = "Subah Khali Pet",
        doshaBalance = "Tridosha Shamak",
        keywords = listOf("giloy", "guduchi", "fever", "bukhar", "immunity", "liver", "kamzori", "weakness", "dengue recovery"),
        ingredients = listOf(
            "1 ungli ke barabar (4-5 inch) taazi Giloy ki dandi (stem) ya 1/2 chammach Giloy powder",
            "2-3 Tulsi patte",
            "2 cup pani"
        ),
        preparationAndUsage = listOf(
            "Giloy ki dandi ko dho kar halka koot lein taaki uska ras bahar aa sake.",
            "2 cup pani mein Giloy aur Tulsi daal kar dheemi aanch par ubalne dein jab tak pani 1/2 cup na reh jaye.",
            "Chhan kar halka gunguna hone par subah khali pet piyein."
        ),
        precautions = "Autoimmune diseases (jaise rheumatoid arthritis, lupus) ya pregnancy mein Giloy lene se pehle doctor ki salah zaroor lein. Diabetes ki dawa lene wale log blood sugar check karte rahein."
    ),
    Remedy(
        id = "haldi_ashwagandha_ksheera",
        title = "Haridra-Ashwagandha Ksheera (Golden Milk)",
        subtitle = "Sharirik kamzori, thakan, tanav aur gehri neend ke liye raat ka poshak doodh.",
        category = RemedyCategory.IMMUNITY_RASAYANA,
        sanskritReference = "Sutrasthana Ch. 5 (Ksheera Varga) & Uttarasthana",
        sanskritConcept = "Ashtanga Hridayam mein Cow Milk (Goksheera) ko 'Jeevaniya' (jeevan shakti dene wala) aur 'Balya' bataya gaya hai. Ismein chutki bhar Haldi, Kali Mirch aur Ashwagandha milane se iski bharipan kam hota hai aur yeh nason ko takat deta hai.",
        bestTime = "Raat Sone se 30 Min Pehle",
        doshaBalance = "Vata-Pitta Shamak",
        keywords = listOf("sleep", "weakness", "ashwagandha", "haldi doodh", "turmeric milk", "stress", "stamina", "balya", "bones"),
        ingredients = listOf(
            "1 cup shuddh Gai ka Doodh (ya A2 milk)",
            "1/4 chammach shuddh Haldi",
            "1/4 chammach Ashwagandha powder",
            "1 chutki Kali Mirch ya Jaiphal (Nutmeg) aur chhoti Elaichi"
        ),
        preparationAndUsage = listOf(
            "Doodh mein Haldi, Ashwagandha aur Elaichi daal kar 3-4 minute dheemi aanch par ubal lein.",
            "Aanch se utar kar gunguna hone dein aur chaho toh thodi Mishri ya Gud (doodh thoda thanda hone par) milayein.",
            "Raat ko sone se aadha ghanta pehle aaram se piyein."
        ),
        precautions = "Lactose intolerance wale log doodh ki jagah badam ka doodh ya pani lein. Thyroid ya autoimmune condition mein Ashwagandha doctor se poochh kar hi lein."
    ),
    Remedy(
        id = "munakka_kharjura_mantha",
        title = "Munakka & Khajoor Mantha (Ojas Drink)",
        subtitle = "Thakan, khoon ki kami (low energy), chakkar aur garmi ki kamzori door karne ka drink.",
        category = RemedyCategory.IMMUNITY_RASAYANA,
        sanskritReference = "Sutrasthana Ch. 5 & Ch. 6 (Phala Varga / Mantha)",
        sanskritConcept = "Draksha (Munakka) aur Kharjura (Khajoor) ko Ashtanga Hridayam mein 'Mridvika' aur 'Shramahara' (thakan mitane wala) kaha gaya hai. Bhigoye hue munakke aur khajoor se bana Mantha (shaken drink) Pitta ko shaant kar Ojas aur rakta dhatu ko poshan deta hai.",
        bestTime = "Subah Nashte se Pehle ya Dopahar",
        doshaBalance = "Vata-Pitta Shamak",
        keywords = listOf("energy", "fatigue", "thakan", "anemia", "khoon ki kami", "munakka", "raisins", "dates", "khajoor", "summer"),
        ingredients = listOf(
            "7-8 beej nikale hue Munakka (Black raisins)",
            "2 naram Khajoor (Dates, beej nikale hue)",
            "1 chutki Chhoti Elaichi powder",
            "1 glass peene ka pani"
        ),
        preparationAndUsage = listOf(
            "Raat ko Munakka aur Khajoor ko achhe se dho kar 1 glass saaf pani mein bhigo dein.",
            "Subah dono ko usi pani mein haath se ya mixer mein achhe se phent (blend) lein aur chutki bhar Elaichi mila dein.",
            "Subah khali pet ya thakan lagne par dheere-dheere piyein aur bache hue reshe chaba kar khayein."
        ),
        precautions = "Diabetes (Madhumeha) ke rogi yeh meetha drink na piyein kyunki Munakka aur Khajoor mein natural sugar adhik hoti hai. Kapha aur sardi-khansi mein ise thanda na piyein."
    )
)
