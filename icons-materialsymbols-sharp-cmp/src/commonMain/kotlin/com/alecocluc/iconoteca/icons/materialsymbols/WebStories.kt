package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.WebStories: ImageVector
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
                lineTo(760f, 140f)
                lineTo(760f, 820f)
                lineTo(700f, 820f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(600f, 80f)
                lineTo(600f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(860f, 759f)
                lineTo(860f, 202f)
                lineTo(900f, 202f)
                lineTo(900f, 759f)
                lineTo(860f, 759f)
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
