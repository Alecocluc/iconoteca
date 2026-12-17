package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ChatError: ImageVector
    get() {
        if (_ChatError != null) {
            return _ChatError!!
        }
        _ChatError = ImageVector.Builder(
            name = "ChatError",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(376f, 546f)
                lineTo(480f, 442f)
                lineTo(584f, 546f)
                lineTo(626f, 504f)
                lineTo(522f, 400f)
                lineTo(626f, 296f)
                lineTo(584f, 254f)
                lineTo(480f, 358f)
                lineTo(376f, 254f)
                lineTo(334f, 296f)
                lineTo(438f, 400f)
                lineTo(334f, 504f)
                lineTo(376f, 546f)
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
        return _ChatError!!
    }

@Suppress("ObjectPropertyName")
private var _ChatError: ImageVector? = null
