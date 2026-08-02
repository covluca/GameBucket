package org.covluca.gamebucket.domain.services

import kotlinx.browser.window

class JsSharingService : SharingService {
    override fun shareText(text: String) {
        val nav = window.navigator.asDynamic()
        if (nav.share != null) {
            nav.share(object {
                val text = text
            })
        } else {
            window.alert("Sharing: $text")
        }
    }
}
