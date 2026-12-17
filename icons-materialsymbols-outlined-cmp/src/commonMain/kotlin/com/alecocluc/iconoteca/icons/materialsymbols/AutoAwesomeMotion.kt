package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AutoAwesomeMotion: ImageVector
    get() {
        if (_AutoAwesomeMotion != null) {
            return _AutoAwesomeMotion!!
        }
        _AutoAwesomeMotion = ImageVector.Builder(
            name = "AutoAwesomeMotion",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 880f)
                quadTo(356f, 880f, 338f, 862f)
                quadTo(320f, 844f, 320f, 820f)
                lineTo(320f, 380f)
                quadTo(320f, 356f, 338f, 338f)
                quadTo(356f, 320f, 380f, 320f)
                lineTo(820f, 320f)
                quadTo(844f, 320f, 862f, 338f)
                quadTo(880f, 356f, 880f, 380f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(380f, 880f)
                close()
                moveTo(380f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 380f)
                lineTo(380f, 380f)
                lineTo(380f, 820f)
                close()
                moveTo(200f, 774f)
                lineTo(200f, 260f)
                quadTo(200f, 236f, 218f, 218f)
                quadTo(236f, 200f, 260f, 200f)
                lineTo(774f, 200f)
                lineTo(774f, 260f)
                lineTo(260f, 260f)
                lineTo(260f, 774f)
                lineTo(200f, 774f)
                close()
                moveTo(80f, 654f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(654f, 80f)
                lineTo(654f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 654f)
                lineTo(80f, 654f)
                close()
                moveTo(380f, 820f)
                lineTo(380f, 380f)
                lineTo(380f, 820f)
                close()
            }
        }.build()
        return _AutoAwesomeMotion!!
    }

@Suppress("ObjectPropertyName")
private var _AutoAwesomeMotion: ImageVector? = null
