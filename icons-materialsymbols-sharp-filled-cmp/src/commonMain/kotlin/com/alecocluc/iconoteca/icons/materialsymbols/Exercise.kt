package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Exercise: ImageVector
    get() {
        if (_Exercise != null) {
            return _Exercise!!
        }
        _Exercise = ImageVector.Builder(
            name = "Exercise",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(826f, 375f)
                lineTo(584f, 133f)
                lineTo(670f, 45f)
                lineTo(914f, 289f)
                lineTo(826f, 375f)
                close()
                moveTo(290f, 912f)
                lineTo(48f, 670f)
                lineTo(134f, 584f)
                lineTo(376f, 826f)
                lineTo(290f, 912f)
                close()
                moveTo(463f, 870f)
                lineTo(90f, 497f)
                lineTo(225f, 362f)
                lineTo(323f, 460f)
                lineTo(461f, 322f)
                lineTo(363f, 224f)
                lineTo(497f, 88f)
                lineTo(872f, 463f)
                lineTo(736f, 597f)
                lineTo(638f, 499f)
                lineTo(500f, 637f)
                lineTo(598f, 735f)
                lineTo(463f, 870f)
                close()
            }
        }.build()
        return _Exercise!!
    }

@Suppress("ObjectPropertyName")
private var _Exercise: ImageVector? = null
