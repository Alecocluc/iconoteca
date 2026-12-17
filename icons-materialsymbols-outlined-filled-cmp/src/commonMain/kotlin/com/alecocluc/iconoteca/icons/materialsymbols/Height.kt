package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Height: ImageVector
    get() {
        if (_Height != null) {
            return _Height!!
        }
        _Height = ImageVector.Builder(
            name = "Height",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                lineTo(320f, 680f)
                lineTo(362f, 638f)
                lineTo(450f, 725f)
                lineTo(450f, 235f)
                lineTo(362f, 322f)
                lineTo(320f, 280f)
                lineTo(480f, 120f)
                lineTo(640f, 280f)
                lineTo(597f, 323f)
                lineTo(510f, 235f)
                lineTo(510f, 725f)
                lineTo(598f, 638f)
                lineTo(640f, 680f)
                lineTo(480f, 840f)
                close()
            }
        }.build()
        return _Height!!
    }

@Suppress("ObjectPropertyName")
private var _Height: ImageVector? = null
