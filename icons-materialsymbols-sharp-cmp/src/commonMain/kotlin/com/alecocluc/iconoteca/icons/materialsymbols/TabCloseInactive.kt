package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TabCloseInactive: ImageVector
    get() {
        if (_TabCloseInactive != null) {
            return _TabCloseInactive!!
        }
        _TabCloseInactive = ImageVector.Builder(
            name = "TabCloseInactive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(560f, 880f)
                lineTo(560f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(560f, 880f)
                close()
                moveTo(320f, 880f)
                lineTo(320f, 820f)
                lineTo(500f, 820f)
                lineTo(500f, 880f)
                lineTo(320f, 880f)
                close()
                moveTo(140f, 400f)
                lineTo(80f, 400f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 400f)
                close()
                moveTo(140f, 640f)
                lineTo(80f, 640f)
                lineTo(80f, 460f)
                lineTo(140f, 460f)
                lineTo(140f, 640f)
                close()
                moveTo(260f, 880f)
                lineTo(80f, 880f)
                lineTo(80f, 700f)
                lineTo(140f, 700f)
                lineTo(140f, 820f)
                lineTo(260f, 820f)
                lineTo(260f, 880f)
                close()
                moveTo(456f, 546f)
                lineTo(540f, 462f)
                lineTo(624f, 546f)
                lineTo(666f, 504f)
                lineTo(582f, 420f)
                lineTo(666f, 336f)
                lineTo(624f, 294f)
                lineTo(540f, 378f)
                lineTo(456f, 294f)
                lineTo(414f, 336f)
                lineTo(498f, 420f)
                lineTo(414f, 504f)
                lineTo(456f, 546f)
                close()
                moveTo(200f, 760f)
                lineTo(200f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 700f)
                close()
                moveTo(260f, 700f)
                lineTo(260f, 140f)
                lineTo(260f, 700f)
                close()
            }
        }.build()
        return _TabCloseInactive!!
    }

@Suppress("ObjectPropertyName")
private var _TabCloseInactive: ImageVector? = null
