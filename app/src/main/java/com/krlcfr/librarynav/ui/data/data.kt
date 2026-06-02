package com.krlcfr.librarynav.ui.data
import com.krlcfr.librarynav.R

data class BookItem(
    val title: String,
    val author: String,
    val category: String,
    val synopsis: String,
    val coverRes: Int
)

val bookCatalog = listOf(
    BookItem(
        title = "En todos mis universos",
        author = "Marianela dos Santos",
        category = "Poesía",
        synopsis = "Este poemario rinde homenaje a un amor que sobrevive a todos los universos y perdura en el recuerdo para siempre.",
        coverRes = R.drawable.universos
    ),
    BookItem(
        title = "La historia de Beren y Lúthien",
        author = "JRR Tolkien",
        category = "Fantasía",
        synopsis = "El relato de Beren y Lúthien era, o se convirtió, en un elemento esencial en la evolución de El Silmarillion...",
        coverRes = R.drawable.tolkien
    ),
    BookItem(
        title = "Sweetpea",
        author = "CJ Skuse",
        category = "Misterio",
        synopsis = "Miniserie de thriller psicológico y humor negro que sigue a Rhiannon Lewis, una mujer aparentemente invisible...",
        coverRes = R.drawable.sweetpea
    ),
    BookItem(
        title = "Indigno de ser humano",
        author = "Osamu Dazai",
        category = "Novela",
        synopsis = "Esta obra cumbre de la literatura japonesa disecciona la vida de un hombre incapaz de descifrar los códigos...",
        coverRes = R.drawable.indigno
    )
)