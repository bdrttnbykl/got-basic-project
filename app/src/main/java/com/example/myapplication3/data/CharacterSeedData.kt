package com.example.myapplication3.data

import com.example.myapplication3.CharacterEntity

object CharacterSeedData {

    val characters = listOf(

        // 🟦 HOUSE ARRYN
        CharacterEntity(
            name = "Robert Arryn",
            description = "Vadi Lordu",
            detail = "Jon Arryn'in oğlu, zayıf bünyeli ve hastalıklı bir çocuk lorddur.",
            house = "House Arryn",
            titles = "Kartal Yuvası Lordu",
            born = "294 AC",
            death = "—",
            quotes = "Kötü adamı uçurun!",
            image = "robertarryn"
        ),

        CharacterEntity(
            name = "Jon Arryn",
            description = "Vadi Lordu",
            detail = "Robert Baratheon'un Kral Eli, Stark çocuklarının hamisidir.",
            house = "House Arryn",
            titles = "Kral Eli",
            born = "250 AC",
            death = "298 AC",
            quotes = "Tohum güçlüdür.",
            image = "johnarryn"
        ),

        // 🟥 HOUSE STARK
        CharacterEntity(
            name = "Ned Stark",
            description = "Kışyarı Lordu",
            detail = "Stark Hanesi'nin onurlu lideri.",
            house = "House Stark",
            titles = "Kışyarı Lordu, Kral Eli",
            born = "263 AC",
            death = "298 AC",
            quotes = "Kış geliyor.",
            image = "nedstark"
        ),

        CharacterEntity(
            name = "Arya Stark",
            description = "Hiç Kimse",
            detail = "Yüzsüzler yolunda yürüyen özgür ruh.",
            house = "House Stark",
            titles = "—",
            born = "289 AC",
            death = "—",
            quotes = "Bir kız kimse değildir.",
            image = "arya_stark"
        ),

        CharacterEntity(
            name = "Sansa Stark",
            description = "Kışyarı Leydisi",
            detail = "Zorluklarla güçlenen bir lider.",
            house = "House Stark",
            titles = "Kışyarı Leydisi",
            born = "286 AC",
            death = "—",
            quotes = "Kuzey hatırlar.",
            image = "sansa_stark"
        ),

        CharacterEntity(
            name = "Robb Stark",
            description = "Kuzey Kralı",
            detail = "Kızıl Düğün'de ihanete uğrayan genç kral.",
            house = "House Stark",
            titles = "Kuzey Kralı",
            born = "283 AC",
            death = "299 AC",
            quotes = "Kuzey bağımsız olacak.",
            image = "robb"
        ),

        CharacterEntity(
            name = "Lyanna Stark",
            description = "Dişi Kurt",
            detail = "Robert'ın İsyanı'nın fitilini ateşleyen kadın.",
            house = "House Stark",
            titles = "—",
            born = "266 AC",
            death = "283 AC",
            quotes = "Bana söz ver, Ned.",
            image = "lyanna"
        ),

        // 🟨 HOUSE LANNISTER
        CharacterEntity(
            name = "Tyrion Lannister",
            description = "Cüce",
            detail = "Zekâsı en büyük silahı olan Lannister.",
            house = "House Lannister",
            titles = "Kral Eli",
            born = "273 AC",
            death = "—",
            quotes = "Zihnim benim silahım.",
            image = "tyrion_lannister"
        ),

        CharacterEntity(
            name = "Cersei Lannister",
            description = "Kraliçe",
            detail = "Güç için her şeyi yapan anne.",
            house = "House Lannister",
            titles = "Yedi Krallık Kraliçesi",
            born = "266 AC",
            death = "305 AC",
            quotes = "Güç, güçtür.",
            image = "cersei"
        ),

        CharacterEntity(
            name = "Jaime Lannister",
            description = "Kral Katili",
            detail = "Onur ve suç arasında sıkışmış şövalye.",
            house = "House Lannister",
            titles = "Kraliyet Muhafızı",
            born = "266 AC",
            death = "305 AC",
            quotes = "Söylediğimden fazlasıyım.",
            image = "jamie"
        ),

        CharacterEntity(
            name = "Tywin Lannister",
            description = "Casterly Kayası Lordu",
            detail = "Lannister gücünün mimarı.",
            house = "House Lannister",
            titles = "Kral Eli",
            born = "242 AC",
            death = "300 AC",
            quotes = "Aslan koyunların fikrini umursamaz.",
            image = "tywin"
        ),

        // 🟩 HOUSE BARATHEON
        CharacterEntity(
            name = "Robert Baratheon",
            description ="Yedi Krallık Kralı",
            detail = "İsyanla tahta çıkan savaşçı kral.",
            house = "House Baratheon",
            titles = "Yedi Krallık Kralı",
            born = "262 AC",
            death = "298 AC",
            quotes = "Savaş istiyorum!",
            image = "robert_baratheon"
        ),

        CharacterEntity(
            name = "Stannis Baratheon",
            description = "Hak Sahibi Kral",
            detail = "Tahtın yasal varisi olduğunu savunur.",
            house = "House Baratheon",
            titles = "Taht Varisi",
            born = "264 AC",
            death = "305 AC",
            quotes = "Taht benim hakkım.",
            image = "stannis"
        ),

        CharacterEntity(
            name = "Renly Baratheon",
            description = "Taht İddiacısı",
            detail = "Karizmasıyla ordu toplayan prens.",
            house = "House Baratheon",
            titles = "—",
            born = "277 AC",
            death = "299 AC",
            quotes = "Halk beni istiyor.",
            image = "renly"
        ),

        // 🟫 HOUSE TARGARYEN
        CharacterEntity(
            name = "Daenerys Targaryen",
            description = "Ejderhaların Annesi",
            detail = "Ejderhaları dünyaya geri getirdi.",
            house = "House Targaryen",
            titles = "Kraliçe",
            born = "284 AC",
            death = "305 AC",
            quotes = "Ben ejderhayım.",
            image = "daenerys"
        ),

        CharacterEntity(
            name = "Jon Snow",
            description = "Beyaz Kurt",
            detail = "Rhaegar ile Lyanna'nın oğlu.",
            house = "House Targaryen",
            titles = "Gece Nöbetçileri Lord Kumandanı",
            born = "283 AC",
            death = "—",
            quotes = "Hiçbir şey bilmiyorsun.",
            image = "jon_snow"
        ),


                CharacterEntity(
            name = "Aegon II Targaryen",
            description = "Ejderha Kral",
            detail = "Kral Viserys I Targaryen ile Alicent Hightower'ın oğludur. Babasının ölümünden sonra üvey kız kardeşi Rhaenyra Targaryen'e karşı Demir Taht'a oturmuştur. Ejderhası Sunfyre ile tanınır. Ejderhaların Dansı olarak bilinen iç savaşın merkezindeki figürdür.",
            house = "House Targaryen",
            titles = "Yedi Krallık Kralı",
            born = "107 AC",
            death = "131 AC",
            quotes = "Taht benim hakkım.",
            image = "aegon"
        ),

        CharacterEntity(
            name = "Arthur Dayne",
            description = "Şafak Kılıcı",
            detail = "Kral Muhafızları'nın en büyük şövalyelerinden biridir. Efsanevi Dawn adlı kılıcı kullanmasıyla tanınır. Savaş yeteneği ve onuruyla düşmanlarının bile saygısını kazanmıştır. Dövüş Kulesi'nde Ned Stark tarafından öldürülmüştür.",
            house = "House Targaryen",
            titles = "Kral Muhafızı, Şafak Kılıcı",
            born = "260 AC civarı",
            death = "283 AC",
            quotes = "Ve şimdi başlıyor.",
            image = "arthurdayne"
        ),

        CharacterEntity(
            name = "Rhaegar Targaryen",
            description = "Son Ejderha",
            detail = "Deli Kral Aerys II Targaryen'in oğludur. Sessiz, melankolik ve kehanetlere inanan bir prensti. Lyanna Stark ile olan ilişkisi Robert'ın İsyanı'nı başlatan olayların merkezinde yer almıştır.",
            house = "House Targaryen",
            titles = "Demir Taht Veliahtı",
            born = "259 AC",
            death = "283 AC",
            quotes = "Geleceğin şarkısı ateşten olacak.",
            image = "rhaegar"
        ),

                // 🟪 HOUSE GREYJOY
        CharacterEntity(
            name = "Theon Greyjoy",
            description = "Demir Adalar Prensi",
            detail = "Balon Greyjoy'un oğludur. Greyjoy İsyanı'ndan sonra Starklar tarafından rehin olarak büyütülmüş, Starklar ile Greyjoylar arasında kimlik bunalımı yaşamıştır. Yaptığı ihanetlerin bedelini ağır ödemiş, sonunda kefaret yolunu seçmiştir.",
            house = "House Greyjoy",
            titles = "Demir Adalar Prensi",
            born = "278 AC",
            death = "305 AC",
            quotes = "Benim adım Theon.",
            image = "theon"
        ),

                CharacterEntity(
            name = "Balon Greyjoy",
            description = "Demir Adalar Kralı",
            detail = "Greyjoy Hanesi'nin başıdır. Demir Adalar'ın eski geleneklerine körü körüne bağlı, inatçı ve isyankâr bir liderdir. Robert Baratheon'a karşı isyan etmiş, daha sonra Kuzey'e karşı kendini kral ilan etmiştir.",
            house = "House Greyjoy",
            titles = "Pyke Lordu, Demir Adalar Kralı",
            born = "245 AC civarı",
            death = "299 AC",
            quotes = "Biz ekmeyiz.",
            image = "balon"
        ),

                CharacterEntity(
            name = "Euron Greyjoy",
            description = "Karga Gözü",
            detail = "Balon Greyjoy'un kardeşidir. Acımasız, dengesiz ve güç delisi bir korsandır. Demir Adalar tahtını ele geçirmiş, ejderhaları ve tanrıları bile alt edebileceğine inanmıştır.",
            house = "House Greyjoy",
            titles = "Demir Adalar Kralı",
            born = "255 AC civarı",
            death = "305 AC",
            quotes = "Ben tanrıyım.",
            image = "euron"
        ),

                // ⬛ HOUSE MORMONT
        CharacterEntity(
            name = "Jeor Mormont",
            description = "Gece Nöbeti Lord Kumandanı",
            detail = "House Mormont mensubu onurlu bir savaşçıdır. Gece Nöbeti'nin 997. Lord Kumandanı olarak Duvar'da düzeni ve disiplini sağlamış, Kuzey'in güvenliği için hayatını adamıştır. Oğlu Jorah'ı sürgün ettikten sonra bile onur anlayışından taviz vermemiştir.",
            house = "House Mormont",
            titles = "Gece Nöbeti Lord Kumandanı",
            born = "Yaklaşık 230 AC",
            death = "299 AC",
            quotes = "Gece Nöbeti'nde onur, hayatta kalmaktan önce gelir.",
            image = "jeor"
        ),

        CharacterEntity(
            name = "Jorah Mormont",
            description = "Sürgün Şövalye",
            detail = "House Mormont mensubu deneyimli bir savaşçıdır. Köle ticareti yaptığı için sürgün edilmiş, Westeros'tan ayrıldıktan sonra Daenerys Targaryen'in hizmetine girmiştir. Sadakati, pişmanlığı ve onur arayışıyla tanınır.",
            house = "House Mormont",
            titles = "Sürgün Şövalye",
            born = "Yaklaşık 255 AC",
            death = "305 AC",
            quotes = "Ben kılıcım ve hayatım ile kraliçeme hizmet ederim.",
            image = "jorah"
        ),
        CharacterEntity(
            name = "Lyanna Mormont",
            description = "Ayı Adası Leydisi",
            detail = "Mormont Hanesi'nin genç ama kararlı lideridir. Yaşına rağmen Kuzey lordlarına meydan okuyacak cesarete sahip olmuş, Starklara olan sadakatini sözleri ve eylemleriyle kanıtlamıştır.",
            house = "House Mormont",
            titles = "Ayı Adası Leydisi",
            born = "292 AC",
            death = "305 AC",
            quotes = "Ayı Adası, Starkların yanındadır.",
            image = "lyanna1"
        ),

                // 🟧 HOUSE MARTELL
        CharacterEntity(
            name = "Oberyn Martell",
            description = "Kızıl Engerek",
            detail = "Dorne'un intikamcı prensi. Kız kardeşi Elia'nın ölümünün intikamını almak için Kralın Şehri'ne gelmiştir.",
            house = "House Martell",
            titles = "Dorne Prensi",
            born = "257 AC",
            death = "300 AC",
            quotes = "Adımı söyle.",
            image = "oberyn"
        ),

        CharacterEntity(
            name = "Elia Martell",
            description = "Dorne Prensesi",
            detail = "Dorne Prensi Lewyn Martell'in yeğenidir. Rhaegar Targaryen ile evlenmiş, Aegon ve Rhaenys Targaryen'in annesi olmuştur. Kralın Şehri'nin yağmalanması sırasında çocuklarıyla birlikte vahşice öldürülmüştür.",
            house = "House Martell",
            titles = "Dorne Prensesi",
            born = "257 AC",
            death = "283 AC",
            quotes = "—",
            image = "elia"
        )
    )
}

