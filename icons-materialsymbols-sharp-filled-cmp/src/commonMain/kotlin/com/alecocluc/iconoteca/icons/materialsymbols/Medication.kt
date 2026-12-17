package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Medication: ImageVector
    get() {
        if (_Medication != null) {
            return _Medication!!
        }
        _Medication = ImageVector.Builder(
            name = "Medication",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 700f)
                lineTo(520f, 700f)
                lineTo(520f, 580f)
                lineTo(640f, 580f)
                lineTo(640f, 500f)
                lineTo(520f, 500f)
                lineTo(520f, 380f)
                lineTo(440f, 380f)
                lineTo(440f, 500f)
                lineTo(320f, 500f)
                lineTo(320f, 580f)
                lineTo(440f, 580f)
                lineTo(440f, 700f)
                close()
                moveTo(200f, 840f)
                lineTo(200f, 241f)
                lineTo(760f, 241f)
                lineTo(760f, 840f)
                lineTo(200f, 840f)
                close()
                moveTo(240f, 180f)
                lineTo(240f, 120f)
                lineTo(720f, 120f)
                lineTo(720f, 180f)
                lineTo(240f, 180f)
                close()
            }
        }.build()
        return _Medication!!
    }

@Suppress("ObjectPropertyName")
private var _Medication: ImageVector? = null
