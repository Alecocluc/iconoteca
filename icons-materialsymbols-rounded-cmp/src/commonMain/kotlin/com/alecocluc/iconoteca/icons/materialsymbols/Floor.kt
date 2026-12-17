package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Floor: ImageVector
    get() {
        if (_Floor != null) {
            return _Floor!!
        }
        _Floor = ImageVector.Builder(
            name = "Floor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 810f)
                lineTo(270f, 660f)
                quadTo(270f, 647.25f, 278.63f, 638.62f)
                quadTo(287.25f, 630f, 300f, 630f)
                lineTo(450f, 630f)
                lineTo(450f, 480f)
                quadTo(450f, 467.25f, 458.63f, 458.62f)
                quadTo(467.25f, 450f, 480f, 450f)
                lineTo(630f, 450f)
                lineTo(630f, 300f)
                quadTo(630f, 287.25f, 638.63f, 278.62f)
                quadTo(647.25f, 270f, 660f, 270f)
                lineTo(810f, 270f)
                lineTo(810f, 150f)
                quadTo(810f, 137.25f, 818.68f, 128.62f)
                quadTo(827.35f, 120f, 840.18f, 120f)
                quadTo(853f, 120f, 861.5f, 128.62f)
                quadTo(870f, 137.25f, 870f, 150f)
                lineTo(870f, 300f)
                quadTo(870f, 312.75f, 861.38f, 321.37f)
                quadTo(852.75f, 330f, 840f, 330f)
                lineTo(690f, 330f)
                lineTo(690f, 480f)
                quadTo(690f, 492.75f, 681.38f, 501.37f)
                quadTo(672.75f, 510f, 660f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 660f)
                quadTo(510f, 672.75f, 501.38f, 681.37f)
                quadTo(492.75f, 690f, 480f, 690f)
                lineTo(330f, 690f)
                lineTo(330f, 840f)
                quadTo(330f, 852.75f, 321.38f, 861.37f)
                quadTo(312.75f, 870f, 300f, 870f)
                lineTo(150f, 870f)
                quadTo(137.25f, 870f, 128.63f, 861.32f)
                quadTo(120f, 852.65f, 120f, 839.82f)
                quadTo(120f, 827f, 128.63f, 818.5f)
                quadTo(137.25f, 810f, 150f, 810f)
                lineTo(270f, 810f)
                close()
            }
        }.build()
        return _Floor!!
    }

@Suppress("ObjectPropertyName")
private var _Floor: ImageVector? = null
