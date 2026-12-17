package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TransitionChop: ImageVector
    get() {
        if (_TransitionChop != null) {
            return _TransitionChop!!
        }
        _TransitionChop = ImageVector.Builder(
            name = "TransitionChop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 684f)
                lineTo(635f, 555f)
                lineTo(549f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 684f)
                close()
                moveTo(163f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(611f, 220f)
                lineTo(709f, 599f)
                lineTo(163f, 740f)
                close()
                moveTo(140f, 220f)
                close()
            }
        }.build()
        return _TransitionChop!!
    }

@Suppress("ObjectPropertyName")
private var _TransitionChop: ImageVector? = null
