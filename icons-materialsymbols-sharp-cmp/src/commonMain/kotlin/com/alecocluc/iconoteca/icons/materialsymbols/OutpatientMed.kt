package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.OutpatientMed: ImageVector
    get() {
        if (_OutpatientMed != null) {
            return _OutpatientMed!!
        }
        _OutpatientMed = ImageVector.Builder(
            name = "OutpatientMed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 621f)
                lineTo(738f, 578f)
                lineTo(806f, 510f)
                lineTo(640f, 510f)
                lineTo(640f, 451f)
                lineTo(805f, 451f)
                lineTo(737f, 383f)
                lineTo(780f, 340f)
                lineTo(920f, 480.5f)
                lineTo(780f, 621f)
                close()
                moveTo(80f, 180f)
                lineTo(80f, 120f)
                lineTo(560f, 120f)
                lineTo(560f, 180f)
                lineTo(80f, 180f)
                close()
                moveTo(270f, 690f)
                lineTo(370f, 690f)
                lineTo(370f, 590f)
                lineTo(470f, 590f)
                lineTo(470f, 490f)
                lineTo(370f, 490f)
                lineTo(370f, 390f)
                lineTo(270f, 390f)
                lineTo(270f, 490f)
                lineTo(170f, 490f)
                lineTo(170f, 590f)
                lineTo(270f, 590f)
                lineTo(270f, 690f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 240f)
                lineTo(600f, 240f)
                lineTo(600f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(320f, 540f)
                close()
                moveTo(100f, 780f)
                lineTo(540f, 780f)
                lineTo(540f, 300f)
                lineTo(100f, 300f)
                lineTo(100f, 780f)
                close()
            }
        }.build()
        return _OutpatientMed!!
    }

@Suppress("ObjectPropertyName")
private var _OutpatientMed: ImageVector? = null
