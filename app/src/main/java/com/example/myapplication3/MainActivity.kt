package com.example.myapplication3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import android.content.Intent
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var db: CharacterDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = CharacterDatabase.getDatabase(this)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        lifecycleScope.launch {

            // ---------------------- //
            //  1) TÜM KARAKTER LİSTESİ
            // ---------------------- //
            val characters = listOf(

                CharacterEntity(
                    name = "Joffrey Baratheon",
                    description = "Zalim ve dengesiz çocuk kral",
                    detail = """
                        Joffrey Baratheon, Westeros tarihinin en acımasız hükümdarlarından biridir.
                        Gerçek babası Jaime Lannister olmasına rağmen Robert Baratheon’un oğlu olarak tanıtılmıştır.
                        Sansa Stark’a işkenceleri, Ned Stark’ın idamını emretmesi ve kontrolsüz öfkesiyle tanınır.
                    """.trimIndent(),
                    house = "House Baratheon / Lannister",
                    titles = "Yedi Krallığın Kralı",
                    born = "286 AC",
                    death = "300 AC, Purple Wedding",
                    quotes = "“I am the king!”",
                    image = R.drawable.jofrey
                ),

                CharacterEntity(
                    name = "Aegon II Targaryen",
                    description = "Ejderhaların Dansı'nın yeşil kralı",
                    detail = """
                        Aegon II, annesi Alicent Hightower tarafından desteklenerek tahta geçirildi.
                        Rhaenyra'nın hakkını gasp etmesi Ejderhaların Dansı iç savaşını başlattı.
                        Hırslı ve güvenilmez bir hükümdardır.
                    """.trimIndent(),
                    house = "House Targaryen",
                    titles = "Aegon II, Yedi Krallığın Kralı",
                    born = "120 AC",
                    death = "131 AC (Zehirlenme)",
                    quotes = "“The throne is mine by right.”",
                    image = R.drawable.aegon
                ),

                CharacterEntity(
                    name = "Robert Baratheon",
                    description = "Targaryen hanedanını deviren savaşçı kral",
                    detail = """
                        Robert Baratheon gençliğinde efsane bir savaşçıydı.
                        Lyanna Stark’a duyduğu aşk Targaryen hanedanının devrilmesine sebep oldu.
                        Tahta geçince içkiye ve avlanmaya düşkün bir hükümdara dönüştü.
                    """.trimIndent(),
                    house = "House Baratheon",
                    titles = "Robert I, Yedi Krallığın Kralı",
                    born = "262 AC, Storm's End",
                    death = "298 AC, Domuz avı",
                    quotes = "“I will sit the Iron Throne or die trying.”",
                    image = R.drawable.robert_baratheon
                ),

                CharacterEntity(
                    name = "Rhaenyra & Daemon Targaryen",
                    description = "Ejderhaların Dansı'nın liderleri",
                    detail = """
                        Rhaenyra Targaryen Westeros’un ilk kadın hükümdarı olmaya yakındı.
                        Daemon Targaryen ise asi, zeki ve ölümcül bir savaşçıydı.
                        Birlikte siyahların liderliğini üstlendiler.
                    """.trimIndent(),
                    house = "House Targaryen",
                    titles = "Prenses & Prens",
                    born = "Rhaenyra: 97 AC — Daemon: 81 AC",
                    death = "130 AC",
                    quotes = "“Fire and blood.”",
                    image = R.drawable.rhenerya_and_daemon
                ),

                CharacterEntity(
                    name = "Arya Stark",
                    description = "Yüzsüzlerin öğrencisi, cesur savaşçı",
                    detail = """
                        Arya Stark Braavos’ta Yüzsüzler tarafından eğitilmiş bir suikastçıdır.
                        Kendi adaletini sağlayan özgür ve ölümcül bir savaşçıdır.
                    """.trimIndent(),
                    house = "House Stark",
                    titles = "No One / Arya Stark",
                    born = "289 AC",
                    death = "—",
                    quotes = "“Not today.”",
                    image = R.drawable.arya_stark
                ),

                CharacterEntity(
                    name = "Robb Stark",
                    description = "Kuzeyin genç kurdu",
                    detail = """
                        Robb Stark, babasının ölümünden sonra Kuzey Kralı ilan edildi.
                        Savaşlarda büyük zaferler kazandı fakat Kızıl Düğün’de ihanete uğradı.
                    """.trimIndent(),
                    house = "House Stark",
                    titles = "Kuzeyin Kralı",
                    born = "283 AC",
                    death = "299 AC (Kızıl Düğün)",
                    quotes = "“I will avenge my father.”",
                    image = R.drawable.robb
                ),

                CharacterEntity(
                    name = "Jon Snow",
                    description = "Gerçek Targaryen varisi",
                    detail = """
                        Jon Snow uzun süre piç olduğunu sandı fakat gerçek kimliği Aegon Targaryen'dir.
                        Beyaz Yürüyenlere karşı savaşmış ve Westeros'un kaderini değiştirmiştir.
                    """.trimIndent(),
                    house = "House Stark / Targaryen",
                    titles = "Aegon Targaryen VI",
                    born = "281 AC",
                    death = "—",
                    quotes = "“My watch has ended.”",
                    image = R.drawable.jon_snow
                ),

                CharacterEntity(
                    name = "Rhaegar Targaryen",
                    description = "Trajik prens",
                    detail = """
                        Rhaegar Targaryen zeki, kibar ve kaderi trajik bir prensti.
                        Lyanna Stark ile olan ilişkisi Westeros'u savaşa sürükledi.
                    """.trimIndent(),
                    house = "House Targaryen",
                    titles = "Ejderha Prensi",
                    born = "259 AC",
                    death = "283 AC (Trident Savaşı)",
                    quotes = "“He is the prince that was promised.”",
                    image = R.drawable.rhaegar
                ),

                CharacterEntity(
                    name = "Daenerys Targaryen",
                    description = "Ejderhaların Annesi",
                    detail = """
                        Daenerys Stormborn, köleleri özgürleştiren ve ejderhalarıyla dünyayı sarsan güçlü bir liderdir.
                        Ancak gücü ile merhameti arasında gidip gelmiştir.
                    """.trimIndent(),
                    house = "House Targaryen",
                    titles = "Ejderhaların Annesi",
                    born = "284 AC",
                    death = "305 AC",
                    quotes = "“I will take what is mine with fire and blood.”",
                    image = R.drawable.daenerys
                ),

                CharacterEntity(
                    name = "Lyanna Stark",
                    description = "İsyanı başlatan kadın",
                    detail = """
                        Lyanna Stark özgür ruhlu, cesur bir kuzeylidir.
                        Rhaegar ile olan ilişkisi Robert’ın İsyanı’nın fitilini ateşlemiştir.
                    """.trimIndent(),
                    house = "House Stark",
                    titles = "Winterfell’in Kurdu",
                    born = "266 AC",
                    death = "283 AC",
                    quotes = "“Promise me, Ned.”",
                    image = R.drawable.lyanna
                ),

                CharacterEntity(
                    name = "Tyrion Lannister",
                    description = "Zeki ve stratejik danışman",
                    detail = """
                        Tyrion, zekasıyla kralları yönlendiren bir stratejisttir.
                        Fiziksel gücünden çok aklını kullanarak hayatta kalmıştır.
                    """.trimIndent(),
                    house = "House Lannister",
                    titles = "Kral Eli",
                    born = "273 AC",
                    death = "—",
                    quotes = "“I drink and I know things.”",
                    image = R.drawable.tyrion_lannister
                ),

                CharacterEntity(
                    name = "Sansa Stark",
                    description = "Kuzeyin Kraliçesi",
                    detail = """
                        Sansa Stark masum bir kız olarak başladı ancak yaşadığı ihanetler onu güçlü bir lidere dönüştürdü.
                        Kuzey'in bağımsızlığını ilan eden kraliçedir.
                    """.trimIndent(),
                    house = "House Stark",
                    titles = "Kuzey Kraliçesi",
                    born = "286 AC",
                    death = "—",
                    quotes = "“The lone wolf dies, but the pack survives.”",
                    image = R.drawable.sansa_stark
                )
            )




            var list = db.characterDao().getAllCharacters()



            if (list.isEmpty()) {
                db.characterDao().insertAll(characters)
                list = db.characterDao().getAllCharacters()
            }


            recyclerView.adapter = CharacterAdapter(list) { item ->
                val intent = Intent(this@MainActivity, MainActivity2::class.java)

                intent.putExtra("name", item.name)
                intent.putExtra("description", item.description)
                intent.putExtra("detail", item.detail)
                intent.putExtra("house", item.house)
                intent.putExtra("titles", item.titles)
                intent.putExtra("born", item.born)
                intent.putExtra("death", item.death)
                intent.putExtra("quotes", item.quotes)
                intent.putExtra("image", item.image)

                startActivity(intent)
            }

        }
        }
    }

