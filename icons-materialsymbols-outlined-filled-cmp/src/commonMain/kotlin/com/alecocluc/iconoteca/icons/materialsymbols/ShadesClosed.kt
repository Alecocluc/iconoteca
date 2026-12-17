package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ShadesClosed: ImageVector
    get() {
        if (_ShadesClosed != null) {
            return _ShadesClosed!!
        }
        _ShadesClosed = ImageVector.Builder(
            name = "ShadesClosed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 880f)
                lineTo(120f, 140f)
                lineTo(80f, 140f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 140f)
                lineTo(840f, 140f)
                lineTo(840f, 880f)
                lineTo(765f, 880f)
                quadTo(750.96f, 840.62f, 717.48f, 815.31f)
                quadTo(684f, 790f, 640.05f, 790f)
                quadTo(595f, 790f, 562f, 815.5f)
                quadTo(529f, 841f, 516f, 880f)
                lineTo(443f, 880f)
                quadTo(430.19f, 840.62f, 397.09f, 815.31f)
                quadTo(364f, 790f, 320.05f, 790f)
                quadTo(275f, 790f, 241.52f, 815.31f)
                quadTo(208.04f, 840.62f, 194f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(510f, 140f)
                lineTo(450f, 140f)
                lineTo(450f, 733f)
                lineTo(510f, 733f)
                lineTo(510f, 140f)
                close()
            }
        }.build()
        return _ShadesClosed!!
    }

@Suppress("ObjectPropertyName")
private var _ShadesClosed: ImageVector? = null
