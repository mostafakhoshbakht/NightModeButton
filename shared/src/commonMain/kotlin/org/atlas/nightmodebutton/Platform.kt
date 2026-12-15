package org.atlas.nightmodebutton

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
