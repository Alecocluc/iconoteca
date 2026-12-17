package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PointScan: ImageVector
    get() {
        if (_PointScan != null) {
            return _PointScan!!
        }
        _PointScan = ImageVector.Builder(
            name = "PointScan",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(430.5f, 529.41f)
                quadTo(410f, 508.82f, 410f, 479.91f)
                quadTo(410f, 451f, 430.59f, 430.5f)
                quadTo(451.18f, 410f, 480.09f, 410f)
                quadTo(509f, 410f, 529.5f, 430.59f)
                quadTo(550f, 451.18f, 550f, 480.09f)
                quadTo(550f, 509f, 529.41f, 529.5f)
                quadTo(508.82f, 550f, 479.91f, 550f)
                quadTo(451f, 550f, 430.5f, 529.41f)
                close()
                moveTo(450f, 320f)
                lineTo(450f, 120f)
                lineTo(510f, 120f)
                lineTo(510f, 320f)
                lineTo(450f, 320f)
                close()
                moveTo(450f, 840f)
                lineTo(450f, 640f)
                lineTo(510f, 640f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
                moveTo(640f, 510f)
                lineTo(640f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(640f, 510f)
                close()
                moveTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(320f, 450f)
                lineTo(320f, 510f)
                lineTo(120f, 510f)
                close()
            }
        }.build()
        return _PointScan!!
    }

@Suppress("ObjectPropertyName")
private var _PointScan: ImageVector? = null
