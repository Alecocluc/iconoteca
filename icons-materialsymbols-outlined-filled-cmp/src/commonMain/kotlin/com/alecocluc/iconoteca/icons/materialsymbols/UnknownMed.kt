package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.UnknownMed: ImageVector
    get() {
        if (_UnknownMed != null) {
            return _UnknownMed!!
        }
        _UnknownMed = ImageVector.Builder(
            name = "UnknownMed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130f, 510f)
                quadTo(109.17f, 510f, 94.58f, 495.38f)
                quadTo(80f, 480.76f, 80f, 459.88f)
                quadTo(80f, 439f, 94.58f, 424.5f)
                quadTo(109.17f, 410f, 130f, 410f)
                lineTo(390f, 410f)
                quadTo(410.83f, 410f, 425.42f, 424.62f)
                quadTo(440f, 439.24f, 440f, 460.12f)
                quadTo(440f, 481f, 425.42f, 495.5f)
                quadTo(410.83f, 510f, 390f, 510f)
                lineTo(130f, 510f)
                close()
                moveTo(570f, 510f)
                quadTo(549.17f, 510f, 534.58f, 495.38f)
                quadTo(520f, 480.76f, 520f, 459.88f)
                quadTo(520f, 439f, 534.58f, 424.5f)
                quadTo(549.17f, 410f, 570f, 410f)
                lineTo(830f, 410f)
                quadTo(850.83f, 410f, 865.42f, 424.62f)
                quadTo(880f, 439.24f, 880f, 460.12f)
                quadTo(880f, 481f, 865.42f, 495.5f)
                quadTo(850.83f, 510f, 830f, 510f)
                lineTo(570f, 510f)
                close()
            }
        }.build()
        return _UnknownMed!!
    }

@Suppress("ObjectPropertyName")
private var _UnknownMed: ImageVector? = null
