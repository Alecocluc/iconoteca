package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WebStories: ImageVector
    get() {
        if (_WebStories != null) {
            return _WebStories!!
        }
        _WebStories = ImageVector.Builder(
            name = "WebStories",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(700f, 820f)
                lineTo(700f, 140f)
                quadTo(728f, 140f, 744f, 154.5f)
                quadTo(760f, 169f, 760f, 200f)
                lineTo(760f, 760f)
                quadTo(760f, 791f, 744f, 805.5f)
                quadTo(728f, 820f, 700f, 820f)
                close()
                moveTo(140f, 880f)
                quadTo(115.25f, 880f, 97.63f, 862.37f)
                quadTo(80f, 844.75f, 80f, 820f)
                lineTo(80f, 140f)
                quadTo(80f, 115.25f, 97.63f, 97.62f)
                quadTo(115.25f, 80f, 140f, 80f)
                lineTo(540f, 80f)
                quadTo(564.75f, 80f, 582.38f, 97.62f)
                quadTo(600f, 115.25f, 600f, 140f)
                lineTo(600f, 820f)
                quadTo(600f, 844.75f, 582.38f, 862.37f)
                quadTo(564.75f, 880f, 540f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(860f, 759f)
                lineTo(860f, 202f)
                quadTo(880f, 202f, 890f, 210.5f)
                quadTo(900f, 219f, 900f, 242f)
                lineTo(900f, 719f)
                quadTo(900f, 742f, 890f, 750.5f)
                quadTo(880f, 759f, 860f, 759f)
                close()
                moveTo(140f, 820f)
                lineTo(540f, 820f)
                lineTo(540f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 820f)
                close()
                moveTo(140f, 140f)
                lineTo(140f, 820f)
                lineTo(140f, 140f)
                close()
            }
        }.build()
        return _WebStories!!
    }

@Suppress("ObjectPropertyName")
private var _WebStories: ImageVector? = null
