package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.VideoChat: ImageVector
    get() {
        if (_VideoChat != null) {
            return _VideoChat!!
        }
        _VideoChat = ImageVector.Builder(
            name = "VideoChat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 551f)
                lineTo(593f, 551f)
                lineTo(593f, 424f)
                lineTo(680f, 511f)
                lineTo(680f, 284f)
                lineTo(593f, 371f)
                lineTo(593f, 244f)
                lineTo(280f, 244f)
                lineTo(280f, 551f)
                close()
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
            }
        }.build()
        return _VideoChat!!
    }

@Suppress("ObjectPropertyName")
private var _VideoChat: ImageVector? = null
