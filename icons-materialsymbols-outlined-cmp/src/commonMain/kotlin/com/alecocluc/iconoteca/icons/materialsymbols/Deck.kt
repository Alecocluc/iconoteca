package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Deck: ImageVector
    get() {
        if (_Deck != null) {
            return _Deck!!
        }
        _Deck = ImageVector.Builder(
            name = "Deck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 880f)
                lineTo(450f, 360f)
                lineTo(80f, 360f)
                lineTo(480f, 80f)
                lineTo(880f, 360f)
                lineTo(510f, 360f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
                moveTo(480f, 300f)
                lineTo(690f, 300f)
                lineTo(270f, 300f)
                lineTo(480f, 300f)
                close()
                moveTo(120f, 880f)
                lineTo(120f, 669f)
                lineTo(88f, 494f)
                lineTo(146f, 484f)
                lineTo(178f, 650f)
                lineTo(340f, 650f)
                lineTo(340f, 880f)
                lineTo(280f, 880f)
                lineTo(280f, 710f)
                lineTo(180f, 710f)
                lineTo(180f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(620f, 880f)
                lineTo(620f, 650f)
                lineTo(782f, 650f)
                lineTo(814f, 484f)
                lineTo(872f, 494f)
                lineTo(840f, 669f)
                lineTo(840f, 880f)
                lineTo(780f, 880f)
                lineTo(780f, 710f)
                lineTo(680f, 710f)
                lineTo(680f, 880f)
                lineTo(620f, 880f)
                close()
                moveTo(270f, 300f)
                lineTo(690f, 300f)
                lineTo(480f, 153f)
                lineTo(270f, 300f)
                close()
            }
        }.build()
        return _Deck!!
    }

@Suppress("ObjectPropertyName")
private var _Deck: ImageVector? = null
