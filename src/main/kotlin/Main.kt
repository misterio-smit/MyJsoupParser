package org.example

import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.jsoup.nodes.Element
import org.jsoup.select.Elements

fun main() {
    val url = "https://mybook.ru/author/duglas-adams/avtostopom-po-galaktike-restoran-u-konca-vselennoj/citations/?page"
    try {
        val doc: Document = Jsoup.connect(url).get()
        println(doc.title())
        val quotes: Elements = doc.select("div.sc-2aegk7-2")

        for(headLine: Element in quotes) {
            val cleanText = headLine.text()

            println(cleanText)
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}
