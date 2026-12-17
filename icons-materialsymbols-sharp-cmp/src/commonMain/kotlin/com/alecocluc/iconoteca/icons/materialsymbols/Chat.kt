package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Chat: ImageVector
    get() {
        if (_Chat != null) {
            return _Chat!!
        }
        _Chat = ImageVector.Builder(
            name = "Chat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                close()
                moveTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
                moveTo(240f, 561f)
                lineTo(553f, 561f)
                lineTo(553f, 501f)
                lineTo(240f, 501f)
                lineTo(240f, 561f)
                close()
                moveTo(240f, 431f)
                lineTo(720f, 431f)
                lineTo(720f, 371f)
                lineTo(240f, 371f)
                lineTo(240f, 431f)
                close()
                moveTo(240f, 301f)
                lineTo(720f, 301f)
                lineTo(720f, 241f)
                lineTo(240f, 241f)
                lineTo(240f, 301f)
                close()
            }
        }.build()
        return _Chat!!
    }

@Suppress("ObjectPropertyName")
private var _Chat: ImageVector? = null
