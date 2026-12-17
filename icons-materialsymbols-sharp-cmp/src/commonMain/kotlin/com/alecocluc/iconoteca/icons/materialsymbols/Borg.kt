package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Borg: ImageVector
    get() {
        if (_Borg != null) {
            return _Borg!!
        }
        _Borg = ImageVector.Builder(
            name = "Borg",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 683f)
                lineTo(120f, 277f)
                lineTo(480f, 71f)
                lineTo(840f, 277f)
                lineTo(840f, 683f)
                lineTo(480f, 889f)
                lineTo(120f, 683f)
                close()
                moveTo(326f, 633f)
                lineTo(326f, 510f)
                lineTo(180f, 510f)
                lineTo(180f, 648f)
                lineTo(450f, 803f)
                lineTo(450f, 633f)
                lineTo(326f, 633f)
                close()
                moveTo(326f, 327f)
                lineTo(450f, 327f)
                lineTo(450f, 157f)
                lineTo(180f, 312f)
                lineTo(180f, 450f)
                lineTo(326f, 450f)
                lineTo(326f, 327f)
                close()
                moveTo(386f, 573f)
                lineTo(573f, 573f)
                lineTo(573f, 387f)
                lineTo(386f, 387f)
                lineTo(386f, 573f)
                close()
                moveTo(633f, 633f)
                lineTo(510f, 633f)
                lineTo(510f, 803f)
                lineTo(780f, 648f)
                lineTo(780f, 510f)
                lineTo(633f, 510f)
                lineTo(633f, 633f)
                close()
                moveTo(633f, 327f)
                lineTo(633f, 450f)
                lineTo(780f, 450f)
                lineTo(780f, 312f)
                lineTo(510f, 157f)
                lineTo(510f, 327f)
                lineTo(633f, 327f)
                close()
            }
        }.build()
        return _Borg!!
    }

@Suppress("ObjectPropertyName")
private var _Borg: ImageVector? = null
