package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Output: ImageVector
    get() {
        if (_Output != null) {
            return _Output!!
        }
        _Output = ImageVector.Builder(
            name = "Output",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 270f)
                lineTo(780f, 270f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 690f)
                lineTo(840f, 690f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(694f, 666f)
                lineTo(652f, 624f)
                lineTo(765f, 510f)
                lineTo(360f, 510f)
                lineTo(360f, 450f)
                lineTo(765f, 450f)
                lineTo(652f, 336f)
                lineTo(694f, 294f)
                lineTo(880f, 480f)
                lineTo(694f, 666f)
                close()
            }
        }.build()
        return _Output!!
    }

@Suppress("ObjectPropertyName")
private var _Output: ImageVector? = null
