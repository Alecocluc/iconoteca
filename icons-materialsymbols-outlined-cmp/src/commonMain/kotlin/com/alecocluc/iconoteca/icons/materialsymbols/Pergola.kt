package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Pergola: ImageVector
    get() {
        if (_Pergola != null) {
            return _Pergola!!
        }
        _Pergola = ImageVector.Builder(
            name = "Pergola",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 110f)
                quadTo(120f, 97.25f, 128.68f, 88.62f)
                quadTo(137.35f, 80f, 150.18f, 80f)
                quadTo(163f, 80f, 171.5f, 88.62f)
                quadTo(180f, 97.25f, 180f, 110f)
                lineTo(180f, 160f)
                lineTo(780f, 160f)
                lineTo(780f, 110f)
                quadTo(780f, 97.25f, 788.68f, 88.62f)
                quadTo(797.35f, 80f, 810.18f, 80f)
                quadTo(823f, 80f, 831.5f, 88.62f)
                quadTo(840f, 97.25f, 840f, 110f)
                lineTo(840f, 840f)
                lineTo(780f, 840f)
                lineTo(780f, 380f)
                lineTo(180f, 380f)
                lineTo(180f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 320f)
                lineTo(780f, 320f)
                lineTo(780f, 220f)
                lineTo(180f, 220f)
                lineTo(180f, 320f)
                close()
                moveTo(450f, 840f)
                lineTo(450f, 710f)
                lineTo(330f, 710f)
                lineTo(330f, 650f)
                lineTo(630f, 650f)
                lineTo(630f, 710f)
                lineTo(510f, 710f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
                moveTo(180f, 320f)
                lineTo(180f, 220f)
                lineTo(180f, 320f)
                close()
            }
        }.build()
        return _Pergola!!
    }

@Suppress("ObjectPropertyName")
private var _Pergola: ImageVector? = null
