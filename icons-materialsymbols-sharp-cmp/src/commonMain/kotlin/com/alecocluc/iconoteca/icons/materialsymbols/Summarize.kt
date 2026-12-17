package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Summarize: ImageVector
    get() {
        if (_Summarize != null) {
            return _Summarize!!
        }
        _Summarize = ImageVector.Builder(
            name = "Summarize",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(279f, 339f)
                lineTo(339f, 339f)
                lineTo(339f, 279f)
                lineTo(279f, 279f)
                lineTo(279f, 339f)
                close()
                moveTo(279f, 510f)
                lineTo(339f, 510f)
                lineTo(339f, 450f)
                lineTo(279f, 450f)
                lineTo(279f, 510f)
                close()
                moveTo(279f, 681f)
                lineTo(339f, 681f)
                lineTo(339f, 621f)
                lineTo(279f, 621f)
                lineTo(279f, 681f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(642f, 120f)
                lineTo(840f, 318f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 351f)
                lineTo(609f, 351f)
                lineTo(609f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 351.43f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _Summarize!!
    }

@Suppress("ObjectPropertyName")
private var _Summarize: ImageVector? = null
