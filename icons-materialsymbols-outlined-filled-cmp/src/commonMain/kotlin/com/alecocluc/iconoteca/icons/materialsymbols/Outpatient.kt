package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Outpatient: ImageVector
    get() {
        if (_Outpatient != null) {
            return _Outpatient!!
        }
        _Outpatient = ImageVector.Builder(
            name = "Outpatient",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 840f)
                lineTo(40f, 120f)
                lineTo(600f, 120f)
                lineTo(600f, 840f)
                lineTo(386f, 840f)
                lineTo(386f, 655f)
                lineTo(255f, 655f)
                lineTo(255f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(210f, 510f)
                lineTo(270f, 510f)
                lineTo(270f, 450f)
                lineTo(210f, 450f)
                lineTo(210f, 510f)
                close()
                moveTo(210f, 350f)
                lineTo(270f, 350f)
                lineTo(270f, 290f)
                lineTo(210f, 290f)
                lineTo(210f, 350f)
                close()
                moveTo(370f, 510f)
                lineTo(430f, 510f)
                lineTo(430f, 450f)
                lineTo(370f, 450f)
                lineTo(370f, 510f)
                close()
                moveTo(370f, 350f)
                lineTo(430f, 350f)
                lineTo(430f, 290f)
                lineTo(370f, 290f)
                lineTo(370f, 350f)
                close()
                moveTo(794f, 606f)
                lineTo(752f, 564f)
                lineTo(805f, 510f)
                lineTo(640f, 510f)
                lineTo(640f, 450f)
                lineTo(805f, 450f)
                lineTo(752f, 396f)
                lineTo(794f, 354f)
                lineTo(920f, 480f)
                lineTo(794f, 606f)
                close()
            }
        }.build()
        return _Outpatient!!
    }

@Suppress("ObjectPropertyName")
private var _Outpatient: ImageVector? = null
