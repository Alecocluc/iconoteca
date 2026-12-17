package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SheetsRtl: ImageVector
    get() {
        if (_SheetsRtl != null) {
            return _SheetsRtl!!
        }
        _SheetsRtl = ImageVector.Builder(
            name = "SheetsRtl",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 520f)
                lineTo(160f, 40f)
                lineTo(800f, 40f)
                lineTo(800f, 520f)
                lineTo(160f, 520f)
                close()
                moveTo(220f, 250f)
                lineTo(450f, 250f)
                lineTo(450f, 100f)
                lineTo(220f, 100f)
                lineTo(220f, 250f)
                close()
                moveTo(510f, 250f)
                lineTo(740f, 250f)
                lineTo(740f, 100f)
                lineTo(510f, 100f)
                lineTo(510f, 250f)
                close()
                moveTo(220f, 460f)
                lineTo(450f, 460f)
                lineTo(450f, 310f)
                lineTo(220f, 310f)
                lineTo(220f, 460f)
                close()
                moveTo(510f, 460f)
                lineTo(740f, 460f)
                lineTo(740f, 310f)
                lineTo(510f, 310f)
                lineTo(510f, 460f)
                close()
                moveTo(270f, 880f)
                lineTo(124f, 734f)
                lineTo(270f, 588f)
                lineTo(312f, 630f)
                lineTo(239f, 704f)
                lineTo(800f, 704f)
                lineTo(800f, 764f)
                lineTo(239f, 764f)
                lineTo(312f, 838f)
                lineTo(270f, 880f)
                close()
            }
        }.build()
        return _SheetsRtl!!
    }

@Suppress("ObjectPropertyName")
private var _SheetsRtl: ImageVector? = null
