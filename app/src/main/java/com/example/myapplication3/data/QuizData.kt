package com.example.myapplication3.data

object QuizData {

    // 🔒 HOUSE VAR MI KONTROLÜ (GÜVENLİ)
    fun hasQuizForHouse(house: String): Boolean {
        val key = house.trim().uppercase()
        return questions.any { it.house == key }
    }

    // 🔒 HOUSE'A GÖRE SORU GETİR (GÜVENLİ)
    fun getQuestionsByHouse(house: String): List<QuizQuestion> {
        val key = house.trim().uppercase()
        return questions.filter { it.house == key }
    }

    val questions = listOf(

        // 🐺 STARK
        QuizQuestion("House Stark'ın mottosu nedir?",
            listOf("Fire and Blood","Winter Is Coming","Hear Me Roar","Ours Is the Fury"),1,"STARK"),

        QuizQuestion("Ned Stark'ın kılıcının adı nedir?",
            listOf("Needle","Ice","Longclaw","Oathkeeper"),1,"STARK"),

        QuizQuestion("Arya Stark'a kılıç eğitimi veren kişi kimdir?",
            listOf("The Hound","Syrio Forel","Brienne","Jon Snow"),1,"STARK"),

        QuizQuestion("House Stark'ın merkezi neresidir?",
            listOf("Winterfell","Castle Black","The Eyrie","Riverrun"),0,"STARK"),

        QuizQuestion("Jon Snow nerede büyümüştür?",
            listOf("King's Landing","Winterfell","Dragonstone","The Wall"),1,"STARK"),

        QuizQuestion("Bran Stark'ın özel yeteneği nedir?",
            listOf("Warging","Faceless","Dragon riding","Alchemy"),0,"STARK"),

        QuizQuestion("Robb Stark hangi unvanla anılır?",
            listOf("King in the North","Hand of the King","Warden of South","Kingslayer"),0,"STARK"),

        QuizQuestion("House Stark hangi bölgeyi yönetir?",
            listOf("The North","The Reach","Dorne","The Vale"),0,"STARK"),

        QuizQuestion("Sansa Stark ilk kiminle nişanlandı?",
            listOf("Joffrey","Tommen","Ramsay","Renly"),0,"STARK"),

        QuizQuestion("Stark hanesinin hayvanı nedir?",
            listOf("Wolf","Lion","Dragon","Stag"),0,"STARK"),

        // 🐉 TARGARYEN
        QuizQuestion("House Targaryen'ın mottosu nedir?",
            listOf("Fire and Blood","Winter Is Coming","Hear Me Roar","Growing Strong"),0,"TARGARYEN"),

        QuizQuestion("Daenerys kaç ejderhaya sahiptir?",
            listOf("1","2","3","4"),2,"TARGARYEN"),

        QuizQuestion("Bunlardan hangisi Daenerys'in ejderhası değildir?",
            listOf("Drogon","Rhaegal","Viserion","Balerion"),3,"TARGARYEN"),

        QuizQuestion("Targaryenler aslen nerelidir?",
            listOf("Valyria","Westeros","Braavos","Pentos"),0,"TARGARYEN"),

        QuizQuestion("Jon Snow'un gerçek adı nedir?",
            listOf("Aegon Targaryen","Rhaegar","Viserys","Aemon"),0,"TARGARYEN"),

        QuizQuestion("Targaryen hanesinin simgesi nedir?",
            listOf("Three-headed dragon","Lion","Wolf","Stag"),0,"TARGARYEN"),

        QuizQuestion("Daenerys'in lakabı nedir?",
            listOf("Mother of Dragons","Queen of North","Kingslayer","Stormborn"),0,"TARGARYEN"),

        QuizQuestion("Dragonstone kime aittir?",
            listOf("Targaryen","Stark","Lannister","Baratheon"),0,"TARGARYEN"),

        QuizQuestion("Rhaegar Targaryen'i kim öldürdü?",
            listOf("Ned Stark","Robert Baratheon","Jaime","Arthur Dayne"),1,"TARGARYEN"),

        QuizQuestion("Targaryenlerin gücünün kaynağı neydi?",
            listOf("Ejderhalar","Altın","Büyü","Donanma"),0,"TARGARYEN"),

        // 🦁 LANNISTER
        QuizQuestion("House Lannister'ın mottosu nedir?",
            listOf("Hear Me Roar","Fire and Blood","Winter Is Coming","Growing Strong"),0,"LANNISTER"),

        QuizQuestion("Kingslayer kimdir?",
            listOf("Jaime","Tyrion","Cersei","Sandor"),0,"LANNISTER"),

        QuizQuestion("Casterly Rock kime aittir?",
            listOf("Lannister","Stark","Tyrell","Baratheon"),0,"LANNISTER"),

        QuizQuestion("Tyrion'un lakabı nedir?",
            listOf("The Imp","Kingslayer","Littlefinger","The Hound"),0,"LANNISTER"),

        QuizQuestion("Lannister serveti nereden gelir?",
            listOf("Altın madenleri","Vergi","Ticaret","Ejderha"),0,"LANNISTER"),

        QuizQuestion("Cersei'nin kardeşi olmayan kimdir?",
            listOf("Jaime","Tyrion","Joffrey","Robert"),3,"LANNISTER"),

        QuizQuestion("Jaime hangi örgütün üyesidir?",
            listOf("Kingsguard","Night's Watch","Faceless Men","Maesters"),0,"LANNISTER"),

        QuizQuestion("Lannisterların yönettiği bölge?",
            listOf("Westerlands","North","Reach","Dorne"),0,"LANNISTER"),

        QuizQuestion("Tywin Lannister'ın unvanı neydi?",
            listOf("Hand of the King","King in the North","Warden of East","High Septon"),0,"LANNISTER"),

        QuizQuestion("Lannister hanesinin hayvanı nedir?",
            listOf("Lion","Wolf","Dragon","Stag"),0,"LANNISTER"),

        // 🦌 BARATHEON
        QuizQuestion("House Baratheon'un mottosu nedir?",
            listOf("Ours Is the Fury","Fire and Blood","Hear Me Roar","Winter Is Coming"),0,"BARATHEON"),

        QuizQuestion("Robert Baratheon hangi unvanla tahta çıktı?",
            listOf("Usurper","Kingslayer","Dragonlord","Warden"),0,"BARATHEON"),

        QuizQuestion("Baratheon hanesinin simgesi nedir?",
            listOf("Stag","Lion","Dragon","Kraken"),0,"BARATHEON"),

        QuizQuestion("Stannis Baratheon hangi dine inanır?",
            listOf("Lord of Light","Seven","Old Gods","Drowned God"),0,"BARATHEON"),

        QuizQuestion("Renly Baratheon hangi bölgeyi kontrol ediyordu?",
            listOf("The Reach","The North","Dorne","Iron Islands"),0,"BARATHEON"),

        QuizQuestion("Baratheonların ana kalesi neresidir?",
            listOf("Storm's End","Dragonstone","King's Landing","Highgarden"),0,"BARATHEON"),

        QuizQuestion("Robert Baratheon'u kim öldürdü?",
            listOf("Yaban domuzu","Cersei","Jaime","Ned Stark"),0,"BARATHEON"),

        QuizQuestion("Stannis Baratheon'un danışmanı kimdi?",
            listOf("Melisandre","Varys","Littlefinger","Pycelle"),0,"BARATHEON"),

        QuizQuestion("Baratheon hanesi hangi savaşla öne çıktı?",
            listOf("Robert's Rebellion","War of Five Kings","Blackfyre Rebellion","Dornish War"),0,"BARATHEON"),

        QuizQuestion("Baratheon hanesi aslen hangi haneden gelir?",
            listOf("Targaryen","Stark","Lannister","Arryn"),0,"BARATHEON"),

        // 🐙 GREYJOY
        QuizQuestion("House Greyjoy'un mottosu nedir?",
            listOf("We Do Not Sow","Fire and Blood","Ours Is the Fury","Growing Strong"),0,"GREYJOY"),

        QuizQuestion("Greyjoy hanesinin simgesi nedir?",
            listOf("Kraken","Stag","Lion","Wolf"),0,"GREYJOY"),

        QuizQuestion("Greyjoylar hangi bölgeyi yönetir?",
            listOf("Iron Islands","Dorne","The Reach","The Vale"),0,"GREYJOY"),

        QuizQuestion("Theon Greyjoy nerede rehin büyütüldü?",
            listOf("Winterfell","Pyke","King's Landing","Dragonstone"),0,"GREYJOY"),

        QuizQuestion("Balon Greyjoy kaç kez isyan etti?",
            listOf("2","1","3","4"),0,"GREYJOY"),

        QuizQuestion("Greyjoylar hangi dine inanır?",
            listOf("Drowned God","Seven","Old Gods","Lord of Light"),0,"GREYJOY"),

        QuizQuestion("Yara Greyjoy'un lakabı nedir?",
            listOf("Asha","Iron Queen","Kraken","Sea Wolf"),0,"GREYJOY"),

        QuizQuestion("Greyjoyların ana kalesi neresidir?",
            listOf("Pyke","Iron Holt","Deepwood Motte","Storm's End"),0,"GREYJOY"),

        QuizQuestion("Greyjoylar için önemli ritüel nedir?",
            listOf("Boğulup dirilme","Ejderha binme","Kan yemini","Yedi duası"),0,"GREYJOY"),

        QuizQuestion("Greyjoy felsefesi hangisidir?",
            listOf("What is dead may never die","Winter is Coming","Hear Me Roar","Fire and Blood"),0,"GREYJOY"),


        // 🌹 TYRELL
        QuizQuestion("House Tyrell'in mottosu nedir?",
            listOf("Growing Strong","Ours Is the Fury","Fire and Blood","Hear Me Roar"),0,"TYRELL"),

        QuizQuestion("Tyrell hanesinin simgesi nedir?",
            listOf("Rose","Lion","Stag","Dragon"),0,"TYRELL"),

        QuizQuestion("Tyrelllar hangi bölgeyi yönetir?",
            listOf("The Reach","Dorne","The North","Iron Islands"),0,"TYRELL"),

        QuizQuestion("Margaery Tyrell kaç kralla evlendi?",
            listOf("3","1","2","4"),0,"TYRELL"),

        QuizQuestion("Olenna Tyrell'in lakabı nedir?",
            listOf("Queen of Thorns","Rose Queen","Iron Lady","Golden Widow"),0,"TYRELL"),

        QuizQuestion("Tyrell hanesinin ana kalesi neresidir?",
            listOf("Highgarden","Casterly Rock","Storm's End","The Eyrie"),0,"TYRELL"),

        QuizQuestion("Tyrelllar Lannisterlara neyle destek verdi?",
            listOf("Gıda","Altın","Ejderha","Donanma"),0,"TYRELL"),

        QuizQuestion("Margaery Tyrell ilk kiminle evlendi?",
            listOf("Renly Baratheon","Joffrey","Tommen","Stannis"),0,"TYRELL"),

        QuizQuestion("Tyrell hanesi hangi savaşta taraf oldu?",
            listOf("War of Five Kings","Robert's Rebellion","Blackfyre","Dornish War"),0,"TYRELL"),

        QuizQuestion("Tyrell hanesinin gücü nereden gelir?",
            listOf("Tarım","Madencilik","Ticaret","Ejderhalar"),0,"TYRELL"),

        // ☀️ MARTELL
        QuizQuestion("House Martell'in mottosu nedir?",
            listOf("Unbowed, Unbent, Unbroken","Fire and Blood","Ours Is the Fury","Growing Strong"),0,"MARTELL"),

        QuizQuestion("Martell hanesinin simgesi nedir?",
            listOf("Sun and Spear","Kraken","Rose","Dragon"),0,"MARTELL"),

        QuizQuestion("Martelllar hangi bölgeyi yönetir?",
            listOf("Dorne","The Reach","Iron Islands","The Vale"),0,"MARTELL"),

        QuizQuestion("Martell hanesinin ana kalesi neresidir?",
            listOf("Sunspear","Highgarden","Pyke","Storm's End"),0,"MARTELL"),

        QuizQuestion("Oberyn Martell'in lakabı nedir?",
            listOf("Red Viper","Sand Snake","Sun Prince","Viper King"),0,"MARTELL"),

        QuizQuestion("Dorne'un yönetim sistemi nasıldır?",
            listOf("Eşit miras","Sadece erkek","Sadece kadın","Kral seçimi"),0,"MARTELL"),

        QuizQuestion("Martelllar hangi dine inanır?",
            listOf("Seven","Old Gods","Drowned God","Lord of Light"),0,"MARTELL"),

        QuizQuestion("Elia Martell kimle evliydi?",
            listOf("Rhaegar Targaryen","Aerys","Viserys","Daemon"),0,"MARTELL"),

        QuizQuestion("Martelllar hangi savaşa direnmiştir?",
            listOf("Targaryen istilası","Robert's Rebellion","War of Five Kings","Blackfyre"),0,"MARTELL"),

        QuizQuestion("Martell hanesi hangi özellikleriyle bilinir?",
            listOf("Bağımsızlık","Altın","Ejderha","Donanma"),0,"MARTELL"),

        // 🐻 MORMONT
        QuizQuestion("House Mormont'un mottosu nedir?",
            listOf("Here We Stand","Winter Is Coming","Fire and Blood","Unbowed"),0,"MORMONT"),

        QuizQuestion("House Mormont hangi bölgede yer alır?",
            listOf("The North","The Vale","Dorne","The Reach"),0,"MORMONT"),

        QuizQuestion("Bear Island kime aittir?",
            listOf("House Mormont","House Stark","House Arryn","House Greyjoy"),0,"MORMONT"),

        QuizQuestion("Jeor Mormont hangi görevi yapmıştır?",
            listOf("Night's Watch Lord Commander","Hand of the King","Warden of North","Kingsguard"),0,"MORMONT"),

        QuizQuestion("Jorah Mormont neden sürgün edildi?",
            listOf("Köle satışı","İsyan","Kralı öldürme","İhanet"),0,"MORMONT"),

        QuizQuestion("House Mormont'un simgesi nedir?",
            listOf("Bear","Wolf","Eagle","Lion"),0,"MORMONT"),

        QuizQuestion("House Mormont kime sadıktır?",
            listOf("House Stark","House Targaryen","House Arryn","House Lannister"),0,"MORMONT"),

        QuizQuestion("Jorah Mormont kimin hizmetindeydi?",
            listOf("Daenerys Targaryen","Cersei","Sansa","Melisandre"),0,"MORMONT"),

        QuizQuestion("House Mormont'un yöneticileri genelde nasıldır?",
            listOf("Kadın-erkek eşit","Sadece erkek","Sadece kadın","Seçimli"),0,"MORMONT"),

        QuizQuestion("House Mormont hangi adada yaşar?",
            listOf("Bear Island","Dragonstone","Pyke","Skagos"),0,"MORMONT"),

        // 🦅 ARRYN
        QuizQuestion("House Arryn'in mottosu nedir?",
            listOf("As High as Honor","Winter Is Coming","Growing Strong","Hear Me Roar"),0,"ARRYN"),

        QuizQuestion("House Arryn hangi bölgeyi yönetir?",
            listOf("The Vale","The North","The Reach","Dorne"),0,"ARRYN"),

        QuizQuestion("House Arryn'in ana kalesi neresidir?",
            listOf("The Eyrie","Runestone","Highgarden","Winterfell"),0,"ARRYN"),

        QuizQuestion("House Arryn'in simgesi nedir?",
            listOf("Falcon","Wolf","Lion","Dragon"),0,"ARRYN"),

        QuizQuestion("Jon Arryn hangi görevle tanınır?",
            listOf("Hand of the King","Kingsguard","Lord Commander","High Septon"),0,"ARRYN"),

        QuizQuestion("Jon Arryn'in ölümü neyi başlattı?",
            listOf("Siyasi krizi","Ejderha savaşını","İsyanı","Barış dönemini"),0,"ARRYN"),

        QuizQuestion("Lysa Arryn kiminle evliydi?",
            listOf("Jon Arryn","Ned Stark","Robert Baratheon","Tywin Lannister"),0,"ARRYN"),

        QuizQuestion("The Vale doğal olarak nasıl korunur?",
            listOf("Dağlar","Donanma","Ejderhalar","Çöller"),0,"ARRYN"),

        QuizQuestion("House Arryn hangi haneye akrabadır?",
            listOf("Tully","Martell","Tyrell","Greyjoy"),0,"ARRYN"),

        QuizQuestion("House Arryn'in siyasi duruşu genelde nasıldır?",
            listOf("Temkinli","Saldırgan","İstilacı","Bağımsız"),0,"ARRYN"),


        )
}

