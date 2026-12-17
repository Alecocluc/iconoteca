package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AutoAwesomeMotion: ImageVector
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
                moveTo(200f, 744f)
                lineTo(200f, 260f)
                quadTo(200f, 236f, 218f, 218f)
                quadTo(236f, 200f, 260f, 200f)
                lineTo(744f, 200f)
                quadTo(756.75f, 200f, 765.38f, 208.68f)
                quadTo(774f, 217.35f, 774f, 230.18f)
                quadTo(774f, 243f, 765.38f, 251.5f)
                quadTo(756.75f, 260f, 744f, 260f)
                lineTo(260f, 260f)
                lineTo(260f, 744f)
                quadTo(260f, 756.75f, 251.32f, 765.37f)
                quadTo(242.65f, 774f, 229.82f, 774f)
                quadTo(217f, 774f, 208.5f, 765.37f)
                quadTo(200f, 756.75f, 200f, 744f)
                close()
                moveTo(80f, 624f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(624f, 80f)
                quadTo(636.75f, 80f, 645.38f, 88.68f)
                quadTo(654f, 97.35f, 654f, 110.18f)
                quadTo(654f, 123f, 645.38f, 131.5f)
                quadTo(636.75f, 140f, 624f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 624f)
                quadTo(140f, 636.75f, 131.32f, 645.37f)
                quadTo(122.65f, 654f, 109.82f, 654f)
                quadTo(97f, 654f, 88.5f, 645.37f)
                quadTo(80f, 636.75f, 80f, 624f)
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
