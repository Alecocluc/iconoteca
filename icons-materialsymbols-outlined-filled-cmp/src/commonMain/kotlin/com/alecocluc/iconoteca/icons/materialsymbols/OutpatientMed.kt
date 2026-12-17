package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.OutpatientMed: ImageVector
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
                moveTo(794f, 607f)
                lineTo(752f, 564f)
                lineTo(806f, 510f)
                lineTo(640f, 510f)
                lineTo(640f, 451f)
                lineTo(805f, 451f)
                lineTo(752f, 398f)
                lineTo(795f, 355f)
                lineTo(920f, 481f)
                lineTo(794f, 607f)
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
                moveTo(100f, 840f)
                quadTo(76f, 840f, 58f, 822f)
                quadTo(40f, 804f, 40f, 780f)
                lineTo(40f, 300f)
                quadTo(40f, 276f, 58f, 258f)
                quadTo(76f, 240f, 100f, 240f)
                lineTo(540f, 240f)
                quadTo(564f, 240f, 582f, 258f)
                quadTo(600f, 276f, 600f, 300f)
                lineTo(600f, 780f)
                quadTo(600f, 804f, 582f, 822f)
                quadTo(564f, 840f, 540f, 840f)
                lineTo(100f, 840f)
                close()
            }
        }.build()
        return _OutpatientMed!!
    }

@Suppress("ObjectPropertyName")
private var _OutpatientMed: ImageVector? = null
