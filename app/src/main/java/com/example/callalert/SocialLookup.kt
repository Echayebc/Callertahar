package com.example.callalert

import android.content.Context
import android.content.Intent
import android.net.Uri
import java.net.URLEncoder

data class SocialAction(
    val platform: String,
    val uri: Uri
)

object SocialLookup {

    fun buildActions(query: String): List<SocialAction> {
        val cleaned = query.trim()
        if (cleaned.isEmpty()) return emptyList()

        val digitsOnly = cleaned.filter { it.isDigit() }
        val encodedQuery = URLEncoder.encode(cleaned, "UTF-8")

        val actions = mutableListOf<SocialAction>()

        if (digitsOnly.length >= 6) {
            actions.add(
                SocialAction(
                    platform = "WhatsApp",
                    uri = Uri.parse("https://wa.me/$digitsOnly")
                )
            )
            actions.add(
                SocialAction(
                    platform = "Telegram",
                    uri = Uri.parse("https://t.me/+$digitsOnly")
                )
            )
        }

        actions.add(
            SocialAction(
                platform = "Facebook",
                uri = Uri.parse("https://www.facebook.com/search/top/?q=$encodedQuery")
            )
        )

        actions.add(
            SocialAction(
                platform = "TikTok",
                uri = Uri.parse("https://www.tiktok.com/search?q=$encodedQuery")
            )
        )

        return actions
    }

    fun openUri(context: Context, uri: Uri) {
        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }
}
