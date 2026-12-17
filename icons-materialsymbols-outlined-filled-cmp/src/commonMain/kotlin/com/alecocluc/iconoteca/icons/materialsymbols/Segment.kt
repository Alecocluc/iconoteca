package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Segment: ImageVector
    get() {
        if (_Segment != null) {
            return _Segment!!
        }
        _Segment = ImageVector.Builder(
            name = "Segment",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 720f)
                lineTo(360f, 660f)
                lineTo(840f, 660f)
                lineTo(840f, 720f)
                lineTo(360f, 720f)
                close()
                moveTo(360f, 510f)
                lineTo(360f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(360f, 510f)
                close()
                moveTo(120f, 300f)
                lineTo(120f, 240f)
                lineTo(840f, 240f)
                lineTo(840f, 300f)
                lineTo(120f, 300f)
                close()
            }
        }.build()
        return _Segment!!
    }

@Suppress("ObjectPropertyName")
private var _Segment: ImageVector? = null
